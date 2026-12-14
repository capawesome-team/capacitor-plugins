package io.capawesome.capacitorjs.plugins.liveupdate.classes;

import static io.capawesome.capacitorjs.plugins.liveupdate.classes.JsonFields.getNonEmptyString;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * A bundle that failed the signature verification, with the public key it was verified with.
 * The values are set one by one so that every call names the field it sets.
 */
public class SignatureVerificationFailure {

    @Nullable
    private String bundleId;

    @Nullable
    private String publicKey;

    @Nullable
    public String getBundleId() {
        return bundleId;
    }

    @Nullable
    public String getPublicKey() {
        return publicKey;
    }

    /**
     * @return The failure, or `null` if the JSON is not a readable failure.
     */
    @Nullable
    public static SignatureVerificationFailure parse(@Nullable JSONObject json) {
        if (json == null) {
            return null;
        }
        SignatureVerificationFailure failure = new SignatureVerificationFailure()
            .setBundleId(getNonEmptyString(json, "bundleId"))
            .setPublicKey(getNonEmptyString(json, "publicKey"));
        if (failure.bundleId == null || failure.publicKey == null) {
            return null;
        }
        return failure;
    }

    @NonNull
    public SignatureVerificationFailure setBundleId(@Nullable String bundleId) {
        this.bundleId = bundleId;
        return this;
    }

    @NonNull
    public SignatureVerificationFailure setPublicKey(@Nullable String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    @NonNull
    public JSONObject toJSONObject() throws JSONException {
        JSONObject json = new JSONObject();
        json.putOpt("bundleId", bundleId);
        json.putOpt("publicKey", publicKey);
        return json;
    }
}
