package io.capawesome.capacitorjs.plugins.wallet.classes;

public class CustomExceptions {

    public static final CustomException JWT_MISSING = new CustomException(null, "jwt must be provided.");
    public static final CustomException UNAVAILABLE = new CustomException("UNAVAILABLE", "This method is not available on this device.");
}
