package com.example.plugin;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateApp;
import io.capawesome.capacitorjs.plugins.liveupdate.LiveUpdateAppConfig;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.SyncResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import java.io.File;
import org.json.JSONObject;

/**
 * Calls the native API of the live update plugin, so that the web page can test it.
 */
@CapacitorPlugin(name = "LiveUpdateAppTest")
public class LiveUpdateAppTestPlugin extends Plugin {

    private static final String TAG = "LiveUpdateAppTest";

    @PluginMethod
    public void fetchLatestBundle(PluginCall call) {
        try {
            createLiveUpdateApp(call).fetchLatestBundle(
                new NonEmptyCallback<FetchLatestBundleResult>() {
                    @Override
                    public void success(@NonNull FetchLatestBundleResult result) {
                        JSObject latestBundle = new JSObject();
                        latestBundle.put("bundleId", result.getBundleId() == null ? JSONObject.NULL : result.getBundleId());
                        latestBundle.put(
                            "customProperties",
                            result.getCustomProperties() == null ? JSONObject.NULL : result.getCustomProperties()
                        );
                        call.resolve(latestBundle);
                    }

                    @Override
                    public void error(Exception exception) {
                        call.reject(exception.getMessage());
                    }
                }
            );
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void getBundleDirectory(PluginCall call) {
        try {
            File directory = createLiveUpdateApp(call).getBundleDirectory();
            JSObject result = new JSObject();
            result.put("directory", directory == null ? JSONObject.NULL : directory.getAbsolutePath());
            call.resolve(result);
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void getBundleId(PluginCall call) {
        try {
            String bundleId = createLiveUpdateApp(call).getBundleId();
            JSObject result = new JSObject();
            result.put("bundleId", bundleId == null ? JSONObject.NULL : bundleId);
            call.resolve(result);
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void rollback(PluginCall call) {
        try {
            LiveUpdateApp app = createLiveUpdateApp(call);
            String bundleId = call.getString("bundleId", app.getBundleId());
            if (bundleId == null) {
                call.reject("The app has no bundle.");
                return;
            }
            app.rollback(bundleId);
            call.resolve();
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @PluginMethod
    public void sync(PluginCall call) {
        try {
            LiveUpdateApp app = createLiveUpdateApp(call);
            app.setDownloadBundleProgressListener((downloadedBytes, totalBytes) ->
                Logger.info(TAG, "Download progress: " + downloadedBytes + "/" + totalBytes)
            );
            app.sync(
                new NonEmptyCallback<SyncResult>() {
                    @Override
                    public void success(@NonNull SyncResult result) {
                        JSObject syncResult = new JSObject();
                        syncResult.put("nextBundleId", result.getNextBundleId() == null ? JSONObject.NULL : result.getNextBundleId());
                        syncResult.put(
                            "customProperties",
                            result.getCustomProperties() == null ? JSONObject.NULL : result.getCustomProperties()
                        );
                        call.resolve(syncResult);
                    }

                    @Override
                    public void error(Exception exception) {
                        call.reject(exception.getMessage());
                    }
                }
            );
        } catch (Exception exception) {
            call.reject(exception.getMessage());
        }
    }

    @NonNull
    private LiveUpdateApp createLiveUpdateApp(@NonNull PluginCall call) throws Exception {
        LiveUpdateAppConfig config = new LiveUpdateAppConfig(call.getString("appId", ""));
        String channel = call.getString("channel");
        if (channel != null) {
            config.setChannel(channel);
        }
        String versionCode = call.getString("versionCode");
        if (versionCode != null) {
            config.setVersionCode(versionCode);
        }
        String versionName = call.getString("versionName");
        if (versionName != null) {
            config.setVersionName(versionName);
        }
        return new LiveUpdateApp(getContext(), config);
    }
}
