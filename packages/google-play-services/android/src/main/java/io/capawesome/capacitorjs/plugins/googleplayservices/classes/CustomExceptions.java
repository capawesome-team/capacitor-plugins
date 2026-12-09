package io.capawesome.capacitorjs.plugins.googleplayservices.classes;

public class CustomExceptions {

    public static final CustomException CANCELED = new CustomException("CANCELED", "The user canceled the operation.");
    public static final CustomException UNAVAILABLE = new CustomException("UNAVAILABLE", "This method is not available on this device.");
}
