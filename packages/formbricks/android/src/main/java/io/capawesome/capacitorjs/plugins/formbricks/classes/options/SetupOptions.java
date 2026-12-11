package io.capawesome.capacitorjs.plugins.formbricks.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.formbricks.FormbricksPlugin;

public class SetupOptions {

    @NonNull
    private final String appUrl;

    @NonNull
    private final String workspaceId;

    public SetupOptions(@NonNull PluginCall call) throws Exception {
        String appUrl = call.getString("appUrl");
        if (appUrl == null) {
            throw new Exception(FormbricksPlugin.ERROR_APP_URL_MISSING);
        }
        String workspaceId = call.getString("workspaceId");
        if (workspaceId == null) {
            throw new Exception(FormbricksPlugin.ERROR_WORKSPACE_ID_MISSING);
        }
        this.appUrl = appUrl;
        this.workspaceId = workspaceId;
    }

    @NonNull
    public String getAppUrl() {
        return appUrl;
    }

    @NonNull
    public String getWorkspaceId() {
        return workspaceId;
    }
}
