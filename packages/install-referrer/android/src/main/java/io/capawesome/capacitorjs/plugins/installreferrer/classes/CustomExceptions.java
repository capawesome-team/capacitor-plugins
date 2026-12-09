package io.capawesome.capacitorjs.plugins.installreferrer.classes;

public class CustomExceptions {

    public static final CustomException DEVELOPER_ERROR = new CustomException(
        "DEVELOPER_ERROR",
        "The install referrer request failed due to a developer error."
    );
    public static final CustomException SERVICE_UNAVAILABLE = new CustomException(
        "SERVICE_UNAVAILABLE",
        "The install referrer service is currently unavailable."
    );
    public static final CustomException UNAVAILABLE = new CustomException("UNAVAILABLE", "This method is not available on this device.");
}
