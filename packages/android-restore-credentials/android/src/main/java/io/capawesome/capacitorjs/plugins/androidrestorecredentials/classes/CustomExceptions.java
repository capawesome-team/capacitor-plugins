package io.capawesome.capacitorjs.plugins.androidrestorecredentials.classes;

public class CustomExceptions {

    public static final CustomException CREATE_FAILED = new CustomException(null, "The restore credential could not be created.");
    public static final CustomException GET_FAILED = new CustomException(null, "The restore credential could not be retrieved.");
    public static final CustomException GOOGLE_PLAY_SERVICES_UNAVAILABLE = new CustomException(
        "UNAVAILABLE",
        "Google Play services is not available on this device."
    );
    public static final CustomException REQUEST_JSON_MISSING = new CustomException(null, "requestJson must be provided.");
    public static final CustomException RESTORE_CREDENTIAL_NOT_FOUND = new CustomException(
        "RESTORE_CREDENTIAL_NOT_FOUND",
        "No restore credential was found on this device."
    );
}
