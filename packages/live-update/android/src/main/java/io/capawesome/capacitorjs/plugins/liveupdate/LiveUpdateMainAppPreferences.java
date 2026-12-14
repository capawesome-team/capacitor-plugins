package io.capawesome.capacitorjs.plugins.liveupdate;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Bridge;
import com.getcapacitor.plugin.WebView;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The state of the main web app. Its bundle is the server path that Capacitor loads at the next start.
 * Its signature failure is in the record of the base class, because older versions did not store one.
 * The other values stay in the keys and formats of {@link LiveUpdatePreferences}.
 */
class LiveUpdateMainAppPreferences extends LiveUpdateAppPreferences {

    @NonNull
    private final File bundlesDirectory;

    @NonNull
    private final Context context;

    @NonNull
    private final LiveUpdatePreferences pluginPreferences;

    LiveUpdateMainAppPreferences(@NonNull Context context, @NonNull File bundlesDirectory) {
        // The record of the base class holds only the signature failure, because every other function that uses it is overridden or never called.
        super(context.getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE), "main");
        this.bundlesDirectory = bundlesDirectory;
        this.context = context;
        this.pluginPreferences = new LiveUpdatePreferences(context);
    }

    @Override
    @NonNull
    List<String> getBlockedBundleIds() {
        String blockedIds = pluginPreferences.getBlockedBundleIds();
        if (blockedIds == null || blockedIds.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(blockedIds.split(",")));
    }

    @Override
    @Nullable
    String getBundleId() {
        String path = context
            .getSharedPreferences(WebView.WEBVIEW_PREFS_NAME, Context.MODE_PRIVATE)
            .getString(WebView.CAP_SERVER_PATH, Bridge.DEFAULT_WEB_ASSET_DIR);
        if (path.isEmpty() || path.equals(Bridge.DEFAULT_WEB_ASSET_DIR)) {
            return null;
        }
        return new File(path).getName();
    }

    @Override
    @Nullable
    UpdateFailure getPendingFailure() {
        return pluginPreferences.getPendingFailure();
    }

    @Override
    @Nullable
    String getPreviousBundleId() {
        return pluginPreferences.getPreviousBundleId();
    }

    @Override
    void removeReportedFailure(@NonNull UpdateFailure failure) {
        pluginPreferences.removeReportedFailure(failure);
    }

    @Override
    void setBlockedBundleIds(@NonNull List<String> bundleIds) {
        pluginPreferences.setBlockedBundleIds(bundleIds.isEmpty() ? null : String.join(",", bundleIds));
    }

    @Override
    void setBundleId(@Nullable String bundleId) {
        String path = bundleId == null ? Bridge.DEFAULT_WEB_ASSET_DIR : new File(bundlesDirectory, bundleId).getPath();
        context
            .getSharedPreferences(WebView.WEBVIEW_PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(WebView.CAP_SERVER_PATH, path)
            .commit();
    }

    @Override
    void setPreviousBundleId(@Nullable String bundleId) {
        pluginPreferences.setPreviousBundleId(bundleId);
    }

    @Override
    void trySetPendingFailure(@NonNull UpdateFailure failure) {
        pluginPreferences.trySetPendingFailure(failure);
    }
}
