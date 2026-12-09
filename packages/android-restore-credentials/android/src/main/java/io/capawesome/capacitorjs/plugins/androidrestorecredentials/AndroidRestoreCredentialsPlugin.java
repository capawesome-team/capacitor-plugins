package io.capawesome.capacitorjs.plugins.androidrestorecredentials;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.CustomException;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options.CreateRestoreCredentialOptions;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options.GetRestoreCredentialOptions;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results.CreateRestoreCredentialResult;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results.GetRestoreCredentialResult;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results.IsAvailableResult;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.NonEmptyResultCallback;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.Result;

@CapacitorPlugin(name = "AndroidRestoreCredentials")
public class AndroidRestoreCredentialsPlugin extends Plugin {

    public static final String ERROR_UNKNOWN_ERROR = "An unknown error has occurred.";
    public static final String TAG = "AndroidRestoreCredentialsPlugin";

    private final AndroidRestoreCredentials implementation = new AndroidRestoreCredentials(this);

    @PluginMethod
    public void clearRestoreCredential(PluginCall call) {
        try {
            if (!implementation.isAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }

            EmptyCallback callback = new EmptyCallback() {
                @Override
                public void success() {
                    resolveCall(call);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.clearRestoreCredential(callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void createRestoreCredential(PluginCall call) {
        try {
            if (!implementation.isAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }

            CreateRestoreCredentialOptions options = new CreateRestoreCredentialOptions(call);
            NonEmptyResultCallback<CreateRestoreCredentialResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull CreateRestoreCredentialResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.createRestoreCredential(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void getRestoreCredential(PluginCall call) {
        try {
            if (!implementation.isAvailable()) {
                rejectCallAsUnavailable(call);
                return;
            }

            GetRestoreCredentialOptions options = new GetRestoreCredentialOptions(call);
            NonEmptyResultCallback<GetRestoreCredentialResult> callback = new NonEmptyResultCallback<>() {
                @Override
                public void success(@NonNull GetRestoreCredentialResult result) {
                    resolveCall(call, result);
                }

                @Override
                public void error(Exception exception) {
                    rejectCall(call, exception);
                }
            };

            implementation.getRestoreCredential(options, callback);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    @PluginMethod
    public void isAvailable(PluginCall call) {
        try {
            IsAvailableResult result = new IsAvailableResult(implementation.isAvailable());
            resolveCall(call, result);
        } catch (Exception exception) {
            rejectCall(call, exception);
        }
    }

    private void rejectCall(@NonNull PluginCall call, @NonNull Exception exception) {
        String message = exception.getMessage();
        if (message == null) {
            message = ERROR_UNKNOWN_ERROR;
        }
        Logger.error(TAG, message, exception);
        String code = exception instanceof CustomException ? ((CustomException) exception).getCode() : null;
        if (code == null) {
            call.reject(message);
        } else {
            call.reject(message, code);
        }
    }

    private void rejectCallAsUnavailable(@NonNull PluginCall call) {
        call.unavailable("This method is not available on this device.");
    }

    private void resolveCall(@NonNull PluginCall call) {
        call.resolve();
    }

    private void resolveCall(@NonNull PluginCall call, @Nullable Result result) {
        if (result == null) {
            call.resolve();
        } else {
            call.resolve(result.toJSObject());
        }
    }
}
