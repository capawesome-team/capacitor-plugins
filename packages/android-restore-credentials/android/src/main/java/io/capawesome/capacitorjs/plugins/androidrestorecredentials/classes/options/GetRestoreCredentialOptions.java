package io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options;

import androidx.annotation.NonNull;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.CustomExceptions;

public class GetRestoreCredentialOptions {

    @NonNull
    private final String requestJson;

    public GetRestoreCredentialOptions(@NonNull PluginCall call) throws Exception {
        this.requestJson = GetRestoreCredentialOptions.getRequestJsonFromCall(call);
    }

    @NonNull
    public String getRequestJson() {
        return requestJson;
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
