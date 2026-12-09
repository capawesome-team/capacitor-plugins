package io.capawesome.capacitorjs.plugins.applauncher.classes;

public class CustomExceptions {

    public static final CustomException UNAVAILABLE = new CustomException("UNAVAILABLE", "This method is not available on this device.");
    public static final CustomException URL_MISSING = new CustomException(null, "url must be provided.");
}
