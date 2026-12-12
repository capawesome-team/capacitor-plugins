package io.capawesome.capacitorjs.plugins.liveupdate;

import static io.capawesome.capacitorjs.plugins.liveupdate.classes.JsonFields.getNonEmptyString;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.Logger;
import io.capawesome.capacitorjs.plugins.liveupdate.classes.UpdateFailure;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * The state of one app on the device, stored as one JSON record under its app ID.
 * A record that cannot be read counts as an empty record.
 */
class LiveUpdateAppPreferences {

    static final String SHARED_PREFERENCES_NAME = "capawesome_capacitor_live_update_apps"; // NEVER CHANGE

    private final String bundleIdKey = "bundleId"; // NEVER CHANGE
    private final String nativeVersionKey = "nativeVersion"; // NEVER CHANGE
    private final String pendingFailureKey = "pendingFailure"; // NEVER CHANGE
    private final int version = 1;
    private final String versionKey = "version"; // NEVER CHANGE

    @NonNull
    private final String appId;

    @NonNull
    private final SharedPreferences sharedPreferences;

    LiveUpdateAppPreferences(@NonNull SharedPreferences sharedPreferences, @NonNull String appId) {
        this.appId = appId;
        this.sharedPreferences = sharedPreferences;
    }

    @NonNull
    String getAppId() {
        return appId;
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

    /**
     * Removes the pending failure only if it is still the reported one, so a failure recorded in the meantime is kept.
     */
    void removeReportedFailure(@NonNull UpdateFailure failure) {
        if (!failure.equals(getPendingFailure())) {
            return;
        }
        trySetField(pendingFailureKey, null);
    }

    /**
     * Forgets the bundle if it was synced on another native version, because the bundle was built for that version.
     */
    void resetBundleIdIfNativeVersionChanged(@NonNull String nativeVersion) {
        if (nativeVersion.equals(getRecord().optString(nativeVersionKey, null))) {
            return;
        }
        // ALWAYS remove the bundle ID first, so an interrupted reset is done again at the next start.
        trySetField(bundleIdKey, null);
        trySetField(nativeVersionKey, nativeVersion);
    }

    void setBundleId(@NonNull String bundleId) {
        trySetField(bundleIdKey, bundleId);
    }

    void trySetPendingFailure(@NonNull UpdateFailure failure) {
        try {
            trySetField(pendingFailureKey, failure.toJSONObject());
        } catch (JSONException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to record the failed update: " + exception.getMessage());
        }
    }

    /**
     * @return The record, or an empty record if there is none or it cannot be read.
     */
    @NonNull
    private JSONObject getRecord() {
        String text = sharedPreferences.getString(appId, null);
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
        JSONObject record = getRecord();
        try {
            record.put(key, value);
            record.put(versionKey, version);
        } catch (JSONException exception) {
            Logger.warn(LiveUpdatePlugin.TAG, "Failed to save the state of the app: " + exception.getMessage());
            return;
        }
        sharedPreferences.edit().putString(appId, record.toString()).apply();
    }
}
