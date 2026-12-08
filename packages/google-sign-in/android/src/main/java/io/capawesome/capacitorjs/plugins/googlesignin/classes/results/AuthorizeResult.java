package io.capawesome.capacitorjs.plugins.googlesignin.classes.results;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.googlesignin.interfaces.Result;

public class AuthorizeResult implements Result {

    @NonNull
    private final String accessToken;

    public AuthorizeResult(@NonNull String accessToken) {
        this.accessToken = accessToken;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("accessToken", accessToken);
        return result;
    }
}
