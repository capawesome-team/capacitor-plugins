package io.capawesome.capacitorjs.plugins.liveupdate.classes.results;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.api.CreateCheckResponseBundle;
import io.capawesome.capacitorjs.plugins.liveupdate.interfaces.Result;
import org.json.JSONObject;

public class DownloadLatestBundleResult implements Result {

    @Nullable
    private final String bundleId;

    @Nullable
    private final JSONObject customProperties;

    /**
     * A result without a bundle.
     */
    public DownloadLatestBundleResult() {
        this.bundleId = null;
        this.customProperties = null;
    }

    public DownloadLatestBundleResult(@NonNull CreateCheckResponseBundle bundle) {
        this.bundleId = bundle.getId();
        this.customProperties = bundle.getCustomProperties();
    }

    @Nullable
    public String getBundleId() {
        return bundleId;
    }

    @Nullable
    public JSONObject getCustomProperties() {
        return customProperties;
    }

    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("bundleId", bundleId == null ? JSONObject.NULL : bundleId);
        if (customProperties != null) {
            result.put("customProperties", customProperties);
        }
        return result;
    }
}
