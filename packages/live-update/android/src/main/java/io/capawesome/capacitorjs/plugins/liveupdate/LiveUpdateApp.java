package io.capawesome.capacitorjs.plugins.liveupdate;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponse;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponseBundle;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.SyncResult;
import io.capawesome.capacitorjs.plugins.liveupdate.enums.CheckResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * One Capawesome Cloud app on the device, for example a web app in a web view other than the one of Capacitor.
 * It has its own bundle folder and its own state, and never touches the state of the main web app.
 * All objects with the same app ID share the same state.
 */
public class LiveUpdateApp {

    private static final Pattern APP_ID_PATTERN = Pattern.compile(
        "[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}"
    );

    /** The app IDs whose unused bundles were deleted in this process. */
    private static final Set<String> appIdsWithUnusedBundlesDeleted = new HashSet<>();

    /** The callbacks that wait for a download in flight, per bundle ID, so that a bundle is downloaded only once. */
    private static final Map<String, List<EmptyCallback>> bundleDownloads = new HashMap<>();

    @NonNull
    private final String appId;

    @NonNull
    private final LiveUpdateAppPreferences appPreferences;

    @Nullable
    private final String channel;

    @NonNull
    private final LiveUpdate liveUpdate;

    public LiveUpdateApp(@NonNull Context context, @NonNull LiveUpdateAppConfig config) throws Exception {
        this.appId = requireValidAppId(config.getAppId());
        this.channel = config.getChannel();
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences(
            LiveUpdateAppPreferences.SHARED_PREFERENCES_NAME,
            Context.MODE_PRIVATE
        );
        this.appPreferences = new LiveUpdateAppPreferences(sharedPreferences, appId);
        this.liveUpdate = new LiveUpdate(buildLiveUpdateConfig(config), applicationContext, appPreferences);
        appPreferences.resetBundleIdIfNativeVersionChanged(buildNativeVersion());
        deleteUnusedBundlesOnce();
    }

    public void fetchLatestBundle(@NonNull NonEmptyCallback<FetchLatestBundleResult> callback) {
        liveUpdate.fetchLatestBundle(buildFetchLatestBundleOptions(), callback);
    }

    /**
     * @return The folder of the bundle of this app, or `null` if it has none.
     */
    @Nullable
    public File getBundleDirectory() {
        String bundleId = getBundleId();
        return bundleId == null ? null : liveUpdate.getBundleDirectory(bundleId);
    }

    /**
     * @return The bundle ID of this app, or `null` if it has none or its folder is not on disk.
     */
    @Nullable
    public String getBundleId() {
        return liveUpdate.getCurrentBundleId();
    }

    /**
     * Downloads the latest bundle, if it is not on disk yet, and makes it the bundle of this app at once.
     */
    public void sync(@NonNull NonEmptyCallback<SyncResult> callback) {
        liveUpdate.fetchCheck(
            buildFetchLatestBundleOptions(),
            new NonEmptyCallback<CreateCheckResponse>() {
                @Override
                public void success(@NonNull CreateCheckResponse response) {
                    handleSyncCheckResponse(response, callback);
                }

                @Override
                public void error(@NonNull Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    @NonNull
    static String requireValidAppId(@NonNull String appId) throws Exception {
        // The app ID is a folder name, and the cleanup deletes folders.
        if (!APP_ID_PATTERN.matcher(appId).matches()) {
            throw new Exception(LiveUpdatePlugin.ERROR_APP_ID_INVALID);
        }
        return appId;
    }

    @NonNull
    private FetchLatestBundleOptions buildFetchLatestBundleOptions() {
        return new FetchLatestBundleOptions(appId, getBundleId(), channel);
    }

    @NonNull
    private static LiveUpdateConfig buildLiveUpdateConfig(@NonNull LiveUpdateAppConfig appConfig) {
        LiveUpdateConfig config = new LiveUpdateConfig();
        config.setAppId(appConfig.getAppId());
        config.setDefaultChannel(appConfig.getChannel());
        if (appConfig.getHttpTimeout() != null) {
            config.setHttpTimeout(appConfig.getHttpTimeout());
        }
        config.setPublicKey(appConfig.getPublicKey());
        if (appConfig.getServerDomain() != null) {
            config.setServerDomain(appConfig.getServerDomain());
        }
        config.setVersionName(appConfig.getVersionName());
        return config;
    }

    /**
     * @return The configured version name, or else the version name and the version code of the host app.
     */
    @NonNull
    private String buildNativeVersion() throws PackageManager.NameNotFoundException {
        String versionName = liveUpdate.getConfig().getVersionName();
        if (versionName != null) {
            return versionName;
        }
        return liveUpdate.getVersionName() + " (" + liveUpdate.getVersionCodeAsString() + ")";
    }

    /**
     * Only the first object of an app ID in this process deletes, and a second object waits until it is done.
     */
    private void deleteUnusedBundlesOnce() {
        synchronized (appIdsWithUnusedBundlesDeleted) {
            if (appIdsWithUnusedBundlesDeleted.add(appId)) {
                // A web view may still show an older bundle after a sync, so the cleanup never runs later.
                liveUpdate.deleteUnusedBundles();
            }
        }
    }

    /**
     * Joins the running download of the same bundle, if there is one, so that a bundle is downloaded only once.
     * A bundle that is on disk already is not downloaded.
     */
    private void downloadBundleOnce(@NonNull CreateCheckResponseBundle bundle, @NonNull EmptyCallback callback) {
        String bundleId = bundle.getId();
        boolean isBundleOnDisk;
        synchronized (bundleDownloads) {
            List<EmptyCallback> waitingCallbacks = bundleDownloads.get(bundleId);
            if (waitingCallbacks != null) {
                waitingCallbacks.add(callback);
                return;
            }
            isBundleOnDisk = liveUpdate.getBundleDirectory(bundleId) != null;
            if (!isBundleOnDisk) {
                waitingCallbacks = new ArrayList<>();
                waitingCallbacks.add(callback);
                bundleDownloads.put(bundleId, waitingCallbacks);
            }
        }
        // NEVER call a callback while the lock is held.
        if (isBundleOnDisk) {
            callback.success();
            return;
        }
        liveUpdate.downloadBundle(
            new DownloadBundleOptions(bundle, appId),
            new EmptyCallback() {
                @Override
                public void success() {
                    for (EmptyCallback waitingCallback : removeWaitingCallbacks(bundleId)) {
                        waitingCallback.success();
                    }
                }

                @Override
                public void error(@NonNull Exception exception) {
                    for (EmptyCallback waitingCallback : removeWaitingCallbacks(bundleId)) {
                        waitingCallback.error(exception);
                    }
                }
            }
        );
    }

    private void handleSyncCheckResponse(@NonNull CreateCheckResponse response, @NonNull NonEmptyCallback<SyncResult> callback) {
        CreateCheckResponseBundle bundle = response.getBundle();
        if (response.getResult() != CheckResult.AVAILABLE || bundle == null || bundle.getId().equals(getBundleId())) {
            callback.success(new SyncResult(null, null));
            return;
        }
        downloadBundleOnce(
            bundle,
            new EmptyCallback() {
                @Override
                public void success() {
                    appPreferences.setBundleId(bundle.getId());
                    callback.success(new SyncResult(bundle.getCustomProperties(), bundle.getId()));
                }

                @Override
                public void error(@NonNull Exception exception) {
                    callback.error(exception);
                }
            }
        );
    }

    /**
     * @return The callbacks that wait for the download, or an empty list if none are registered.
     */
    @NonNull
    private static List<EmptyCallback> removeWaitingCallbacks(@NonNull String bundleId) {
        synchronized (bundleDownloads) {
            List<EmptyCallback> waitingCallbacks = bundleDownloads.remove(bundleId);
            return waitingCallbacks == null ? new ArrayList<>() : waitingCallbacks;
        }
    }
}
