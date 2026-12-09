package io.capawesome.capacitorjs.plugins.googlesignin;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.ClearCredentialProviderConfigurationException;
import androidx.credentials.exceptions.ClearCredentialUnsupportedException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialProviderConfigurationException;
import androidx.credentials.exceptions.GetCredentialUnsupportedException;
import androidx.credentials.exceptions.NoCredentialException;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.api.Scope;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.CustomExceptions;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.options.AuthorizeOptions;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.options.InitializeOptions;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.options.SignInOptions;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.results.AuthorizeResult;
import io.capawesome.capacitorjs.plugins.googlesignin.classes.results.SignInResult;
import io.capawesome.capacitorjs.plugins.googlesignin.interfaces.EmptyCallback;
import io.capawesome.capacitorjs.plugins.googlesignin.interfaces.NonEmptyCallback;
import io.capawesome.capacitorjs.plugins.googlesignin.interfaces.NonEmptyResultCallback;
import io.capawesome.capacitorjs.plugins.googlesignin.interfaces.Result;
import java.util.ArrayList;
import java.util.List;

public class GoogleSignIn {

    private static final String[] CANCELLATION_MESSAGES = { "Cancelled by user", "activity is cancelled by the user" };

    @Nullable
    private String clientId;

    private boolean isAuthorizationInProgress = false;

    @Nullable
    private NonEmptyCallback<AuthorizationResult> pendingAuthorizationCallback;

    private final GoogleSignInPlugin plugin;

    @Nullable
    private String[] scopes;

    public GoogleSignIn(@NonNull GoogleSignInPlugin plugin) {
        this.plugin = plugin;
    }

    public void authorize(@NonNull AuthorizeOptions options, @NonNull NonEmptyResultCallback<AuthorizeResult> callback) {
        if (clientId == null) {
            callback.error(CustomExceptions.NOT_INITIALIZED);
            return;
        }
        AuthorizationRequest request = AuthorizationRequest.builder().setRequestedScopes(createScopes(options.getScopes())).build();
        NonEmptyResultCallback<AuthorizeResult> reservedCallback = reserveAuthorization(callback);
        if (reservedCallback == null) {
            return;
        }
        authorize(
            request,
            new NonEmptyCallback<>() {
                @Override
                public void success(@NonNull AuthorizationResult authorizationResult) {
                    resolveAuthorization(authorizationResult, reservedCallback);
                }

                @Override
                public void error(Exception exception) {
                    reservedCallback.error(exception);
                }
            }
        );
    }

    public void handleAuthorizationCanceled() {
        NonEmptyCallback<AuthorizationResult> callback = takePendingAuthorizationCallback();
        if (callback == null) {
            return;
        }
        callback.error(CustomExceptions.AUTHORIZATION_CANCELED);
    }

    public void handleAuthorizationFailed(@NonNull Exception exception) {
        NonEmptyCallback<AuthorizationResult> callback = takePendingAuthorizationCallback();
        if (callback == null) {
            return;
        }
        callback.error(exception);
    }

    public void handleAuthorizationResult(@NonNull AuthorizationResult authorizationResult) {
        NonEmptyCallback<AuthorizationResult> callback = takePendingAuthorizationCallback();
        if (callback == null) {
            return;
        }
        callback.success(authorizationResult);
    }

    public void initialize(@NonNull InitializeOptions options, @NonNull EmptyCallback callback) {
        this.clientId = options.getClientId();
        this.scopes = options.getScopes();
        callback.success();
    }

    public void signIn(@NonNull SignInOptions options, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        if (clientId == null) {
            callback.error(CustomExceptions.NOT_INITIALIZED);
            return;
        }
        NonEmptyResultCallback<SignInResult> reservedCallback = reserveAuthorization(callback);
        if (reservedCallback == null) {
            return;
        }
        try {
            GetSignInWithGoogleOption.Builder optionBuilder = new GetSignInWithGoogleOption.Builder(clientId);
            String nonce = options.getNonce();
            if (nonce != null) {
                optionBuilder.setNonce(nonce);
            }
            GetSignInWithGoogleOption signInOption = optionBuilder.build();

            GetCredentialRequest request = new GetCredentialRequest.Builder().addCredentialOption(signInOption).build();

            CredentialManager credentialManager = CredentialManager.create(plugin.getContext());
            credentialManager.getCredentialAsync(
                plugin.getActivity(),
                request,
                null,
                Runnable::run,
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(@NonNull GetCredentialResponse response) {
                        handleCredentialResponse(response, reservedCallback);
                    }

                    @Override
                    public void onError(@NonNull GetCredentialException exception) {
                        if (isCanceledByUser(exception)) {
                            reservedCallback.error(CustomExceptions.SIGN_IN_CANCELED);
                        } else if (exception instanceof NoCredentialException) {
                            reservedCallback.error(CustomExceptions.NO_CREDENTIAL_AVAILABLE);
                        } else if (
                            exception instanceof GetCredentialProviderConfigurationException ||
                            exception instanceof GetCredentialUnsupportedException
                        ) {
                            reservedCallback.error(CustomExceptions.UNAVAILABLE);
                        } else {
                            reservedCallback.error(createCredentialException(exception.getType(), exception.getErrorMessage(), exception));
                        }
                    }
                }
            );
        } catch (Exception exception) {
            reservedCallback.error(exception);
        }
    }

    public void signOut(@NonNull EmptyCallback callback) {
        CredentialManager credentialManager = CredentialManager.create(plugin.getContext());
        ClearCredentialStateRequest request = new ClearCredentialStateRequest();
        credentialManager.clearCredentialStateAsync(
            request,
            null,
            Runnable::run,
            new CredentialManagerCallback<Void, ClearCredentialException>() {
                @Override
                public void onResult(@NonNull Void result) {
                    callback.success();
                }

                @Override
                public void onError(@NonNull ClearCredentialException exception) {
                    if (
                        exception instanceof ClearCredentialProviderConfigurationException ||
                        exception instanceof ClearCredentialUnsupportedException
                    ) {
                        callback.error(CustomExceptions.UNAVAILABLE);
                    } else {
                        callback.error(createCredentialException(exception.getType(), exception.getErrorMessage(), exception));
                    }
                }
            }
        );
    }

    private void authorize(@NonNull AuthorizationRequest request, @NonNull NonEmptyCallback<AuthorizationResult> callback) {
        try {
            Identity.getAuthorizationClient(plugin.getActivity())
                .authorize(request)
                .addOnSuccessListener(authorizationResult -> {
                    if (!authorizationResult.hasResolution()) {
                        callback.success(authorizationResult);
                        return;
                    }
                    PendingIntent pendingIntent = authorizationResult.getPendingIntent();
                    if (pendingIntent == null) {
                        callback.error(new Exception("Authorization resolution has no pending intent."));
                        return;
                    }
                    pendingAuthorizationCallback = callback;
                    try {
                        plugin.launchAuthorizationIntent(pendingIntent);
                    } catch (Exception exception) {
                        handleAuthorizationFailed(exception);
                    }
                })
                .addOnFailureListener(exception -> callback.error(new Exception(exception.getMessage(), exception)));
        } catch (Exception exception) {
            callback.error(exception);
        }
    }

    /**
     * Creates an exception that always exposes the Credential Manager error type,
     * because the error message alone may be absent or too generic to act on.
     */
    @NonNull
    private Exception createCredentialException(@NonNull String type, @Nullable CharSequence errorMessage, @NonNull Exception cause) {
        if (errorMessage == null || errorMessage.length() == 0) {
            return new Exception(type, cause);
        }
        return new Exception(type + ": " + errorMessage, cause);
    }

    @NonNull
    private List<Scope> createScopes(@NonNull String[] scopeUris) {
        List<Scope> scopes = new ArrayList<>();
        for (String scopeUri : scopeUris) {
            scopes.add(new Scope(scopeUri));
        }
        return scopes;
    }

    private void handleCredentialResponse(@NonNull GetCredentialResponse response, @NonNull NonEmptyResultCallback<SignInResult> callback) {
        Credential credential = response.getCredential();
        if (!(credential instanceof CustomCredential)) {
            callback.error(new Exception("Unexpected credential type."));
            return;
        }
        CustomCredential customCredential = (CustomCredential) credential;
        if (!GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(customCredential.getType())) {
            callback.error(new Exception("Unexpected credential type."));
            return;
        }

        GoogleIdTokenCredential googleCredential;
        try {
            googleCredential = GoogleIdTokenCredential.createFrom(customCredential.getData());
        } catch (Exception exception) {
            callback.error(exception);
            return;
        }

        String idToken = googleCredential.getIdToken();
        String userId = googleCredential.getUniqueId();
        String email = googleCredential.getEmail();
        String displayName = googleCredential.getDisplayName();
        String givenName = googleCredential.getGivenName();
        String familyName = googleCredential.getFamilyName();
        android.net.Uri profilePictureUri = googleCredential.getProfilePictureUri();
        String imageUrl = profilePictureUri != null ? profilePictureUri.toString() : null;

        if (scopes == null || scopes.length == 0) {
            callback.success(new SignInResult(idToken, userId, email, displayName, givenName, familyName, imageUrl, null, null));
            return;
        }
        AuthorizationRequest request;
        try {
            request = AuthorizationRequest.builder().setRequestedScopes(createScopes(scopes)).requestOfflineAccess(clientId).build();
        } catch (Exception exception) {
            callback.error(exception);
            return;
        }
        authorize(
            request,
            new NonEmptyCallback<>() {
                @Override
                public void success(@NonNull AuthorizationResult authorizationResult) {
                    callback.success(
                        new SignInResult(
                            idToken,
                            userId,
                            email,
                            displayName,
                            givenName,
                            familyName,
                            imageUrl,
                            authorizationResult.getAccessToken(),
                            authorizationResult.getServerAuthCode()
                        )
                    );
                }

                @Override
                public void error(Exception exception) {
                    callback.error(exception == CustomExceptions.AUTHORIZATION_CANCELED ? CustomExceptions.SIGN_IN_CANCELED : exception);
                }
            }
        );
    }

    /**
     * Returns whether the user canceled the sign-in flow.
     *
     * Google Play services also reports configuration errors (e.g. `[16] Account reauth failed.` for a wrong SHA-1)
     * as a cancellation, so only known cancellation messages count.
     */
    private boolean isCanceledByUser(@NonNull GetCredentialException exception) {
        CharSequence errorMessage = exception.getErrorMessage();
        if (!(exception instanceof GetCredentialCancellationException) || errorMessage == null) {
            return false;
        }
        for (String cancellationMessage : CANCELLATION_MESSAGES) {
            if (errorMessage.toString().contains(cancellationMessage)) {
                return true;
            }
        }
        return false;
    }

    private synchronized void releaseAuthorization() {
        isAuthorizationInProgress = false;
    }

    /**
     * Reserves the single interactive Google Sign-In flow, because a second flow would overwrite
     * the pending authorization callback of the first one.
     * Returns a callback that releases the reservation, or `null` if another flow is in progress.
     */
    @Nullable
    private <T extends Result> NonEmptyResultCallback<T> reserveAuthorization(@NonNull NonEmptyResultCallback<T> callback) {
        synchronized (this) {
            if (!isAuthorizationInProgress) {
                isAuthorizationInProgress = true;
                return new NonEmptyResultCallback<>() {
                    @Override
                    public void success(@NonNull T result) {
                        releaseAuthorization();
                        callback.success(result);
                    }

                    @Override
                    public void error(Exception exception) {
                        releaseAuthorization();
                        callback.error(exception);
                    }
                };
            }
        }
        callback.error(CustomExceptions.AUTHORIZATION_IN_PROGRESS);
        return null;
    }

    private void resolveAuthorization(
        @NonNull AuthorizationResult authorizationResult,
        @NonNull NonEmptyResultCallback<AuthorizeResult> callback
    ) {
        String accessToken = authorizationResult.getAccessToken();
        if (accessToken == null) {
            callback.error(CustomExceptions.ACCESS_TOKEN_MISSING);
            return;
        }
        callback.success(new AuthorizeResult(accessToken));
    }

    @Nullable
    private NonEmptyCallback<AuthorizationResult> takePendingAuthorizationCallback() {
        NonEmptyCallback<AuthorizationResult> callback = pendingAuthorizationCallback;
        pendingAuthorizationCallback = null;
        return callback;
    }
}
