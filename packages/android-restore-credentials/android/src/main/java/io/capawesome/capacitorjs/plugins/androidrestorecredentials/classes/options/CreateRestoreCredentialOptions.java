package io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.CustomExceptions;

public class CreateRestoreCredentialOptions {

    @NonNull
    private final String requestJson;

    private final boolean skipCloudBackup;

    public CreateRestoreCredentialOptions(@NonNull PluginCall call) throws Exception {
        this.requestJson = CreateRestoreCredentialOptions.getRequestJsonFromCall(call);
        this.skipCloudBackup = call.getBoolean("skipCloudBackup", false);
    }

    @NonNull
    public String getRequestJson() {
        return requestJson;
    }

    public boolean getSkipCloudBackup() {
        return skipCloudBackup;
    }

    @NonNull
    private static String getRequestJsonFromCall(@NonNull PluginCall call) throws Exception {
        String requestJson = call.getString("requestJson");
        if (requestJson == null) {
            throw CustomExceptions.REQUEST_JSON_MISSING;
        }
        return requestJson;
    }
}
