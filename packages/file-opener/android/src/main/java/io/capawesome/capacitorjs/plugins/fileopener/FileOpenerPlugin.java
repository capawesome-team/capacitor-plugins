package io.capawesome.capacitorjs.plugins.fileopener;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "FileOpener")
public class FileOpenerPlugin extends Plugin {

    public static final String TAG = "FileOpenerPlugin";

    public static final String ERROR_PATH_MISSING = "path must be provided.";
    public static final String ERROR_FILE_NOT_EXIST = "File does not exist.";
    public static final String ERROR_CODE_FILE_NOT_FOUND = "FILE_NOT_FOUND";

    private FileOpener implementation;

    @Override
    public void load() {
        implementation = new FileOpener(this);
    }

    @PluginMethod
    public void openFile(PluginCall call) {
        try {
            String path = call.getString("path");
            if (path == null) {
                call.reject(ERROR_PATH_MISSING);
                return;
            }
            String mimeType = call.getString("mimeType");

            boolean fileExists = implementation.isFileExists(path);
            if (!fileExists) {
                call.reject(ERROR_FILE_NOT_EXIST, ERROR_CODE_FILE_NOT_FOUND);
                return;
            }
            Uri uri = implementation.getUriByPath(path);

            try {
                Intent intent = implementation.createIntent(uri, mimeType);
                getActivity().startActivity(intent);
                call.resolve();
            } catch (ActivityNotFoundException exception) {
                rejectCallAsUnavailable(call);
            }
        } catch (Exception exception) {
            String message = exception.getMessage();
            Log.e(TAG, message);
            call.reject(message);
        }
    }

    private void rejectCallAsUnavailable(@NonNull PluginCall call) {
        call.unavailable("This method is not available on this device.");
    }
}
