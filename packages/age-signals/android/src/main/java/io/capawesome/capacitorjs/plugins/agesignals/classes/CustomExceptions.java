package io.capawesome.capacitorjs.plugins.agesignals.classes;

public class CustomExceptions {

    public static final CustomException NETWORK_ERROR = new CustomException("NETWORK_ERROR", "No available network is found.");
    public static final CustomException CANNOT_BIND_TO_SERVICE = new CustomException(
        "CANNOT_BIND_TO_SERVICE",
        "Binding to the service in the Play Store has failed. This can be due to having an old Play Store version installed on the device or device memory is overloaded."
    );
    public static final CustomException CLIENT_TRANSIENT_ERROR = new CustomException(
        "CLIENT_TRANSIENT_ERROR",
        "There was a transient error in the client device."
    );
    public static final CustomException APP_NOT_OWNED = new CustomException("APP_NOT_OWNED", "The app was not installed by Google Play.");
    public static final CustomException INTERNAL_ERROR = new CustomException("INTERNAL_ERROR", "Unknown internal error.");
    public static final CustomException SDK_VERSION_OUTDATED = new CustomException(
        "SDK_VERSION_OUTDATED",
        "The Age Signals SDK version is outdated."
    );
    public static final CustomException FAKE_MANAGER_NOT_ALLOWED = new CustomException(
        "FAKE_MANAGER_NOT_ALLOWED",
        "The fake manager is only available in debuggable builds."
    );
    public static final CustomException FAKE_MANAGER_NOT_ENABLED = new CustomException(
        "FAKE_MANAGER_NOT_ENABLED",
        "Fake manager is not enabled."
    );
    public static final CustomException UNAVAILABLE = new CustomException("UNAVAILABLE", "This method is not available on this device.");
    public static final CustomException REGULATORY_FEATURES_MISSING = new CustomException(null, "regulatoryFeatures must be provided.");
    public static final CustomException STATUS_MISSING = new CustomException(null, "status must be provided.");
}
