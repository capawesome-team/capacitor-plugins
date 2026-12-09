package io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.Result;

public class CreateRestoreCredentialResult implements Result {

    @NonNull
    private final String responseJson;

    public CreateRestoreCredentialResult(@NonNull String responseJson) {
        this.responseJson = responseJson;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("responseJson", responseJson);
        return result;
    }
}
