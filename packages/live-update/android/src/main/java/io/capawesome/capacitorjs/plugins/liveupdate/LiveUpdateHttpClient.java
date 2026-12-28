package io.capawesome.capacitorjs.plugins.liveupdate;

import android.os.Handler;
import android.os.Looper;
import android.system.ErrnoException;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.DownloadProgressCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import java.io.File;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.brotli.BrotliInterceptor;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONObject;

public class LiveUpdateHttpClient {

    private static final long FIRST_RETRY_DELAY_MS = 500;
    private static final MediaType JSON_MEDIA_TYPE = MediaType.get("application/json; charset=utf-8");
    private static final int RETRY_LIMIT = 2;
    private static final String USER_AGENT = "capawesome-capacitor-live-update/" + LiveUpdatePlugin.VERSION + " (android)";

    @NonNull
    private final LiveUpdateConfig config;

    @Nullable
    private String deviceId;

    @NonNull
    private final OkHttpClient okHttpClient;

    @Nullable
    public static String getChecksumFromResponse(Response response) {
        String checksum = response.header("X-Checksum");
        if (checksum == null) {
            return null;
        }
        return checksum;
    }

    @Nullable
    public static String getSignatureFromResponse(Response response) {
        String signature = response.header("X-Signature");
        if (signature == null) {
            return null;
        }
        return signature;
    }

    public LiveUpdateHttpClient(@NonNull LiveUpdateConfig config) {
        this.config = config;
        int httpTimeout = config.getHttpTimeout();

        // Increase max requests per host to allow multiple parallel downloads from the same host
        okhttp3.Dispatcher dispatcher = new okhttp3.Dispatcher();
        dispatcher.setMaxRequestsPerHost(30);

        this.okHttpClient = new OkHttpClient.Builder()
            .addInterceptor(BrotliInterceptor.INSTANCE)
            .dispatcher(dispatcher)
            .connectTimeout(httpTimeout, TimeUnit.MILLISECONDS)
            .readTimeout(httpTimeout, TimeUnit.MILLISECONDS)
            .writeTimeout(httpTimeout, TimeUnit.MILLISECONDS)
            .build();
    }

    public void setDeviceId(@NonNull String deviceId) {
        this.deviceId = deviceId;
    }

    public void download(
        @NonNull String url,
        @NonNull File file,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull NonEmptyCallback<Response> callback
    ) {
        download(buildRequest(url), file, progressCallback, callback);
    }

    public void downloadWithDeviceId(
        @NonNull String url,
        @NonNull File file,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull NonEmptyCallback<Response> callback
    ) {
        download(buildRequestWithDeviceId(url), file, progressCallback, callback);
    }

    public void downloadWithoutCompression(
        @NonNull String url,
        @NonNull File file,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull NonEmptyCallback<Response> callback
    ) {
        download(buildRequestWithoutCompression(url), file, progressCallback, callback);
    }

    @NonNull
    public Call enqueuePost(@NonNull String url, @NonNull JSONObject body, @NonNull NonEmptyCallback<Response> callback) {
        return enqueue(buildPostRequest(url, body), callback);
    }

    @NonNull
    public Call enqueueWithDeviceId(@NonNull String url, @NonNull NonEmptyCallback<Response> callback) {
        return enqueue(buildRequestWithDeviceId(url), callback);
    }

    @NonNull
    Request buildRequest(@NonNull String url) {
        return createRequestBuilder(url).build();
    }

    @NonNull
    Request buildPostRequest(@NonNull String url, @NonNull JSONObject body) {
        RequestBody requestBody = RequestBody.create(body.toString(), JSON_MEDIA_TYPE);
        return createRequestBuilder(url).post(requestBody).build();
    }

    @NonNull
    Request buildRequestWithDeviceId(@NonNull String url) {
        Request.Builder builder = createRequestBuilder(url);
        if (deviceId != null) {
            builder.addHeader("X-Capawesome-Device-Id", deviceId);
        }
        return builder.build();
    }

    @NonNull
    Request buildRequestWithoutCompression(@NonNull String url) {
        // A compressed answer has no `Content-Length`, so the download progress would have no total
        return createRequestBuilder(url).header("Accept-Encoding", "identity").build();
    }

    static boolean isRetryable(@NonNull IOException exception) {
        return !(exception instanceof SocketTimeoutException) && !isDiskFull(exception);
    }

    static boolean isRetryable(@NonNull Response response) {
        return response.code() >= 500 && response.code() <= 599;
    }

    @NonNull
    private Request.Builder createRequestBuilder(@NonNull String url) {
        return new Request.Builder().url(url).header("User-Agent", USER_AGENT);
    }

    private void download(
        @NonNull Request request,
        @NonNull File file,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull NonEmptyCallback<Response> callback
    ) {
        okHttpClient.newCall(request).enqueue(new FileDownload(file, progressCallback, callback));
    }

    @NonNull
    private Call enqueue(@NonNull Request request, @NonNull NonEmptyCallback<Response> callback) {
        Call call = okHttpClient.newCall(request);
        call.enqueue(
            new Callback() {
                @Override
                public void onResponse(@NonNull Call call, @NonNull Response response) {
                    callback.success(response);
                }

                @Override
                public void onFailure(@NonNull Call call, @NonNull IOException e) {
                    callback.error(e);
                }
            }
        );
        return call;
    }

    private static boolean isDiskFull(@NonNull IOException exception) {
        return exception.getCause() instanceof ErrnoException errnoException && errnoException.errno == OsConstants.ENOSPC;
    }

    private static void writeResponseBodyToFile(@NonNull ResponseBody body, @NonNull File file, @Nullable DownloadProgressCallback callback)
        throws IOException {
        long contentLength = body.contentLength();
        try (BufferedSource source = body.source(); BufferedSink sink = Okio.buffer(Okio.sink(file))) {
            Buffer sinkBuffer = sink.getBuffer();
            long totalBytesRead = 0;
            int bufferSize = 8 * 1024;
            for (long bytesRead; (bytesRead = source.read(sinkBuffer, bufferSize)) != -1; ) {
                sink.emit();
                totalBytesRead += bytesRead;
                if (callback != null) {
                    callback.onProgress(totalBytesRead, contentLength);
                }
            }
        }
    }

    /**
     * Writes the answer to the file and starts again from zero when the download failed for a reason that can pass.
     */
    private static final class FileDownload implements Callback {

        @NonNull
        private final NonEmptyCallback<Response> callback;

        @NonNull
        private final File file;

        @Nullable
        private final DownloadProgressCallback progressCallback;

        private int retryCount = 0;

        FileDownload(
            @NonNull File file,
            @Nullable DownloadProgressCallback progressCallback,
            @NonNull NonEmptyCallback<Response> callback
        ) {
            this.file = file;
            this.progressCallback = progressCallback;
            this.callback = callback;
        }

        @Override
        public void onResponse(@NonNull Call call, @NonNull Response response) {
            if (retryCount < RETRY_LIMIT && isRetryable(response)) {
                response.close();
                retry(call);
                return;
            }
            if (response.isSuccessful()) {
                try {
                    writeResponseBodyToFile(response.body(), file, progressCallback);
                } catch (IOException e) {
                    onFailure(call, e);
                    return;
                } catch (RuntimeException e) {
                    // A progress listener of the app can throw
                    callback.error(e);
                    return;
                }
            }
            callback.success(response);
        }

        @Override
        public void onFailure(@NonNull Call call, @NonNull IOException e) {
            if (retryCount < RETRY_LIMIT && isRetryable(e)) {
                retry(call);
                return;
            }
            callback.error(e);
        }

        private void retry(@NonNull Call call) {
            long delayMs = FIRST_RETRY_DELAY_MS << retryCount;
            retryCount++;
            new Handler(Looper.getMainLooper()).postDelayed(() -> call.clone().enqueue(this), delayMs);
        }
    }
}
