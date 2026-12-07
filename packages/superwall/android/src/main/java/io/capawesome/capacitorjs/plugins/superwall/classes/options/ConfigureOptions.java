package io.capawesome.capacitorjs.plugins.superwall.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.JSObject;
import com.getcapacitor.PluginCall;
import com.superwall.sdk.config.options.PaywallOptions;
import com.superwall.sdk.config.options.SuperwallOptions;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import io.capawesome.capacitorjs.plugins.superwall.classes.CustomExceptions;
import java.util.EnumSet;
import org.json.JSONArray;
import org.json.JSONException;

public class ConfigureOptions {

    @NonNull
    private final String apiKey;

    @Nullable
    private final SuperwallOptions options;

    public ConfigureOptions(@NonNull PluginCall call) throws Exception {
        this.apiKey = getApiKeyFromCall(call);
        this.options = buildSuperwallOptions(getOptionsFromCall(call));
    }

    @NonNull
    public String getApiKey() {
        return apiKey;
    }

    @Nullable
    public SuperwallOptions getSuperwallOptions() {
        return options;
    }

    private static void applyLoggingOptions(@NonNull JSObject source, @NonNull SuperwallOptions options) {
        SuperwallOptions.Logging logging = new SuperwallOptions.Logging();

        String levelStr = source.getString("level");
        if (levelStr != null) {
            logging.setLevel(parseLogLevel(levelStr));
        }

        try {
            JSONArray scopesArray = source.getJSONArray("scopes");
            if (scopesArray != null && scopesArray.length() > 0) {
                EnumSet<LogScope> scopes = parseLogScopes(scopesArray);
                if (!scopes.isEmpty()) {
                    logging.setScopes(scopes);
                }
            }
        } catch (Exception e) {
            // Skip scopes if array is invalid
        }

        options.setLogging(logging);
    }

    private static void applyPaywallOptions(@NonNull JSObject source, @NonNull SuperwallOptions options) {
        PaywallOptions paywallOptions = new PaywallOptions();

        Boolean isHapticFeedbackEnabled = source.getBool("isHapticFeedbackEnabled");
        if (isHapticFeedbackEnabled != null) {
            paywallOptions.setHapticFeedbackEnabled(isHapticFeedbackEnabled);
        }

        Boolean shouldShowPurchaseFailureAlert = source.getBool("shouldShowPurchaseFailureAlert");
        if (shouldShowPurchaseFailureAlert != null) {
            paywallOptions.setShouldShowPurchaseFailureAlert(shouldShowPurchaseFailureAlert);
        }

        Boolean shouldPreload = source.getBool("shouldPreload");
        if (shouldPreload != null) {
            paywallOptions.setShouldPreload(shouldPreload);
        }

        Boolean automaticallyDismiss = source.getBool("automaticallyDismiss");
        if (automaticallyDismiss != null) {
            paywallOptions.setAutomaticallyDismiss(automaticallyDismiss);
        }

        options.setPaywalls(paywallOptions);
    }

    @Nullable
    private static SuperwallOptions buildSuperwallOptions(@Nullable JSObject optionsObject) {
        if (optionsObject == null) {
            return null;
        }

        SuperwallOptions superwallOptions = new SuperwallOptions();

        JSObject paywallsObj = optionsObject.getJSObject("paywalls");
        if (paywallsObj != null) {
            applyPaywallOptions(paywallsObj, superwallOptions);
        }

        JSObject loggingObj = optionsObject.getJSObject("logging");
        if (loggingObj != null) {
            applyLoggingOptions(loggingObj, superwallOptions);
        }

        String networkEnvStr = optionsObject.getString("networkEnvironment");
        if (networkEnvStr != null) {
            superwallOptions.setNetworkEnvironment(parseNetworkEnvironment(networkEnvStr));
        }

        String localeIdentifier = optionsObject.getString("localeIdentifier");
        if (localeIdentifier != null) {
            superwallOptions.setLocaleIdentifier(localeIdentifier);
        }

        // Android-specific options
        Boolean shouldObservePurchases = optionsObject.getBool("shouldObservePurchases");
        if (shouldObservePurchases != null) {
            superwallOptions.setShouldObservePurchases(shouldObservePurchases);
        }

        Boolean isExternalDataCollectionEnabled = optionsObject.getBool("isExternalDataCollectionEnabled");
        if (isExternalDataCollectionEnabled != null) {
            superwallOptions.setExternalDataCollectionEnabled(isExternalDataCollectionEnabled);
        }

        return superwallOptions;
    }

    @NonNull
    private static String getApiKeyFromCall(@NonNull PluginCall call) throws Exception {
        String apiKey = call.getString("apiKey");
        if (apiKey == null) {
            throw CustomExceptions.API_KEY_MISSING;
        }
        return apiKey;
    }

    @Nullable
    private static JSObject getOptionsFromCall(@NonNull PluginCall call) {
        return call.getObject("options");
    }

    @NonNull
    private static LogLevel parseLogLevel(@NonNull String value) {
        switch (value) {
            case "DEBUG":
                return LogLevel.debug;
            case "INFO":
                return LogLevel.info;
            case "WARN":
                return LogLevel.warn;
            case "ERROR":
                return LogLevel.error;
            default:
                return LogLevel.warn;
        }
    }

    @NonNull
    private static EnumSet<LogScope> parseLogScopes(@NonNull JSONArray values) throws JSONException {
        EnumSet<LogScope> scopes = EnumSet.noneOf(LogScope.class);
        for (int i = 0; i < values.length(); i++) {
            String scopeStr = values.getString(i);
            LogScope scope = null;
            switch (scopeStr) {
                case "ALL":
                    scope = LogScope.all;
                    break;
                case "CONFIG":
                    scope = LogScope.configManager;
                    break;
                case "EVENTS":
                    scope = LogScope.paywallEvents;
                    break;
                case "PAYWALLS":
                    scope = LogScope.paywallPresentation;
                    break;
                case "PURCHASES":
                    scope = LogScope.productsManager;
                    break;
            }
            if (scope != null) {
                scopes.add(scope);
            }
        }
        return scopes;
    }

    @NonNull
    private static SuperwallOptions.NetworkEnvironment parseNetworkEnvironment(@NonNull String value) {
        switch (value) {
            case "RELEASE":
                return new SuperwallOptions.NetworkEnvironment.Release();
            case "DEVELOPER":
                return new SuperwallOptions.NetworkEnvironment.Developer();
            default:
                return new SuperwallOptions.NetworkEnvironment.Release();
        }
    }
}
