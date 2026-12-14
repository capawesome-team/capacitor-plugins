package io.capawesome.capacitorjs.plugins.liveupdate;

import static io.capawesome.capacitorjs.plugins.liveupdate.classes.JsonFields.getNonEmptyString;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.SignatureVerificationFailure;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * The state of one app on the device, stored as one JSON record under its name.
 * A record that cannot be read counts as an empty record.
 */
class LiveUpdateAppPreferences {

    static final String SHARED_PREFERENCES_NAME = "capawesome_capacitor_live_update_apps"; // NEVER CHANGE

    /** Makes every change of a record one step, also across objects with the same name on other threads. */
    private static final Object lock = new Object();

    private final String blockedBundleIdsKey = "blockedBundleIds"; // NEVER CHANGE
    private final int blockedBundleIdsLimit = 100;
    private final String bundleIdKey = "bundleId"; // NEVER CHANGE
    private final String nativeVersionKey = "nativeVersion"; // NEVER CHANGE
    private final String pendingFailureKey = "pendingFailure"; // NEVER CHANGE
    private final String previousBundleIdKey = "previousBundleId"; // NEVER CHANGE
    private final String signatureVerificationFailureKey = "signatureVerificationFailure"; // NEVER CHANGE
    private final int version = 1;
    private final String versionKey = "version"; // NEVER CHANGE

    @NonNull
    private final String name;

    @NonNull
    private final SharedPreferences sharedPreferences;

    LiveUpdateAppPreferences(@NonNull SharedPreferences sharedPreferences, @NonNull String name) {
        this.name = name;
        this.sharedPreferences = sharedPreferences;
    }

    /**
     * Skips a bundle that is blocked already. The oldest bundle goes first when the limit is reached.
     */
    void addBlockedBundleId(@NonNull String bundleId) {
        synchronized (lock) {
            List<String> bundleIds = getBlockedBundleIds();
            if (bundleIds.contains(bundleId)) {
                return;
            }
            if (bundleIds.size() >= blockedBundleIdsLimit) {
                bundleIds.remove(0);
            }
            bundleIds.add(bundleId);
            setBlockedBundleIds(bundleIds);
        }
    }

    void clearBlockedBundleIds() {
        setBlockedBundleIds(new ArrayList<>());
    }

    /**
     * @return The blocked bundles, the oldest first.
     */
    @NonNull
    List<String> getBlockedBundleIds() {
        List<String> bundleIds = new ArrayList<>();
        JSONArray array = getRecord().optJSONArray(blockedBundleIdsKey);
        if (array == null) {
            return bundleIds;
        }
        for (int i = 0; i < array.length(); i++) {
            String bundleId = array.optString(i, "");
            if (!bundleId.isEmpty()) {
                bundleIds.add(bundleId);
            }
        }
        return bundleIds;
    }

    @Nullable
    String getBundleId() {
        return getNonEmptyString(getRecord(), bundleIdKey);
    }

    @Nullable
    UpdateFailure getPendingFailure() {
        JSONObject failure = getRecord().optJSONObject(pendingFailureKey);
        return failure == null ? null : UpdateFailure.parse(failure.toString());
    }

    @Nullable
    String getPreviousBundleId() {
        return getNonEmptyString(getRecord(), previousBundleIdKey);
    }

    @Nullable
    SignatureVerificationFailure getSignatureVerificationFailure() {
        return SignatureVerificationFailure.parse(getRecord().optJSONObject(signatureVerificationFailureKey));
    }

    /**
     * Removes the pending failure only if it is still the reported one, so a failure recorded in the meantime is kept.
     */
    void removeReportedFailure(@NonNull UpdateFailure failure) {
        synchronized (lock) {
            if (!failure.equals(getPendingFailure())) {
                return;
            }
            trySetField(pendingFailureKey, null);
        }
    }

    /**
     * Forgets the bundle if it was synced on another native version, because the bundle was built for that version.
     */
    void resetBundleIdIfNativeVersionChanged(@NonNull String nativeVersion) {
        synchronized (lock) {
            if (nativeVersion.equals(getRecord().optString(nativeVersionKey, null))) {
                return;
            }
            // ALWAYS remove the bundle ID first, so an interrupted reset is done again at the next start.
            setBundleId(null);
            trySetField(nativeVersionKey, nativeVersion);
        }
    }

    /**
     * An empty list removes the field.
     */
    void setBlockedBundleIds(@NonNull List<String> bundleIds) {
        trySetField(blockedBundleIdsKey, bundleIds.isEmpty() ? null : new JSONArray(bundleIds));
    }

    void setBundleId(@Nullable String bundleId) {
        trySetField(bundleIdKey, bundleId);
    }

    void setPreviousBundleId(@Nullable String bundleId) {
        trySetField(previousBundleIdKey, bundleId);
    }

    void trySetPendingFailure(@NonNull UpdateFailure failure) {
        try {
            trySetField(pendingFailureKey, failure.toJSONObject());
        } catch (JSONException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to record the failed update: " + exception.getMessage());
        }
    }

    void trySetSignatureVerificationFailure(@NonNull SignatureVerificationFailure failure) {
        try {
            trySetField(signatureVerificationFailureKey, failure.toJSONObject());
        } catch (JSONException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to record the failed signature verification: " + exception.getMessage());
        }
    }

    /**
     * @return The record, or an empty record if there is none or it cannot be read.
     */
    @NonNull
    private JSONObject getRecord() {
        String text = sharedPreferences.getString(name, null);
        if (text == null) {
            return new JSONObject();
        }
        try {
            JSONObject record = new JSONObject(text);
            return record.optInt(versionKey) == version ? record : new JSONObject();
        } catch (JSONException exception) {
            return new JSONObject();
        }
    }

    /**
     * Sets one field and keeps the other fields of the record. A `null` value removes the field.
     */
    private void trySetField(@NonNull String key, @Nullable Object value) {
        try {
            synchronized (lock) {
                JSONObject record = getRecord();
                record.put(key, value);
                record.put(versionKey, version);
                sharedPreferences.edit().putString(name, record.toString()).apply();
            }
        } catch (JSONException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to save the state of the app: " + exception.getMessage());
        }
    }
}
