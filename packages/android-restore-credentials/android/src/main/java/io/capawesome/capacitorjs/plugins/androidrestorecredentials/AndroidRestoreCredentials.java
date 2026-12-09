package io.capawesome.capacitorjs.plugins.androidrestorecredentials;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.CreateCredentialResponse;
import androidx.credentials.CreateRestoreCredentialRequest;
import androidx.credentials.CreateRestoreCredentialResponse;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.GetRestoreCredentialOption;
import androidx.credentials.RestoreCredential;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.CreateCredentialProviderConfigurationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException;
import androidx.credentials.exceptions.NoCredentialException;
import androidx.credentials.exceptions.restorecredential.E2eeUnavailableException;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options.CreateRestoreCredentialOptions;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.options.GetRestoreCredentialOptions;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results.CreateRestoreCredentialResult;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes.results.GetRestoreCredentialResult;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.androidrestorecredentials.interfaces.NonEmptyResultCallback;

public class AndroidRestoreCredentials {

    @NonNull
    private final AndroidRestoreCredentialsPlugin plugin;

    public AndroidRestoreCredentials(@NonNull AndroidRestoreCredentialsPlugin plugin) {
        this.plugin = plugin;
    }

    public void clearRestoreCredential(@NonNull EmptyCallback callback) {
        ClearCredentialStateRequest request = new ClearCredentialStateRequest(ClearCredentialStateRequest.TYPE_CLEAR_RESTORE_CREDENTIAL);
        CredentialManager credentialManager = CredentialManager.create(plugin.getContext());
        credentialManager.clearCredentialStateAsync(
            request,
            null,
            Runnable::run,
            new CredentialManagerCallback<Void, ClearCredentialException>() {
                @Override
                public void onResult(Void result) {
                    callback.success();
                }

                @Override
                public void onError(@NonNull ClearCredentialException exception) {
                    callback.error(mapClearCredentialException(exception));
                }
            }
        );
    }

    public void createRestoreCredential(
        @NonNull CreateRestoreCredentialOptions options,
        @NonNull NonEmptyResultCallback<CreateRestoreCredentialResult> callback
    ) {
        boolean isCloudBackupEnabled = !options.getSkipCloudBackup();
        CreateRestoreCredentialRequest request = new CreateRestoreCredentialRequest(options.getRequestJson(), isCloudBackupEnabled);
        createCredential(request, callback);
    }

    public void getRestoreCredential(
        @NonNull GetRestoreCredentialOptions options,
        @NonNull NonEmptyResultCallback<GetRestoreCredentialResult> callback
    ) {
        GetRestoreCredentialOption option = new GetRestoreCredentialOption(options.getRequestJson());
        GetCredentialRequest request = new GetCredentialRequest.Builder().addCredentialOption(option).build();
        CredentialManager credentialManager = CredentialManager.create(plugin.getContext());
        credentialManager.getCredentialAsync(
            plugin.getContext(),
            request,
            null,
            Runnable::run,
            new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                @Override
                public void onResult(@NonNull GetCredentialResponse response) {
                    handleGetCredentialResponse(response, callback);
                }

                @Override
                public void onError(@NonNull GetCredentialException exception) {
                    callback.error(mapGetCredentialException(exception));
                }
            }
        );
    }

    public boolean isAvailable() {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.P;
    }

    private void createCredential(
        @NonNull CreateRestoreCredentialRequest request,
        @NonNull NonEmptyResultCallback<CreateRestoreCredentialResult> callback
    ) {
        CredentialManager credentialManager = CredentialManager.create(plugin.getContext());
        credentialManager.createCredentialAsync(
            plugin.getContext(),
            request,
            null,
            Runnable::run,
            new CredentialManagerCallback<CreateCredentialResponse, CreateCredentialException>() {
                @Override
                public void onResult(@NonNull CreateCredentialResponse response) {
                    handleCreateCredentialResponse(response, callback);
                }

                @Override
                public void onError(@NonNull CreateCredentialException exception) {
                    if (exception instanceof E2eeUnavailableException && request.isCloudBackupEnabled()) {
                        // Without a backup account or a screen lock, the restore credential can only be kept on the device.
                        createCredential(new CreateRestoreCredentialRequest(request.getRequestJson(), false), callback);
                        return;
                    }
                    callback.error(mapCreateCredentialException(exception));
                }
            }
        );
    }

    private void handleCreateCredentialResponse(
        @NonNull CreateCredentialResponse response,
        @NonNull NonEmptyResultCallback<CreateRestoreCredentialResult> callback
    ) {
        if (!(response instanceof CreateRestoreCredentialResponse)) {
            callback.error(CustomExceptions.CREATE_FAILED);
            return;
        }
        String responseJson = ((CreateRestoreCredentialResponse) response).getResponseJson();
        callback.success(new CreateRestoreCredentialResult(responseJson));
    }

    private void handleGetCredentialResponse(
        @NonNull GetCredentialResponse response,
        @NonNull NonEmptyResultCallback<GetRestoreCredentialResult> callback
    ) {
        if (!(response.getCredential() instanceof RestoreCredential)) {
            callback.error(CustomExceptions.GET_FAILED);
            return;
        }
        String responseJson = ((RestoreCredential) response.getCredential()).getAuthenticationResponseJson();
        callback.success(new GetRestoreCredentialResult(responseJson));
    }

    @NonNull
    private static Exception mapClearCredentialException(@NonNull ClearCredentialException exception) {
        if (exception instanceof ClearCredentialProviderConfigurationException) {
            return CustomExceptions.GOOGLE_PLAY_SERVICES_UNAVAILABLE;
        }
        return exception;
    }

    @NonNull
    private static Exception mapCreateCredentialException(@NonNull CreateCredentialException exception) {
        if (exception instanceof CreateCredentialProviderConfigurationException) {
            return CustomExceptions.GOOGLE_PLAY_SERVICES_UNAVAILABLE;
        }
        return exception;
    }

    @NonNull
    private static Exception mapGetCredentialException(@NonNull GetCredentialException exception) {
        if (exception instanceof NoCredentialException) {
            return CustomExceptions.RESTORE_CREDENTIAL_NOT_FOUND;
        }
        if (exception instanceof GetCredentialProviderConfigurationException) {
            return CustomExceptions.GOOGLE_PLAY_SERVICES_UNAVAILABLE;
        }
        return exception;
    }
}
