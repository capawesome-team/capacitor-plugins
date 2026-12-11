package io.capawesome.capacitorjs.plugins.liveupdate.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;

public class DownloadLatestBundleOptions {

    @Nullable
    private final String channel;

    public DownloadLatestBundleOptions(@NonNull PluginCall call) {
        this.channel = call.getString("channel", null);
    }

    @Nullable
    public String getChannel() {
        return channel;
    }
}
