package io.capawesome.capacitorjs.plugins.liveupdate;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Bridge;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.DownloadBundleProgressEvent;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.NextBundleSetEvent;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DeleteBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.DownloadLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchChannelsOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.FetchLatestBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetChannelOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetConfigOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetCustomIdOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SetNextBundleOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.options.SyncOptions;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.DownloadLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchChannelsResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.FetchLatestBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetBlockedBundlesResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetBundlesResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetChannelResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetConfigResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetCurrentBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetCustomIdResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetDeviceIdResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetDownloadedBundlesResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetNextBundleResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetVersionCodeResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.GetVersionNameResult;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.results.IsSyncingResult;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.LiveUpdateAppDelegate;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.NonEmptyCallback;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.Result;
import java.io.File;

/**
 * The live updates of the main web app in the web view of Capacitor. The {@link LiveUpdateApp} of the main web app does the work.
 */
public class LiveUpdate implements LiveUpdateAppDelegate {

    @NonNull
    private final LiveUpdateApp app;

    private final long autoUpdateIntervalMs = 15 * 60 * 1000; // 15 minutes

    @NonNull
    private final LiveUpdateConfig config;

    @NonNull
    private final Context context;

    private final String defaultWebAssetDir = Bridge.DEFAULT_WEB_ASSET_DIR;

    @NonNull
    private final LiveUpdatePlugin plugin;

    @NonNull
    private final LiveUpdatePreferences preferences;

    private final Handler rollbackHandler = new Handler(Looper.getMainLooper());

    private boolean activityStopped = false;
    private boolean initialPageLoaded = false;
    private long lastAutoUpdateCheckTimestamp = 0;

    /** Milliseconds left on the rollback timer while it is paused in the background. */
    @Nullable
    private Long remainingRollbackTimeout = null;

    /** Uptime at which the scheduled rollback fires, or {@code null} if none is scheduled. */
    @Nullable
    private Long rollbackDeadline = null;

    private boolean syncInProgress = false;

    public LiveUpdate(@NonNull LiveUpdateConfig config, @NonNull LiveUpdatePlugin plugin) throws PackageManager.NameNotFoundException {
        this.config = config;
        this.context = plugin.getContext();
        this.plugin = plugin;
        this.preferences = new LiveUpdatePreferences(context);

        // Check version and reset config if version changed
        checkAndResetConfigIfVersionChanged();

        // The app sets the device ID on the HTTP client, so it is created after any potential config reset
        this.app = new LiveUpdateApp(context, config, this);

        // Start the rollback timer to rollback to the default bundle
        // if the app is not ready after a certain time
        startRollbackTimer();
    }

    public void clearBlockedBundles() {
        app.clearBlockedBundleIds();
    }

    public void deleteBundle(@NonNull DeleteBundleOptions options, @NonNull EmptyCallback callback) {
        try {
            app.deleteBundle(options.getBundleId());
            callback.success();
        } catch (Exception exception) {
            callback.error(exception);
        }
    }

    public void downloadBundle(@NonNull DownloadBundleOptions options, @NonNull EmptyCallback callback) {
        app.downloadBundle(options, callback);
    }

    public void downloadLatestBundle(
        @NonNull DownloadLatestBundleOptions options,
        @NonNull NonEmptyCallback<DownloadLatestBundleResult> callback
    ) {
        if (syncInProgress) {
            callback.error(CustomExceptions.SYNC_IN_PROGRESS);
            return;
        }
        syncInProgress = true;

        app.downloadLatestBundle(options, finishSyncOnCompletion(callback));
    }

    public void fetchChannels(@NonNull FetchChannelsOptions options, @NonNull NonEmptyCallback<FetchChannelsResult> callback) {
        app.fetchChannels(options, callback);
    }

    public void fetchLatestBundle(@NonNull FetchLatestBundleOptions options, @NonNull NonEmptyCallback<FetchLatestBundleResult> callback) {
        app.fetchLatestBundle(options, callback);
    }

    @Override
    @Nullable
    public String getAppId() {
        String appId = preferences.getAppId();
        if (appId != null) {
            return appId;
        }
        return config.getAppId();
    }

    public void getBlockedBundles(@NonNull NonEmptyCallback<GetBlockedBundlesResult> callback) {
        String[] bundleIds = app.getBlockedBundleIds().toArray(new String[0]);
        GetBlockedBundlesResult result = new GetBlockedBundlesResult(bundleIds);
        callback.success(result);
    }

    public void getBundles(@NonNull NonEmptyCallback callback) {
        String[] bundleIds = app.getDownloadedBundleIds();
        GetBundlesResult result = new GetBundlesResult(bundleIds);
        callback.success(result);
    }

    public void getDownloadedBundles(@NonNull NonEmptyCallback<GetDownloadedBundlesResult> callback) {
        String[] bundleIds = app.getDownloadedBundleIds();
        GetDownloadedBundlesResult result = new GetDownloadedBundlesResult(bundleIds);
        callback.success(result);
    }

    public void getChannel(@NonNull NonEmptyCallback callback) {
        String channel = getChannel();
        GetChannelResult result = new GetChannelResult(channel);
        callback.success(result);
    }

    @Override
    @Nullable
    public String getChannel() {
        String channel = null;
        if (config.getDefaultChannel() != null) {
            channel = config.getDefaultChannel();
        }
        String nativeChannel = getNativeChannel(context);
        if (nativeChannel != null) {
            channel = nativeChannel;
        }
        if (preferences.getChannel() != null) {
            channel = preferences.getChannel();
        }
        return channel;
    }

    public void getConfig(@NonNull NonEmptyCallback<GetConfigResult> callback) {
        String appId = getAppId();
        String autoUpdateStrategy = config.getAutoUpdateStrategy();
        GetConfigResult result = new GetConfigResult(appId, autoUpdateStrategy);
        callback.success(result);
    }

    @NonNull
    public LiveUpdateConfig getConfig() {
        return config;
    }

    public void getCurrentBundle(@NonNull NonEmptyCallback<GetCurrentBundleResult> callback) {
        String bundleId = getCurrentBundleId();
        GetCurrentBundleResult result = new GetCurrentBundleResult(bundleId);
        callback.success(result);
    }

    /**
     * @return The current bundle ID or `null` if the default bundle is in use.
     */
    @Override
    @Nullable
    public String getCurrentBundleId() {
        String currentPath = getCurrentCapacitorServerPath();
        if (currentPath.equals(defaultWebAssetDir)) {
            return null;
        }
        return new File(currentPath).getName();
    }

    public void getCustomId(@NonNull NonEmptyCallback callback) {
        String customId = preferences.getCustomId();
        GetCustomIdResult result = new GetCustomIdResult(customId);
        callback.success(result);
    }

    public void getDeviceId(@NonNull NonEmptyCallback callback) {
        String deviceId = app.getDeviceId();
        GetDeviceIdResult result = new GetDeviceIdResult(deviceId);
        callback.success(result);
    }

    /**
     * @return The channel of the string resource `capawesome_live_update_default_channel`, or `null` if the host app has none.
     */
    @Nullable
    public static String getNativeChannel(@NonNull Context context) {
        int resId = context.getResources().getIdentifier("capawesome_live_update_default_channel", "string", context.getPackageName());
        if (resId == 0) {
            return null;
        }
        return context.getResources().getString(resId);
    }

    public void getNextBundle(@NonNull NonEmptyCallback<GetNextBundleResult> callback) {
        String bundleId = app.getBundleId();
        GetNextBundleResult result = new GetNextBundleResult(bundleId);
        callback.success(result);
    }

    public void getVersionCode(@NonNull NonEmptyCallback callback) throws PackageManager.NameNotFoundException {
        String versionCode = app.getVersionCode();
        GetVersionCodeResult result = new GetVersionCodeResult(versionCode);
        callback.success(result);
    }

    public void getVersionName(@NonNull NonEmptyCallback callback) throws PackageManager.NameNotFoundException {
        String versionName = app.getVersionName();
        GetVersionNameResult result = new GetVersionNameResult(versionName);
        callback.success(result);
    }

    public void isSyncing(@NonNull NonEmptyCallback<IsSyncingResult> callback) {
        IsSyncingResult result = new IsSyncingResult(syncInProgress);
        callback.success(result);
    }

    @Override
    public void handleDownloadBundleProgress(@NonNull DownloadBundleProgressEvent event) {
        // The progress cannot be computed without a positive total
        if (event.getTotalBytes() <= 0) {
            return;
        }
        plugin.notifyDownloadBundleProgressListeners(event);
    }

    @Override
    public void handleNextBundleSet(@Nullable String bundleId) {
        plugin.notifyNextBundleSetListeners(new NextBundleSetEvent(bundleId));
    }

    public void handleOnPageLoaded() {
        // Wait for initial page load to perform auto update to make sure the WebViewLocalServer is initialized.
        // Otherwise, a NullPointerException may occur for `com.getcapacitor.WebViewLocalServer.getBasePath()`.
        if ("background".equals(config.getAutoUpdateStrategy()) && !initialPageLoaded) {
            initialPageLoaded = true;
            performAutoUpdate();
        }
    }

    public void handleOnResume() {
        if ("background".equals(config.getAutoUpdateStrategy()) && initialPageLoaded) {
            performAutoUpdate();
        }
    }

    public synchronized void handleOnStart() {
        activityStopped = false;
        resumeRollbackTimer();
    }

    public synchronized void handleOnStop() {
        activityStopped = true;
        pauseRollbackTimer();
    }

    public void ready(@NonNull NonEmptyCallback callback) {
        Logger.debug(LiveUpdatePlugin.TAG, "App is ready.");
        if (config.getReadyTimeout() <= 0) {
            Logger.warn(LiveUpdatePlugin.TAG, "Ready timeout is set to 0. Automatic rollback is disabled.");
        }
        // Stop the rollback timer
        stopRollbackTimer();
        // Delete unused bundles
        if (config.getAutoDeleteBundles()) {
            app.deleteUnusedBundles();
        }
        callback.success(app.ready());
    }

    public void reload() {
        File bundleDirectory = app.getBundleDirectory();
        setCurrentCapacitorServerPath(bundleDirectory == null ? defaultWebAssetDir : bundleDirectory.getPath());
        startRollbackTimer();
    }

    public void reset() throws Exception {
        app.setBundleId(null);
    }

    public void resetConfig() {
        preferences.setAppId(null);
    }

    public void setChannel(@NonNull SetChannelOptions options, @NonNull EmptyCallback callback) {
        String channel = options.getChannel();

        preferences.setChannel(channel);
        callback.success();
    }

    public void setConfig(@NonNull SetConfigOptions options) {
        String appId = options.getAppId();
        preferences.setAppId(appId);
    }

    public void setCustomId(@NonNull SetCustomIdOptions options, @NonNull EmptyCallback callback) {
        String customId = options.getCustomId();

        preferences.setCustomId(customId);
        callback.success();
    }

    public void setNextBundle(@NonNull SetNextBundleOptions options, @NonNull EmptyCallback callback) {
        try {
            app.setBundleId(options.getBundleId());
            callback.success();
        } catch (Exception exception) {
            callback.error(exception);
        }
    }

    public void sync(@NonNull SyncOptions options, @NonNull NonEmptyCallback<Result> callback) {
        if (syncInProgress) {
            callback.error(CustomExceptions.SYNC_IN_PROGRESS);
            return;
        }
        syncInProgress = true;

        app.sync(options, finishSyncOnCompletion(callback));
    }

    /**
     * @return `true` if the bundle does not exist or was deleted, `false` if it is the current or next bundle.
     */
    public boolean tryDeleteUnusedBundle(@NonNull String bundleId) {
        return app.tryDeleteUnusedBundle(bundleId);
    }

    private void checkAndResetConfigIfVersionChanged() throws PackageManager.NameNotFoundException {
        int currentVersionCode = LiveUpdateApp.getVersionCodeAsInt(context);
        int lastVersionCode = preferences.getLastVersionCode();

        if (lastVersionCode == -1 || lastVersionCode != currentVersionCode) {
            Logger.debug(
                LiveUpdatePlugin.TAG,
                "App version changed (last: " + lastVersionCode + ", current: " + currentVersionCode + "), resetting config."
            );
            resetConfig();
            preferences.setLastVersionCode(currentVersionCode);
        }
    }

    @NonNull
    private <T> NonEmptyCallback<T> finishSyncOnCompletion(@NonNull NonEmptyCallback<? super T> callback) {
        return new NonEmptyCallback<T>() {
            @Override
            public void success(@NonNull T result) {
                syncInProgress = false;
                callback.success(result);
            }

            @Override
            public void error(@NonNull Exception exception) {
                syncInProgress = false;
                callback.error(exception);
            }
        };
    }

    /**
     * @return The absolute path to the current bundle directory (`public` for the built-in bundle).
     */
    private String getCurrentCapacitorServerPath() {
        return plugin.getBridge().getServerBasePath();
    }

    private void pauseRollbackTimer() {
        if (rollbackDeadline == null) {
            return;
        }
        rollbackHandler.removeCallbacksAndMessages(null);
        remainingRollbackTimeout = Math.max(0, rollbackDeadline - SystemClock.uptimeMillis());
        rollbackDeadline = null;
    }

    private void performAutoUpdate() {
        // Check if enough time has passed since the last check
        long now = System.currentTimeMillis();
        if (lastAutoUpdateCheckTimestamp > 0 && (now - lastAutoUpdateCheckTimestamp) < autoUpdateIntervalMs) {
            Logger.debug(LiveUpdatePlugin.TAG, "Auto-update skipped. Last check was less than 15 minutes ago.");
            return;
        }

        // Update the timestamp
        lastAutoUpdateCheckTimestamp = now;

        // Run sync
        Logger.debug(LiveUpdatePlugin.TAG, "Auto-update started.");
        SyncOptions options = new SyncOptions((String) null);
        NonEmptyCallback<Result> callback = new NonEmptyCallback<>() {
            @Override
            public void success(@NonNull Result result) {
                Logger.debug(LiveUpdatePlugin.TAG, "Auto-update completed successfully.");
            }

            @Override
            public void error(@NonNull Exception exception) {
                Logger.error(LiveUpdatePlugin.TAG, "Auto-update failed: " + exception.getMessage(), exception);
            }
        };
        sync(options, callback);
    }

    private void resumeRollbackTimer() {
        if (remainingRollbackTimeout == null) {
            return;
        }
        scheduleRollback(remainingRollbackTimeout);
        remainingRollbackTimeout = null;
    }

    private void rollback() {
        if (getCurrentBundleId() == null) {
            Logger.debug(LiveUpdatePlugin.TAG, "App is not ready. Default bundle is already in use.");
            return;
        }
        Logger.debug(LiveUpdatePlugin.TAG, "App is not ready. Rolling back to default bundle.");
        app.rollback();
        setCurrentCapacitorServerPath(defaultWebAssetDir);
    }

    private void scheduleRollback(long delayMillis) {
        rollbackDeadline = SystemClock.uptimeMillis() + delayMillis;
        rollbackHandler.postDelayed(() -> {
            synchronized (this) {
                rollbackDeadline = null;
            }
            rollback();
        }, delayMillis);
    }

    private void setCurrentCapacitorServerPath(@NonNull String path) {
        if (path.equals(defaultWebAssetDir)) {
            this.plugin.getBridge().setServerAssetPath(path);
        } else {
            this.plugin.getBridge().setServerBasePath(path);
        }
        this.plugin.getBridge().reload();
        // Notify listeners
        plugin.notifyReloadedListeners();
    }

    /** The timer only counts time in the foreground, because a stopped activity may not run JS. */
    private synchronized void startRollbackTimer() {
        if (config.getReadyTimeout() <= 0) {
            return;
        }
        stopRollbackTimer();
        if (activityStopped) {
            remainingRollbackTimeout = (long) config.getReadyTimeout();
        } else {
            scheduleRollback(config.getReadyTimeout());
        }
    }

    private synchronized void stopRollbackTimer() {
        rollbackHandler.removeCallbacksAndMessages(null);
        rollbackDeadline = null;
        remainingRollbackTimeout = null;
    }
}
