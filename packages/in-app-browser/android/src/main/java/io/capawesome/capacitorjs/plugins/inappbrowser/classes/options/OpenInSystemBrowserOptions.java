package io.capawesome.capacitorjs.plugins.inappbrowser.classes.options;

import android.graphics.Color;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.inappbrowser.classes.CustomExceptions;

public class OpenInSystemBrowserOptions {

    private final boolean hideToolbarOnScroll;
    private final boolean showTitle;

    @Nullable
    private final Integer toolbarBackgroundColor;

    @NonNull
    private final Uri uri;

    public OpenInSystemBrowserOptions(@NonNull PluginCall call) throws Exception {
        this.hideToolbarOnScroll = call.getBoolean("hideToolbarOnScroll", false);
        this.showTitle = call.getBoolean("showTitle", false);
        this.toolbarBackgroundColor = OpenInSystemBrowserOptions.getToolbarBackgroundColorFromCall(call);
        this.uri = OpenInSystemBrowserOptions.getUriFromCall(call);
    }

    public boolean getHideToolbarOnScroll() {
        return hideToolbarOnScroll;
    }

    public boolean getShowTitle() {
        return showTitle;
    }

    @Nullable
    public Integer getToolbarBackgroundColor() {
        return toolbarBackgroundColor;
    }

    @NonNull
    public Uri getUri() {
        return uri;
    }

    @Nullable
    private static Integer getToolbarBackgroundColorFromCall(@NonNull PluginCall call) throws Exception {
        String toolbarBackgroundColor = call.getString("toolbarBackgroundColor");
        if (toolbarBackgroundColor == null) {
            return null;
        }
        try {
            return Color.parseColor(toolbarBackgroundColor);
        } catch (IllegalArgumentException exception) {
            throw CustomExceptions.TOOLBAR_BACKGROUND_COLOR_INVALID;
        }
    }

    @NonNull
    private static Uri getUriFromCall(@NonNull PluginCall call) throws Exception {
        String url = call.getString("url");
        if (url == null || url.isEmpty()) {
            throw CustomExceptions.URL_MISSING;
        }
        Uri uri = Uri.parse(url);
        String scheme = uri.getScheme();
        if (scheme == null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
            throw CustomExceptions.URL_INVALID;
        }
        return uri;
    }
}
