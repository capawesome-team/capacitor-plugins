package io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results;

import androidx.annotation.NonNull;
import com.getcapacitor.JSObject;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.Result;

public class IsAvailableResult implements Result {

    private final boolean isAvailable;

    public IsAvailableResult(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    @NonNull
    public JSObject toJSObject() {
        JSObject result = new JSObject();
        result.put("isAvailable", isAvailable);
        return result;
    }
}
