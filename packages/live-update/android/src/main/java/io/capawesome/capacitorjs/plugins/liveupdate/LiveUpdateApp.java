package io.capawesome.capacitorjs.plugins.liveupdate;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.pm.PackageInfoCompat;
import com.getcapacitor.Bridge;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.CustomException;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.Manifest;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.ManifestItem;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.SignatureVerificationFailure;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UrlTemplate;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckRequest;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponse;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponseBundle;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.GetChannelsResponseItem;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.DownloadBundleProgressEvent;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchChannelsOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SyncOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.ChannelResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.DownloadLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchChannelsResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.ReadyResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.SyncResult;
import io.capawesome.capacitorjs.plugins.liveupdate.enums.ArtifactType;
import io.capawesome.capacitorjs.plugins.liveupdate.enums.CheckResult;
import io.capawesome.capacitorjs.plugins.liveupdate.enums.FailureReason;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.Callback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.CallbackStep;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.DownloadProgressCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.FileVerifier;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.LiveUpdateAppDelegate;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.ResponseBodyHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import net.lingala.zip4j.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSource;
import okio.Okio;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Runs the live updates of one web app: checks, downloads and the bundle of the app. It knows no web view.
 * An app without a delegate has its own bundle folder and its own state, and never touches the state of the main web app.
 * All objects with the same app ID share the same state.
 */
public class LiveUpdateApp {

    private static final Pattern APP_ID_PATTERN = Pattern.compile(
        "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}"
    );

    private static final String MAIN_BUNDLES_DIRECTORY = "_capacitor_live_update_bundles"; // NEVER CHANGE

    /** The app IDs whose unused bundles were deleted in this process. */
    private static final Set<String> appIdsWithUnusedBundlesDeleted = new HashSet<>();

    /** The callbacks that wait for a download in flight, per bundle folder, so that a bundle is downloaded only once. */
    private static final Map<File, List<EmptyCallback>> bundleDownloads = new HashMap<>();

    /**
     * Per app ID, the `SystemClock.elapsedRealtime()` before which no check is made.
     * Shared by every instance and kept in memory only, so a restart of the app always checks.
     */
    private static final Map<String, Long> checkWaitEndsAt = new ConcurrentHashMap<>();

    private static final AtomicBoolean downloadsDirectoryDeleted = new AtomicBoolean(false);

    private final String appsDirectory = "capawesome_capacitor_live_update_apps"; // NEVER CHANGE

    @NonNull
    private final File bundlesDirectory;

    @NonNull
    private final LiveUpdateConfig config;

    @NonNull
    private final Context context;

    /** The assets folder of the built-in bundle, or `null` if the assets of the host app are not the built-in bundle of this app. */
    @Nullable
    private final String defaultWebAssetDir;

    @Nullable
    private final LiveUpdateAppDelegate delegate;

    @Nullable
    private volatile DownloadProgressCallback downloadBundleProgressListener = null;

    private final String downloadsDirectory = "capawesome_capacitor_live_update_downloads";

    @NonNull
    private final LiveUpdateHttpClient httpClient;

    private final String manifestFileName = "capawesome-live-update-manifest.json"; // DO NOT CHANGE!

    /** The settings of the plugin that all apps share: the custom ID and the device ID. */
    @NonNull
    private final LiveUpdatePreferences pluginPreferences;

    @NonNull
    private final LiveUpdateAppPreferences preferences;

    private boolean rollbackPerformed = false;

    public LiveUpdateApp(@NonNull Context context, @NonNull LiveUpdateAppConfig config) throws Exception {
        String appId = requireValidAppId(config.getAppId());
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(
            LiveUpdateAppPreferences.SHARED_PREFERENCES_NAME,
            Context.MODE_PRIVATE
        );
        this.bundlesDirectory = new File(new File(applicationContext.getFilesDir(), appsDirectory), appId);
        this.config = buildLiveUpdateConfig(config);
        this.context = applicationContext;
        this.defaultWebAssetDir = null;
        this.delegate = null;
        this.httpClient = new LiveUpdateHttpClient(this.config);
        this.pluginPreferences = new LiveUpdatePreferences(applicationContext);
        this.preferences = new LiveUpdateAppPreferences(sharedPreferences, appId);
        httpClient.setDeviceId(getDeviceId());
        deleteDownloadsDirectoryOnce();
        preferences.resetBundleIdIfNativeVersionChanged(buildNativeVersion());
        deleteUnusedBundlesOnce();
    }

    /**
     * Creates the app of the main web app. Capacitor resets the bundle of the main web app on a new native version itself.
     */
    LiveUpdateApp(@NonNull Context context, @NonNull LiveUpdateConfig config, @NonNull LiveUpdateAppDelegate delegate) {
        this.bundlesDirectory = buildMainBundlesDirectory(context);
        this.config = config;
        this.context = context;
        this.defaultWebAssetDir = Bridge.DEFAULT_WEB_ASSET_DIR;
        this.delegate = delegate;
        this.httpClient = new LiveUpdateHttpClient(config);
        this.pluginPreferences = new LiveUpdatePreferences(context);
        this.preferences = new LiveUpdateMainAppPreferences(context, bundlesDirectory);
        httpClient.setDeviceId(getDeviceId());
        deleteDownloadsDirectoryOnce();
    }

    public void fetchLatestBundle(@NonNull NonEmptyCallback<FetchLatestBundleResult> callback) {
        fetchLatestBundle(new FetchLatestBundleOptions((String) null), callback);
    }

    /**
     * @return The folder of the bundle of this app, or `null` if it has none.
     */
    @Nullable
    public File getBundleDirectory() {
        String bundleId = getBundleId();
        return bundleId == null ? null : buildBundleDirectoryFor(bundleId);
    }

    /**
     * @return The bundle ID of this app, or `null` if it has none or its folder is not on disk.
     */
    @Nullable
    public String getBundleId() {
        String bundleId = preferences.getBundleId();
        return bundleId != null && hasBundleById(bundleId) ? bundleId : null;
    }

    /**
     * Blocks the given bundle, reports it as a failed update with the next check and sets the app back to the built-in web app.
     * A newer bundle that is forgotten by this is installed again by the next sync.
     */
    public void rollback(@NonNull String bundleId) {
        // Set the rollback flag
        rollbackPerformed = true;
        // Set the new previous bundle ID
        preferences.setPreviousBundleId(bundleId);
        String appId = getAppId();
        if (appId != null) {
            preferences.trySetPendingFailure(
                new UpdateFailure().setAppId(appId).setBundleId(bundleId).setReason(FailureReason.READINESS_TIMED_OUT)
            );
        }
        // Block the rolled back bundle if enabled
        if (config.getAutoBlockRolledBackBundles()) {
            preferences.addBlockedBundleId(bundleId);
            Logger.debug(LiveUpdatePlugin.TAG, "Bundle blocked: " + bundleId);
        }
        // Rollback to the default bundle
        saveBundleId(null);
    }

    /**
     * The listener gets the downloaded bytes and the total bytes of a download that this object started.
     * It can be called on a background thread. `null` removes it.
     */
    public void setDownloadBundleProgressListener(@Nullable DownloadProgressCallback listener) {
        this.downloadBundleProgressListener = listener;
    }

    /**
     * Downloads the latest bundle, if it is not on disk yet, and makes it the bundle of this app at once.
     */
    public void sync(@NonNull NonEmptyCallback<SyncResult> callback) {
        sync(new SyncOptions((String) null), callback);
    }

    /** Deletes a bundle from the folder of the main web app, unless it is its next bundle. */
    public static boolean tryDeleteUnusedMainBundle(@NonNull Context context, @NonNull String bundleId) {
        File bundlesDirectory = buildMainBundlesDirectory(context);
        File bundleDirectory = new File(bundlesDirectory, bundleId);
        if (!bundleDirectory.exists()) {
            return true;
        }
        if (bundleId.equals(new LiveUpdateMainAppPreferences(context, bundlesDirectory).getBundleId())) {
            return false;
        }
        deleteFileRecursively(bundleDirectory);
        return true;
    }

    void clearBlockedBundleIds() {
        preferences.clearBlockedBundleIds();
    }

    void deleteBundle(@NonNull String bundleId) throws Exception {
        if (!hasBundleById(bundleId)) {
            throw CustomExceptions.BUNDLE_NOT_FOUND;
        }
        deleteBundleById(bundleId);
    }

    void deleteUnusedBundles() {
        String[] bundleIds = getDownloadedBundleIds();
        for (String bundleId : bundleIds) {
            if (!isBundleInUse(bundleId)) {
                deleteBundleById(bundleId);
            }
        }
    }

    void downloadBundle(@NonNull DownloadBundleOptions options, @NonNull EmptyCallback callback) {
        // Check if the bundle already exists
        if (hasBundleById(options.getBundleId())) {
            callback.error(CustomExceptions.BUNDLE_ALREADY_EXISTS);
            return;
        }
        downloadBundleAndRecordFailure(options, callback);
    }

    void downloadLatestBundle(
        @NonNull DownloadLatestBundleOptions options,
        @NonNull NonEmptyCallback<DownloadLatestBundleResult> callback
    ) {
        fetchCheckAndDownloadLatestBundle(new FetchLatestBundleOptions(options.getChannel()), callback);
    }

    void fetchChannels(@NonNull FetchChannelsOptions options, @NonNull NonEmptyCallback<FetchChannelsResult> callback) {
        try {
            HttpUrl.Builder urlBuilder = new HttpUrl.Builder()
                .scheme("https")
                .host(config.getServerDomain())
                .addPathSegment("v1")
                .addPathSegment("apps")
                .addPathSegment(requireAppId())
                .addPathSegment("channels");
            if (options.getLimit() != null) {
                urlBuilder.addQueryParameter("limit", String.valueOf(options.getLimit()));
            }
            if (options.getOffset() != null) {
                urlBuilder.addQueryParameter("offset", String.valueOf(options.getOffset()));
            }
            if (options.getQuery() != null) {
                urlBuilder.addQueryParameter("query", options.getQuery());
            }
            String url = urlBuilder.build().toString();

            httpClient.enqueueWithDeviceId(
                url,
                new NonEmptyCallback<Response>() {
                    @Override
                    public void success(@NonNull Response response) {
                        try {
                            String responseBodyString = response.body().string();
                            if (response.isSuccessful()) {
                                JSONArray responseJsonArray = new JSONArray(responseBodyString);
                                ChannelResult[] channels = new ChannelResult[responseJsonArray.length()];
                                for (int i = 0; i < responseJsonArray.length(); i++) {
                                    GetChannelsResponseItem item = new GetChannelsResponseItem(responseJsonArray.getJSONObject(i));
                                    channels[i] = new ChannelResult(item.getId(), item.getName());
                                }
                                FetchChannelsResult result = new FetchChannelsResult(channels);
                                callback.success(result);
                            } else if (response.code() == 401) {
                                callback.error(new Exception("Unauthorized. Channel Discovery may not be enabled for this app."));
                            } else {
                                callback.error(CustomExceptions.requestFailed(responseBodyString));
                            }
                        } catch (IOException e) {
                            handleRequestFailure(e, callback);
                        } catch (Exception e) {
                            callback.error(e);
                        }
                    }

                    @Override
                    public void error(@NonNull Exception exception) {
                        handleRequestFailure(exception, callback);
                    }
                }
            );
        } catch (Exception e) {
            callback.error(e);
        }
    }

    void fetchLatestBundle(@NonNull FetchLatestBundleOptions options, @NonNull NonEmptyCallback<FetchLatestBundleResult> callback) {
        fetchCheck(
            options,
            new NonEmptyCallback<CreateCheckResponse>() {
                @Override
                public void success(@NonNull CreateCheckResponse response) {
                    callback.success(new FetchLatestBundleResult(response));
                }

                @Override
                public void error(@NonNull Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    @NonNull
    List<String> getBlockedBundleIds() {
        return preferences.getBlockedBundleIds();
    }

    @NonNull
    String getDeviceId() {
        String deviceId = pluginPreferences.getDeviceId();
        if (deviceId != null) {
            return deviceId;
        }
        deviceId = pluginPreferences.getLegacyDeviceIdForApp(getAppId());
        if (deviceId == null) {
            deviceId = UUID.randomUUID().toString().toLowerCase();
        }
        pluginPreferences.setDeviceId(deviceId);
        return deviceId;
    }

    @NonNull
    String[] getDownloadedBundleIds() {
        File[] bundles = bundlesDirectory.listFiles();
        if (bundles == null) {
            return new String[0];
        }

        String[] bundleIds = new String[bundles.length];
        for (int i = 0; i < bundles.length; i++) {
            bundleIds[i] = bundles[i].getName();
        }

        return bundleIds;
    }

    @NonNull
    String getVersionCode() throws PackageManager.NameNotFoundException {
        return String.valueOf(getVersionCodeAsInt(context));
    }

    static int getVersionCodeAsInt(@NonNull Context context) throws PackageManager.NameNotFoundException {
        return (int) PackageInfoCompat.getLongVersionCode(getPackageInfo(context));
    }

    @NonNull
    String getVersionName() throws PackageManager.NameNotFoundException {
        String versionName = getPackageInfo(context).versionName;
        return versionName == null ? "" : versionName;
    }

    /**
     * Stores the current bundle as the previous bundle and resets the rollback flag for the next start.
     */
    @NonNull
    ReadyResult ready() {
        String currentBundleId = getCurrentBundleId();
        ReadyResult result = new ReadyResult(currentBundleId, preferences.getPreviousBundleId(), rollbackPerformed);
        preferences.setPreviousBundleId(currentBundleId);
        rollbackPerformed = false;
        return result;
    }

    @NonNull
    static String requireValidAppId(@NonNull String appId) throws Exception {
        // The app ID is a folder name, and the cleanup deletes folders.
        if (!APP_ID_PATTERN.matcher(appId).matches()) {
            throw new Exception(LiveUpdatePlugin.ERROR_APP_ID_INVALID);
        }
        return appId;
    }

    /**
     * @param bundleId The bundle ID to set as the bundle of the app. If `null`, the built-in bundle will be used.
     */
    void setBundleId(@Nullable String bundleId) throws Exception {
        if (bundleId != null && !hasBundleById(bundleId)) {
            throw CustomExceptions.BUNDLE_NOT_FOUND;
        }
        saveBundleId(bundleId);
    }

    void sync(@NonNull SyncOptions options, @NonNull NonEmptyCallback<SyncResult> callback) {
        fetchCheckAndDownloadLatestBundle(
            new FetchLatestBundleOptions(options.getChannel()),
            new NonEmptyCallback<DownloadLatestBundleResult>() {
                @Override
                public void success(@NonNull DownloadLatestBundleResult result) {
                    try {
                        String bundleId = result.getBundleId();
                        if (bundleId != null) {
                            saveBundleId(bundleId);
                        }
                        callback.success(new SyncResult(result.getCustomProperties(), bundleId));
                    } catch (Exception e) {
                        callback.error(e);
                    }
                }

                @Override
                public void error(@NonNull Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    /**
     * @return `true` if the bundle does not exist or was deleted, `false` if it is the current bundle or the bundle of the app.
     */
    boolean tryDeleteUnusedBundle(@NonNull String bundleId) {
        if (!hasBundleById(bundleId)) {
            return true;
        }
        if (isBundleInUse(bundleId)) {
            return false;
        }
        deleteBundleById(bundleId);
        return true;
    }

    private void addBundle(@NonNull String bundleId, @NonNull File sourceDirectory) throws Exception {
        // Search folder with index.html file
        File indexHtmlFile = searchIndexHtmlFile(sourceDirectory);
        if (indexHtmlFile == null) {
            throw new Exception(LiveUpdatePlugin.ERROR_BUNDLE_INDEX_HTML_MISSING);
        }

        // Create the bundles directory if it does not exist
        createBundlesDirectory();

        // Move the bundle directory to the bundles directory
        File bundleDirectory = buildBundleDirectoryFor(bundleId);
        boolean moved = indexHtmlFile.getParentFile().renameTo(bundleDirectory);
        // A concurrent download of the same bundle may have finished first
        if (!moved && !hasBundleById(bundleId)) {
            throw new Exception(LiveUpdatePlugin.ERROR_BUNDLE_MOVE_FAILED);
        }
    }

    private void addBundleOfTypeManifest(@NonNull String bundleId, @NonNull File directory) throws Exception {
        addBundle(bundleId, directory);
    }

    private void addBundleOfTypeZip(@NonNull String bundleId, @NonNull File zipFile) throws Exception {
        // Unzip the file to the bundle directory
        File unzippedDirectory;
        try {
            unzippedDirectory = unzipDownloadedBundle(zipFile);
        } catch (ZipException exception) {
            throw exception;
        } catch (Exception exception) {
            // Every error of the unzip step counts as an invalid bundle, with the message of the original error.
            throw new ZipException(exception.getMessage(), exception);
        }
        // Add the bundle
        addBundle(bundleId, unzippedDirectory);
    }

    private File buildBundleDirectoryFor(@NonNull String bundleId) {
        return new File(bundlesDirectory, bundleId);
    }

    /**
     * Applies the wait of a 429 or a 503 and clears the reported failure after a 200.
     */
    @NonNull
    private NonEmptyCallback<Response> buildCheckCallback(
        @NonNull String appId,
        @Nullable UpdateFailure pendingFailure,
        @NonNull NonEmptyCallback<CreateCheckResponse> callback
    ) {
        return new NonEmptyCallback<Response>() {
            @Override
            public void success(@NonNull Response response) {
                try {
                    CreateCheckResponse checkResponse = parseCheckResponse(response);
                    Long retryAfterMs = checkResponse.getRetryAfterMs();
                    if (retryAfterMs != null) {
                        startCheckWait(appId, retryAfterMs);
                    }
                    if (pendingFailure != null && response.code() == 200) {
                        preferences.removeReportedFailure(pendingFailure);
                    }
                    callback.success(checkResponse);
                } catch (IOException e) {
                    handleRequestFailure(e, callback);
                } catch (Exception e) {
                    callback.error(e);
                }
            }

            @Override
            public void error(@NonNull Exception exception) {
                handleRequestFailure(exception, callback);
            }
        };
    }

    @NonNull
    private String buildCheckUrl(@NonNull String appId) {
        return new HttpUrl.Builder()
            .scheme("https")
            .host(config.getServerDomain())
            .addPathSegment("v1")
            .addPathSegment("live-updates")
            .addPathSegment("apps")
            .addPathSegment(appId)
            .addPathSegment("checks")
            .build()
            .toString();
    }

    @NonNull
    private CreateCheckRequest buildCreateCheckRequest(@NonNull FetchLatestBundleOptions options, @Nullable UpdateFailure pendingFailure)
        throws PackageManager.NameNotFoundException {
        String channel = options.getChannel() == null ? getChannel() : options.getChannel();
        String versionCode = config.getVersionCode() == null ? getVersionCode() : config.getVersionCode();
        String versionName = config.getVersionName() == null ? getVersionName() : config.getVersionName();
        return new CreateCheckRequest()
            .setAppVersionCode(versionCode)
            .setAppVersionName(versionName)
            .setBundleId(getCurrentBundleId())
            .setChannelName(channel)
            .setCustomId(pluginPreferences.getCustomId())
            .setDeviceId(getDeviceId())
            .setFailure(pendingFailure)
            .setOsVersion(String.valueOf(Build.VERSION.SDK_INT))
            .setPlatform("android")
            .setPluginVersion(LiveUpdatePlugin.VERSION)
            .setRuntime("capacitor");
    }

    @NonNull
    private DownloadProgressCallback buildDownloadProgressCallback(@NonNull String bundleId) {
        return (downloadedBytes, totalBytes) -> {
            // The progress cannot be computed without a positive total
            if (totalBytes <= 0) {
                return;
            }
            DownloadProgressCallback listener = downloadBundleProgressListener;
            if (listener != null) {
                listener.onProgress(downloadedBytes, totalBytes);
            }
            if (delegate != null) {
                delegate.handleDownloadBundleProgress(new DownloadBundleProgressEvent(bundleId, downloadedBytes, totalBytes));
            }
        };
    }

    private File buildDownloadsDirectory() {
        return new File(context.getCacheDir(), downloadsDirectory);
    }

    /**
     * Handles the answer to the download of a file from the URL template, without reading any response header.
     */
    @NonNull
    private NonEmptyCallback<Response> buildDownloadWithUrlTemplateCallback(
        @NonNull File file,
        @NonNull FileVerifier verifier,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull EmptyCallback completionCallback
    ) {
        return new NonEmptyCallback<Response>() {
            @Override
            public void success(@NonNull Response response) {
                handleDownloadResponse(
                    response,
                    body -> {
                        LiveUpdateHttpClient.writeResponseBodyToFile(body, file, progressCallback);
                        verifier.verify(file);
                    },
                    completionCallback
                );
            }

            @Override
            public void error(@NonNull Exception exception) {
                handleRequestFailure(exception, completionCallback);
            }
        };
    }

    @NonNull
    private String buildHrefUrl(@NonNull String baseUrl, @NonNull String href) {
        HttpUrl.Builder urlBuilder = HttpUrl.parse(baseUrl).newBuilder();
        urlBuilder.addQueryParameter("href", href);
        return urlBuilder.build().toString();
    }

    @NonNull
    private static LiveUpdateConfig buildLiveUpdateConfig(@NonNull LiveUpdateAppConfig appConfig) {
        LiveUpdateConfig config = new LiveUpdateConfig();
        config.setAppId(appConfig.getAppId());
        // ALWAYS block, because a rolled back bundle stays on disk until the next start and the next sync would select it again.
        config.setAutoBlockRolledBackBundles(true);
        config.setDefaultChannel(appConfig.getChannel());
        if (appConfig.getHttpTimeout() != null) {
            config.setHttpTimeout(appConfig.getHttpTimeout());
        }
        config.setPublicKey(appConfig.getPublicKey());
        if (appConfig.getServerDomain() != null) {
            config.setServerDomain(appConfig.getServerDomain());
        }
        config.setVersionCode(appConfig.getVersionCode());
        config.setVersionName(appConfig.getVersionName());
        return config;
    }

    @NonNull
    private static File buildMainBundlesDirectory(@NonNull Context context) {
        return new File(context.getFilesDir(), MAIN_BUNDLES_DIRECTORY);
    }

    /**
     * @return The configured version name and version code, as far as they are set, such as `1.2.0 (12)`, `1.2.0` or `(12)`.
     * If neither is set, the version name and the version code of the host app.
     */
    @NonNull
    private String buildNativeVersion() throws PackageManager.NameNotFoundException {
        String versionName = config.getVersionName();
        String versionCode = config.getVersionCode();
        if (versionName == null && versionCode == null) {
            return getVersionName() + " (" + getVersionCode() + ")";
        }
        if (versionCode == null) {
            return versionName;
        }
        if (versionName == null) {
            return "(" + versionCode + ")";
        }
        return versionName + " (" + versionCode + ")";
    }

    private void copyCurrentBundleFile(@NonNull String sourceHref, @NonNull File destination) throws IOException {
        String currentBundleId = getCurrentBundleId();
        if (currentBundleId == null) {
            // Create the source input stream
            AssetManager assets = context.getAssets();
            InputStream inputStream = assets.open(defaultWebAssetDir + "/" + sourceHref);
            // Create all destination directories if they do not exist
            destination.getParentFile().mkdirs();
            // Copy the file
            copyFile(inputStream, destination);
        } else {
            File currentBundleDirectory = buildBundleDirectoryFor(currentBundleId);
            // Create the source file
            File source = new File(currentBundleDirectory, sourceHref);
            // Create all destination directories if they do not exist
            destination.getParentFile().mkdirs();
            // Copy the file
            copyFile(source, destination);
        }
    }

    private void copyFile(File input, File output) throws IOException {
        FileInputStream in = new FileInputStream(input);
        FileOutputStream out = new FileOutputStream(output);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = in.read(buffer)) > 0) {
            out.write(buffer, 0, length);
        }
        out.close();
        in.close();
    }

    private void copyFile(InputStream input, File output) throws IOException {
        FileOutputStream out = new FileOutputStream(output);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = input.read(buffer)) > 0) {
            out.write(buffer, 0, length);
        }
        out.close();
        input.close();
    }

    /**
     * A file is copied from the first path of the current bundle with the same checksum. A file that cannot be copied is downloaded.
     *
     * @return The files of the new manifest that must be downloaded, in the order of the new manifest.
     */
    @NonNull
    private List<ManifestItem> copyUnchangedFilesAndListFilesToDownload(
        @NonNull Manifest latestManifest,
        @NonNull File destinationDirectory
    ) {
        Manifest currentManifest = tryLoadCurrentManifest();
        Map<String, String> currentHrefsByChecksum = currentManifest == null ? new HashMap<>() : currentManifest.mapFirstHrefsByChecksum();
        List<ManifestItem> itemsToDownload = new ArrayList<>();
        for (ManifestItem item : latestManifest.getItems()) {
            String sourceHref = currentHrefsByChecksum.get(item.getChecksum());
            File destination = new File(destinationDirectory, item.getHref());
            boolean isCopied = sourceHref != null && tryCopyCurrentBundleFile(sourceHref, destination);
            if (!isCopied) {
                itemsToDownload.add(item);
            }
        }
        return itemsToDownload;
    }

    private void createBundlesDirectory() {
        if (!bundlesDirectory.exists()) {
            bundlesDirectory.mkdirs();
        }
    }

    private PublicKey createPublicKeyFromString(@NonNull String value) throws Exception {
        try {
            value = value.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "").replace("\n", "");
            byte[] byteKey = Base64.decode(value, Base64.DEFAULT);
            X509EncodedKeySpec X509publicKey = new X509EncodedKeySpec(byteKey);
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            return keyFactory.generatePublic(X509publicKey);
        } catch (Exception exception) {
            Logger.error(LiveUpdatePlugin.TAG, exception.getMessage(), exception);
            throw new Exception(LiveUpdatePlugin.ERROR_PUBLIC_KEY_INVALID);
        }
    }

    private File createTemporaryDownloadDirectory() {
        File temporaryDirectory = new File(buildDownloadsDirectory(), UUID.randomUUID().toString());
        temporaryDirectory.mkdirs();
        return temporaryDirectory;
    }

    private void deleteBundleById(@NonNull String bundleId) {
        boolean isBundleOfApp = bundleId.equals(preferences.getBundleId());
        // Delete the bundle directory
        File bundleDirectory = buildBundleDirectoryFor(bundleId);
        deleteFileRecursively(bundleDirectory);
        // Reset the bundle of the app if it is the deleted bundle
        if (isBundleOfApp) {
            saveBundleId(null);
        }
    }

    /**
     * Deletes the leftovers of downloads that were interrupted by a process kill.
     * Only once per process, because other instances may be downloading at this moment.
     */
    private void deleteDownloadsDirectoryOnce() {
        if (downloadsDirectoryDeleted.compareAndSet(false, true)) {
            tryDeleteDownloadsDirectory();
        }
    }

    private static void deleteFileRecursively(@NonNull File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteFileRecursively(child);
                }
            }
        }
        file.delete();
    }

    @NonNull
    private EmptyCallback deleteTemporaryDirectoryOnCompletion(@NonNull File temporaryDirectory, @NonNull EmptyCallback callback) {
        return new EmptyCallback() {
            @Override
            public void success() {
                deleteFileRecursively(temporaryDirectory);
                callback.success();
            }

            @Override
            public void error(@NonNull Exception exception) {
                deleteFileRecursively(temporaryDirectory);
                callback.error(exception);
            }
        };
    }

    /**
     * Only the first object of an app ID in this process deletes, and a second object waits until it is done.
     */
    private void deleteUnusedBundlesOnce() {
        synchronized (appIdsWithUnusedBundlesDeleted) {
            if (appIdsWithUnusedBundlesDeleted.add(getAppId())) {
                // A web view may still show an older bundle after a sync, so the cleanup never runs later.
                deleteUnusedBundles();
            }
        }
    }

    private Call downloadAndVerifyFile(
        @NonNull String url,
        @NonNull File file,
        @Nullable String checksum,
        @Nullable String signature,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull EmptyCallback completionCallback
    ) {
        return httpClient.enqueueWithDeviceId(
            url,
            new NonEmptyCallback<Response>() {
                @Override
                public void success(@NonNull Response response) {
                    handleDownloadResponse(
                        response,
                        body -> {
                            LiveUpdateHttpClient.writeResponseBodyToFile(body, file, progressCallback);

                            // Extract checksum/signature from headers
                            String finalChecksum = checksum == null ? LiveUpdateHttpClient.getChecksumFromResponse(response) : checksum;
                            String finalSignature = signature == null ? LiveUpdateHttpClient.getSignatureFromResponse(response) : signature;

                            // Verify file
                            verifyFile(file, finalChecksum, finalSignature);
                        },
                        completionCallback
                    );
                }

                @Override
                public void error(@NonNull Exception exception) {
                    handleRequestFailure(exception, completionCallback);
                }
            }
        );
    }

    /**
     * Records a failed download as the pending failure of the app, so that the next check reports it.
     */
    private void downloadBundleAndRecordFailure(@NonNull DownloadBundleOptions options, @NonNull EmptyCallback callback) {
        EmptyCallback recordingCallback = new EmptyCallback() {
            @Override
            public void success() {
                callback.success();
            }

            @Override
            public void error(@NonNull Exception exception) {
                String appId = getAppId();
                FailureReason reason = FailureReason.fromException(exception);
                if (appId != null && reason != null) {
                    UpdateFailure failure = new UpdateFailure().setAppId(appId).setBundleId(options.getBundleId()).setReason(reason);
                    preferences.trySetPendingFailure(failure);
                }
                callback.error(exception);
            }
        };
        try {
            verifySignatureCanBeChecked(options);
        } catch (Exception exception) {
            recordingCallback.error(exception);
            return;
        }
        if (options.getArtifactType() == ArtifactType.MANIFEST) {
            downloadBundleOfTypeManifest(options, recordingCallback);
        } else {
            downloadBundleOfTypeZip(options, recordingCallback);
        }
    }

    private Call downloadBundleFile(
        @NonNull DownloadBundleOptions options,
        @NonNull ManifestItem item,
        @NonNull File destinationDirectory,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull EmptyCallback completionCallback
    ) {
        File destinationFile = new File(destinationDirectory, item.getHref());
        destinationFile.getParentFile().mkdirs();
        UrlTemplate urlTemplate = options.getUrlTemplate();
        if (urlTemplate == null) {
            String url = buildHrefUrl(options.getUrl(), item.getHref());
            return downloadAndVerifyFile(url, destinationFile, null, null, progressCallback, completionCallback);
        }
        String checksum = item.getChecksum();
        String url = urlTemplate.buildFileUrl(checksum);
        return httpClient.enqueue(
            url,
            buildDownloadWithUrlTemplateCallback(
                destinationFile,
                file -> verifyChecksum(file, checksum),
                progressCallback,
                completionCallback
            )
        );
    }

    private void downloadBundleFiles(
        @NonNull DownloadBundleOptions options,
        @NonNull List<ManifestItem> filesToDownload,
        @NonNull File destinationDirectory,
        @Nullable DownloadProgressCallback progressCallback,
        @NonNull EmptyCallback completionCallback
    ) {
        if (filesToDownload.isEmpty()) {
            completionCallback.success();
            return;
        }

        // Thread-safe progress tracking
        AtomicLong totalBytesDownloaded = new AtomicLong(0);
        long totalBytesToDownload = 0;
        for (ManifestItem item : filesToDownload) {
            totalBytesToDownload += item.getSizeInBytes();
        }
        final long finalTotalBytesToDownload = totalBytesToDownload;

        // Coordination primitives
        CountDownLatch latch = new CountDownLatch(filesToDownload.size());
        AtomicReference<Exception> firstError = new AtomicReference<>();
        AtomicBoolean completionHandled = new AtomicBoolean(false);
        List<Call> activeCalls = new ArrayList<>();

        // Start all downloads asynchronously (OkHttp's dispatcher handles parallelization)
        for (ManifestItem item : filesToDownload) {
            Call call = downloadBundleFile(
                options,
                item,
                destinationDirectory,
                (downloadedBytes, totalBytes) -> {
                    // Per-file progress
                    if (progressCallback != null) {
                        long totalProgress = totalBytesDownloaded.get() + downloadedBytes;
                        progressCallback.onProgress(totalProgress, finalTotalBytesToDownload);
                    }
                },
                new EmptyCallback() {
                    @Override
                    public void success() {
                        // Update total progress
                        totalBytesDownloaded.addAndGet(item.getSizeInBytes());
                        if (progressCallback != null) {
                            progressCallback.onProgress(totalBytesDownloaded.get(), finalTotalBytesToDownload);
                        }
                        latch.countDown();

                        // Check if this was the last download to complete
                        if (latch.getCount() == 0 && completionHandled.compareAndSet(false, true)) {
                            Exception error = firstError.get();
                            if (error != null) {
                                completionCallback.error(error);
                            } else {
                                // Final progress update
                                if (progressCallback != null) {
                                    progressCallback.onProgress(finalTotalBytesToDownload, finalTotalBytesToDownload);
                                }
                                completionCallback.success();
                            }
                        }
                    }

                    @Override
                    public void error(@NonNull Exception e) {
                        // Capture first error and cancel all remaining downloads
                        if (firstError.compareAndSet(null, e)) {
                            Logger.error(LiveUpdatePlugin.TAG, "Failed to download file: " + item.getHref(), e);
                            // Cancel all in-flight downloads (fail-fast)
                            synchronized (activeCalls) {
                                for (Call activeCall : activeCalls) {
                                    if (!activeCall.isCanceled() && !activeCall.isExecuted()) {
                                        activeCall.cancel();
                                    }
                                }
                            }
                        }
                        latch.countDown();

                        // Check if this was the last download to complete
                        if (latch.getCount() == 0 && completionHandled.compareAndSet(false, true)) {
                            completionCallback.error(firstError.get());
                        }
                    }
                }
            );
            synchronized (activeCalls) {
                activeCalls.add(call);
            }
        }
    }

    private void downloadBundleOfTypeManifest(@NonNull DownloadBundleOptions options, @NonNull EmptyCallback completionCallback) {
        String bundleId = options.getBundleId();
        // Create a temporary directory that is deleted once the download completed or failed
        File temporaryDirectory = createTemporaryDownloadDirectory();
        EmptyCallback callback = deleteTemporaryDirectoryOnCompletion(temporaryDirectory, completionCallback);
        File latestManifestFile = new File(temporaryDirectory, manifestFileName);
        EmptyCallback addBundleCallback = runOnSuccess(callback, () -> {
            addBundleOfTypeManifest(bundleId, temporaryDirectory);
            callback.success();
        });
        EmptyCallback downloadFilesCallback = runOnSuccess(callback, () -> {
            Manifest latestManifest = loadManifest(latestManifestFile);
            if (latestManifest == null) {
                throw new Exception(LiveUpdatePlugin.ERROR_MANIFEST_INVALID);
            }
            List<ManifestItem> itemsToDownload = copyUnchangedFilesAndListFilesToDownload(latestManifest, temporaryDirectory);
            int copiedFileCount = latestManifest.getItems().size() - itemsToDownload.size();
            Logger.debug(
                LiveUpdatePlugin.TAG,
                "Copied " + copiedFileCount + " unchanged files. Downloading " + itemsToDownload.size() + " files."
            );
            downloadBundleFiles(options, itemsToDownload, temporaryDirectory, buildDownloadProgressCallback(bundleId), addBundleCallback);
        });
        try {
            downloadManifestFile(options, latestManifestFile, downloadFilesCallback);
        } catch (Exception e) {
            callback.error(e);
        }
    }

    private void downloadBundleOfTypeZip(@NonNull DownloadBundleOptions options, @NonNull EmptyCallback completionCallback) {
        String bundleId = options.getBundleId();
        // Create a temporary directory that is deleted once the download completed or failed
        File temporaryDirectory = createTemporaryDownloadDirectory();
        EmptyCallback callback = deleteTemporaryDirectoryOnCompletion(temporaryDirectory, completionCallback);
        File zipFile = new File(temporaryDirectory, "bundle.zip");
        try {
            // Download the bundle
            downloadZipFile(
                options,
                zipFile,
                buildDownloadProgressCallback(bundleId),
                new EmptyCallback() {
                    @Override
                    public void success() {
                        try {
                            // Add the bundle
                            addBundleOfTypeZip(bundleId, zipFile);
                            callback.success();
                        } catch (Exception e) {
                            callback.error(e);
                        }
                    }

                    @Override
                    public void error(@NonNull Exception exception) {
                        callback.error(exception);
                    }
                }
            );
        } catch (Exception e) {
            callback.error(e);
        }
    }

    /**
     * Joins the running download of the same bundle, if there is one, so that a bundle is downloaded only once.
     * A bundle that is on disk already is not downloaded.
     */
    private void downloadBundleOnce(@NonNull CreateCheckResponseBundle bundle, @NonNull EmptyCallback callback) {
        String bundleId = bundle.getId();
        File bundleDirectory = buildBundleDirectoryFor(bundleId);
        boolean isBundleOnDisk;
        synchronized (bundleDownloads) {
            List<EmptyCallback> waitingCallbacks = bundleDownloads.get(bundleDirectory);
            if (waitingCallbacks != null) {
                waitingCallbacks.add(callback);
                return;
            }
            isBundleOnDisk = hasBundleById(bundleId);
            if (!isBundleOnDisk) {
                waitingCallbacks = new ArrayList<>();
                waitingCallbacks.add(callback);
                bundleDownloads.put(bundleDirectory, waitingCallbacks);
            }
        }
        // NEVER call a callback while the lock is held.
        if (isBundleOnDisk) {
            callback.success();
            return;
        }
        downloadBundleAndRecordFailure(
            new DownloadBundleOptions(bundle),
            new EmptyCallback() {
                @Override
                public void success() {
                    for (EmptyCallback waitingCallback : removeWaitingCallbacks(bundleDirectory)) {
                        waitingCallback.success();
                    }
                }

                @Override
                public void error(@NonNull Exception exception) {
                    for (EmptyCallback waitingCallback : removeWaitingCallbacks(bundleDirectory)) {
                        waitingCallback.error(exception);
                    }
                }
            }
        );
    }

    private void downloadManifestFile(@NonNull DownloadBundleOptions options, @NonNull File manifestFile, @NonNull EmptyCallback callback) {
        UrlTemplate urlTemplate = options.getUrlTemplate();
        if (urlTemplate == null) {
            String url = buildHrefUrl(options.getUrl(), manifestFileName);
            downloadAndVerifyFile(url, manifestFile, null, null, null, callback);
            return;
        }
        httpClient.enqueue(
            urlTemplate.buildFileUrl(options.getChecksum()),
            buildDownloadWithUrlTemplateCallback(manifestFile, file -> verifyFirstFileWithUrlTemplate(file, options), null, callback)
        );
    }

    private void downloadZipFile(
        @NonNull DownloadBundleOptions options,
        @NonNull File zipFile,
        @NonNull DownloadProgressCallback progressCallback,
        @NonNull EmptyCallback completionCallback
    ) {
        UrlTemplate urlTemplate = options.getUrlTemplate();
        if (urlTemplate == null) {
            downloadAndVerifyFile(
                options.getUrl(),
                zipFile,
                options.getChecksum(),
                options.getSignature(),
                progressCallback,
                completionCallback
            );
            return;
        }
        httpClient.enqueueWithoutCompression(
            urlTemplate.buildFileUrl(options.getChecksum()),
            buildDownloadWithUrlTemplateCallback(
                zipFile,
                file -> verifyFirstFileWithUrlTemplate(file, options),
                progressCallback,
                completionCallback
            )
        );
    }

    private void fetchCheck(@NonNull FetchLatestBundleOptions options, @NonNull NonEmptyCallback<CreateCheckResponse> callback) {
        try {
            String appId = requireAppId();
            if (isCheckWaiting(appId)) {
                Logger.debug(LiveUpdatePlugin.TAG, "No update available. No check was made because the server asked to wait.");
                callback.success(CreateCheckResponse.createWithoutUpdate());
                return;
            }
            UpdateFailure pendingFailure = getPendingFailure(appId);
            JSONObject body = buildCreateCheckRequest(options, pendingFailure).toJSONObject();
            String url = buildCheckUrl(appId);
            Logger.debug(LiveUpdatePlugin.TAG, "Creating check: " + url + " " + body);

            httpClient.enqueuePost(url, body, buildCheckCallback(appId, pendingFailure, callback));
        } catch (Exception e) {
            callback.error(e);
        }
    }

    private void fetchCheckAndDownloadLatestBundle(
        @NonNull FetchLatestBundleOptions options,
        @NonNull NonEmptyCallback<DownloadLatestBundleResult> callback
    ) {
        fetchCheck(
            options,
            new NonEmptyCallback<CreateCheckResponse>() {
                @Override
                public void success(@NonNull CreateCheckResponse response) {
                    try {
                        handleDownloadLatestBundleCheckResponse(response, callback);
                    } catch (Exception e) {
                        callback.error(e);
                    }
                }

                @Override
                public void error(@NonNull Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    @Nullable
    private String getAppId() {
        return delegate == null ? config.getAppId() : delegate.getAppId();
    }

    @Nullable
    private String getChannel() {
        return delegate == null ? config.getDefaultChannel() : delegate.getChannel();
    }

    private byte[] getChecksumForFileAsBytes(@NonNull File file) throws Exception {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            BufferedSource source = Okio.buffer(Okio.source(file));
            Buffer buffer = new Buffer();
            for (long bytesRead; (bytesRead = source.read(buffer, 2048)) != -1; ) {
                digest.update(buffer.readByteArray());
            }
            source.close();
            return digest.digest();
        } catch (IOException exception) {
            Logger.error(LiveUpdatePlugin.TAG, exception.getMessage(), exception);
            throw new Exception(LiveUpdatePlugin.ERROR_CHECKSUM_CALCULATION_FAILED);
        }
    }

    private String getChecksumForFileAsString(@NonNull File file) throws Exception {
        byte[] checksumBytes = getChecksumForFileAsBytes(file);
        StringBuilder checksum = new StringBuilder();
        for (byte checksumByte : checksumBytes) {
            checksum.append(Integer.toString((checksumByte & 0xff) + 0x100, 16).substring(1));
        }
        return checksum.toString();
    }

    /**
     * @return The bundle that the app shows, or `null` for the built-in bundle.
     */
    @Nullable
    private String getCurrentBundleId() {
        return delegate == null ? getBundleId() : delegate.getCurrentBundleId();
    }

    private static PackageInfo getPackageInfo(@NonNull Context context) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return context.getPackageManager().getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0));
        } else {
            return context.getPackageManager().getPackageInfo(packageName, 0);
        }
    }

    @Nullable
    private UpdateFailure getPendingFailure(@NonNull String appId) {
        UpdateFailure failure = preferences.getPendingFailure();
        if (failure == null || !appId.equals(failure.getAppId())) {
            return null;
        }
        return failure;
    }

    private void handleDownloadLatestBundleCheckResponse(
        @NonNull CreateCheckResponse response,
        @NonNull NonEmptyCallback<DownloadLatestBundleResult> callback
    ) {
        CreateCheckResponseBundle bundle = response.getBundle();
        if (response.getResult() != CheckResult.AVAILABLE || bundle == null) {
            callback.success(new DownloadLatestBundleResult());
            return;
        }
        String latestBundleId = bundle.getId();
        if (preferences.getBlockedBundleIds().contains(latestBundleId)) {
            Logger.warn(LiveUpdatePlugin.TAG, "Bundle is blocked and will not be downloaded.");
            callback.success(new DownloadLatestBundleResult());
            return;
        }
        if (hasBundleById(latestBundleId)) {
            if (latestBundleId.equals(getCurrentBundleId())) {
                callback.success(new DownloadLatestBundleResult());
                return;
            }
            callback.success(new DownloadLatestBundleResult(bundle));
            return;
        }
        if (isSignatureVerificationFailureRecorded(latestBundleId)) {
            Logger.warn(
                LiveUpdatePlugin.TAG,
                "Bundle failed the signature verification with this public key before and will not be downloaded."
            );
            callback.error(new Exception(LiveUpdatePlugin.ERROR_SIGNATURE_VERIFICATION_FAILED));
            return;
        }
        downloadBundleOnce(
            bundle,
            new EmptyCallback() {
                @Override
                public void success() {
                    callback.success(new DownloadLatestBundleResult(bundle));
                }

                @Override
                public void error(@NonNull Exception exception) {
                    // Only a bundle with a URL template is checked against its checksum before its signature. So only then the bytes cannot be the cause.
                    if (
                        bundle.getUrlTemplate() != null &&
                        LiveUpdatePlugin.ERROR_SIGNATURE_VERIFICATION_FAILED.equals(exception.getMessage())
                    ) {
                        recordSignatureVerificationFailure(latestBundleId);
                    }
                    callback.error(exception);
                }
            }
        );
    }

    private void handleDownloadResponse(
        @NonNull Response response,
        @NonNull ResponseBodyHandler bodyHandler,
        @NonNull EmptyCallback completionCallback
    ) {
        try {
            if (response.isSuccessful()) {
                bodyHandler.handle(response.body());
                completionCallback.success();
            } else {
                String errorMessage = response.body().string();
                CustomException exception = CustomExceptions.requestFailed(LiveUpdatePlugin.ERROR_DOWNLOAD_FAILED);
                Logger.error(LiveUpdatePlugin.TAG, errorMessage, exception);
                completionCallback.error(exception);
            }
        } catch (IOException e) {
            handleRequestFailure(e, completionCallback);
        } catch (Exception e) {
            completionCallback.error(e);
        }
    }

    private void handleRequestFailure(@NonNull Exception exception, @NonNull Callback callback) {
        Logger.error(LiveUpdatePlugin.TAG, exception.getMessage(), exception);
        if (exception instanceof SocketTimeoutException) {
            callback.error(CustomExceptions.requestFailed(LiveUpdatePlugin.ERROR_HTTP_TIMEOUT));
        } else if (exception.getMessage() == null) {
            callback.error(CustomExceptions.requestFailed(LiveUpdatePlugin.ERROR_UNKNOWN_ERROR));
        } else {
            callback.error(CustomExceptions.requestFailed(exception.getMessage()));
        }
    }

    private boolean hasBundleById(@NonNull String bundleId) {
        File bundleDirectory = buildBundleDirectoryFor(bundleId);
        return bundleDirectory.exists();
    }

    private boolean isBundleInUse(@NonNull String bundleId) {
        return bundleId.equals(getCurrentBundleId()) || bundleId.equals(preferences.getBundleId());
    }

    private boolean isChecksumValid(@NonNull File file, @NonNull String checksum) throws Exception {
        String receivedChecksum = getChecksumForFileAsString(file);
        return checksum.equals(receivedChecksum);
    }

    /**
     * The wait is the time that the server asked for after a 429 or a 503.
     */
    private boolean isCheckWaiting(@NonNull String appId) {
        Long waitEndsAt = checkWaitEndsAt.get(appId);
        return waitEndsAt != null && SystemClock.elapsedRealtime() < waitEndsAt;
    }

    private boolean isSignatureVerificationFailureRecorded(@NonNull String bundleId) {
        SignatureVerificationFailure failure = preferences.getSignatureVerificationFailure();
        return failure != null && bundleId.equals(failure.getBundleId()) && Objects.equals(failure.getPublicKey(), config.getPublicKey());
    }

    private boolean isSignatureValid(@NonNull File file, @NonNull String signature, @NonNull String keyAsString) throws Exception {
        PublicKey key = createPublicKeyFromString(keyAsString);
        return isSignatureValid(file, signature, key);
    }

    private boolean isSignatureValid(@NonNull File file, @NonNull String signature, @NonNull PublicKey key) throws Exception {
        try {
            byte[] signatureBytes = Base64.decode(signature, Base64.DEFAULT);
            Signature sig = Signature.getInstance("SHA256withRSA");
            sig.initVerify(key);
            BufferedSource source = Okio.buffer(Okio.source(file));
            Buffer buffer = new Buffer();
            for (long bytesRead; (bytesRead = source.read(buffer, 2048)) != -1; ) {
                sig.update(buffer.readByteArray());
            }
            source.close();
            return sig.verify(signatureBytes);
        } catch (Exception exception) {
            Logger.error(LiveUpdatePlugin.TAG, exception.getMessage(), exception);
            throw new Exception(LiveUpdatePlugin.ERROR_SIGNATURE_VERIFICATION_FAILED);
        }
    }

    /**
     * @return The manifest of the current bundle, or `null` if it has none or it cannot be used.
     */
    @Nullable
    private Manifest loadCurrentManifest() throws IOException {
        String currentBundleId = getCurrentBundleId();
        if (currentBundleId == null) {
            if (defaultWebAssetDir == null) {
                return null;
            }
            AssetManager assets = context.getAssets();
            boolean manifestFileExists = Arrays.asList(assets.list(defaultWebAssetDir)).contains(manifestFileName);
            if (!manifestFileExists) {
                return null;
            }
            return Manifest.parse(readText(Okio.buffer(Okio.source(assets.open(defaultWebAssetDir + "/" + manifestFileName)))));
        }
        File manifestFile = new File(buildBundleDirectoryFor(currentBundleId), manifestFileName);
        if (!manifestFile.exists()) {
            return null;
        }
        return loadManifest(manifestFile);
    }

    /**
     * @return The manifest, or `null` if it cannot be used.
     */
    @Nullable
    private Manifest loadManifest(@NonNull File manifestFile) throws IOException {
        return Manifest.parse(readText(Okio.buffer(Okio.source(manifestFile))));
    }

    private void logNoUpdateReason(@NonNull CreateCheckResponse response, int statusCode) {
        if (statusCode != 200) {
            Logger.debug(LiveUpdatePlugin.TAG, "No update available. The server answered with status " + statusCode + ".");
        } else if (response.getResult() == CheckResult.SKIPPED) {
            Logger.debug(LiveUpdatePlugin.TAG, "No update available. The check was skipped with the reason " + response.getReason() + ".");
        } else if (response.getResult() == CheckResult.UP_TO_DATE) {
            Logger.debug(LiveUpdatePlugin.TAG, "The app is up to date.");
        } else {
            Logger.debug(LiveUpdatePlugin.TAG, "No update available.");
        }
    }

    @NonNull
    private CreateCheckResponse parseCheckResponse(@NonNull Response response) throws CustomException, IOException {
        String body = response.body().string();
        Logger.debug(LiveUpdatePlugin.TAG, "Check response: " + response.code() + " " + body);
        CreateCheckResponse checkResponse = CreateCheckResponse.parse(response.code(), response.header("Retry-After"), body);
        if (checkResponse.getResult() != CheckResult.AVAILABLE) {
            logNoUpdateReason(checkResponse, response.code());
        }
        return checkResponse;
    }

    @NonNull
    private String readText(@NonNull BufferedSource source) throws IOException {
        try (source) {
            return source.readUtf8();
        }
    }

    private void recordSignatureVerificationFailure(@NonNull String bundleId) {
        preferences.trySetSignatureVerificationFailure(
            new SignatureVerificationFailure().setBundleId(bundleId).setPublicKey(config.getPublicKey())
        );
    }

    /**
     * @return The callbacks that wait for the download, or an empty list if none are registered.
     */
    @NonNull
    private static List<EmptyCallback> removeWaitingCallbacks(@NonNull File bundleDirectory) {
        synchronized (bundleDownloads) {
            List<EmptyCallback> waitingCallbacks = bundleDownloads.remove(bundleDirectory);
            return waitingCallbacks == null ? new ArrayList<>() : waitingCallbacks;
        }
    }

    @NonNull
    private String requireAppId() throws Exception {
        String appId = getAppId();
        if (appId == null || appId.isEmpty()) {
            throw new Exception(LiveUpdatePlugin.ERROR_APP_ID_MISSING);
        }
        return appId;
    }

    /**
     * @return A callback that runs the step on success and passes every error, also one of the step, to the given callback.
     */
    @NonNull
    private EmptyCallback runOnSuccess(@NonNull EmptyCallback callback, @NonNull CallbackStep step) {
        return new EmptyCallback() {
            @Override
            public void success() {
                try {
                    step.run();
                } catch (Exception e) {
                    callback.error(e);
                }
            }

            @Override
            public void error(@NonNull Exception exception) {
                callback.error(exception);
            }
        };
    }

    /**
     * The one place that writes the bundle of the app, so that the delegate learns of every change.
     */
    private void saveBundleId(@Nullable String bundleId) {
        preferences.setBundleId(bundleId);
        if (delegate != null) {
            delegate.handleNextBundleSet(bundleId);
        }
    }

    @Nullable
    private File searchIndexHtmlFile(@NonNull File directory) {
        File[] files = directory.listFiles();
        if (files == null) {
            return null;
        }
        String[] fileNames = new String[files.length];
        for (int i = 0; i < files.length; i++) {
            fileNames[i] = files[i].getName();
        }
        if (Arrays.asList(fileNames).contains("index.html")) {
            return new File(directory, "index.html");
        } else {
            for (File file : files) {
                if (file.isDirectory()) {
                    File indexHtmlFile = searchIndexHtmlFile(file);
                    if (indexHtmlFile != null) {
                        return indexHtmlFile;
                    }
                }
            }
        }
        return null;
    }

    private void startCheckWait(@NonNull String appId, long retryAfterMs) {
        checkWaitEndsAt.put(appId, SystemClock.elapsedRealtime() + retryAfterMs);
    }

    /**
     * @return `true` if the file was copied.
     */
    private boolean tryCopyCurrentBundleFile(@NonNull String sourceHref, @NonNull File destination) {
        try {
            copyCurrentBundleFile(sourceHref, destination);
            return true;
        } catch (IOException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to copy file: " + sourceHref);
            return false;
        }
    }

    private void tryDeleteDownloadsDirectory() {
        deleteFileRecursively(buildDownloadsDirectory());
    }

    /**
     * A current manifest that is missing or cannot be used means that every file is downloaded.
     */
    @Nullable
    private Manifest tryLoadCurrentManifest() {
        try {
            return loadCurrentManifest();
        } catch (IOException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to read the current manifest: " + exception.getMessage());
            return null;
        }
    }

    private File unzipDownloadedBundle(@NonNull File zipFile) throws IOException {
        File destination = new File(zipFile.getParentFile(), "bundle");
        String destinationPath = destination.getPath();
        ZipFile zip = new ZipFile(zipFile);
        // Clear stored Unix permissions to prevent EACCES errors on newer Android versions
        // where restrictive directory permissions from the zip block file creation.
        for (FileHeader fileHeader : zip.getFileHeaders()) {
            fileHeader.setExternalFileAttributes(null);
        }
        zip.extractAll(destinationPath);
        return destination;
    }

    private void verifyChecksum(@NonNull File file, @NonNull String checksum) throws Exception {
        boolean verified = isChecksumValid(file, checksum);
        if (!verified) {
            throw new Exception(LiveUpdatePlugin.ERROR_CHECKSUM_MISMATCH);
        }
    }

    private void verifyFile(@NonNull File file, @Nullable String checksum, @Nullable String signature) throws Exception {
        String publicKey = config.getPublicKey();
        if (publicKey != null) {
            verifySignature(file, signature, publicKey);
        }
        // Verify the checksum
        else if (checksum != null) {
            verifyChecksum(file, checksum);
        }
    }

    /**
     * Verifies the zip file or the manifest of a bundle with a URL template: the checksum always,
     * and the signature as well if a public key is configured.
     */
    private void verifyFirstFileWithUrlTemplate(@NonNull File file, @NonNull DownloadBundleOptions options) throws Exception {
        verifyChecksum(file, options.getChecksum());
        String publicKey = config.getPublicKey();
        if (publicKey != null) {
            verifySignature(file, options.getSignature(), publicKey);
        }
    }

    private void verifySignature(@NonNull File file, @Nullable String signature, @NonNull String publicKey) throws Exception {
        if (signature == null) {
            throw new Exception(LiveUpdatePlugin.ERROR_SIGNATURE_MISSING);
        }
        boolean verified = isSignatureValid(file, signature, publicKey);
        if (!verified) {
            throw new Exception(LiveUpdatePlugin.ERROR_SIGNATURE_VERIFICATION_FAILED);
        }
    }

    private void verifySignatureCanBeChecked(@NonNull DownloadBundleOptions options) throws Exception {
        String publicKey = config.getPublicKey();
        if (publicKey == null) {
            return;
        }
        // Without a URL template, the signature can still come with the response of the download.
        if (options.getUrlTemplate() != null && options.getSignature() == null) {
            throw new Exception(LiveUpdatePlugin.ERROR_SIGNATURE_MISSING);
        }
        createPublicKeyFromString(publicKey);
    }
}
