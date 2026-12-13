package io.capawesome.capacitorjs.plugins.liveupdate.interfaces;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.events.DownloadBundleProgressEvent;

/**
 * The web view of an app. It provides the settings and the current bundle of the app and gets its events.
 */
public interface LiveUpdateAppDelegate {
    @Nullable
    String getAppId();

    @Nullable
    String getChannel();

    /**
     * @return The bundle that the web view shows, or `null` for the built-in bundle.
     */
    @Nullable
    String getCurrentBundleId();

    void handleDownloadBundleProgress(@NonNull DownloadBundleProgressEvent event);

    void handleNextBundleSet(@Nullable String bundleId);
}
