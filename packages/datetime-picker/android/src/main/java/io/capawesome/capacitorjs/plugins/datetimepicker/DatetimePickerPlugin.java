package io.capawesome.capacitorjs.plugins.datetimepicker;

import android.content.res.Configuration;
import android.util.Log;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import io.capawesome.capacitorjs.plugins.datetimepicker.classes.options.PresentOptions;

@CapacitorPlugin(name = "DatetimePicker")
public class DatetimePickerPlugin extends Plugin {

    public static final String TAG = "DatetimePickerPlugin";

    public static final String ERROR_PICKER_CANCELED = "The picker was canceled.";
    public static final String ERROR_PICKER_DISMISSED = "The picker was dismissed.";
    public static final String ERROR_CODE_CANCELED = "canceled";
    public static final String ERROR_CODE_DISMISSED = "dismissed";

    private DatetimePicker implementation;

    public void load() {
        DatetimePickerConfig config = getDatetimePickerConfig();
        implementation = new DatetimePicker(this, config);
    }

    @PluginMethod
    public void cancel(PluginCall call) {
        getActivity().runOnUiThread(() -> {
            try {
                implementation.cancel();
                call.resolve();
            } catch (Exception ex) {
                String message = ex.getLocalizedMessage();
                Log.e(TAG, message);
                call.reject(message);
            }
        });
    }

    @PluginMethod
    public void present(PluginCall call) {
        try {
            PresentOptions options = new PresentOptions(call);
            PresentResultCallback resultCallback = new PresentResultCallback();
            resultCallback.setSuccessListener(selectedDate -> {
                String dateAsString = DatetimePickerHelper.convertDateToString(options.getFormat(), selectedDate, options.getLocale());
                JSObject result = new JSObject();
                result.put("value", dateAsString);
                call.resolve(result);
            });
            resultCallback.setCancelListener(() -> call.reject(ERROR_PICKER_CANCELED, ERROR_CODE_CANCELED));
            resultCallback.setDismissListener(() -> call.reject(ERROR_PICKER_DISMISSED, ERROR_CODE_DISMISSED));

            getActivity().runOnUiThread(() -> {
                try {
                    implementation.present(options, resultCallback);
                } catch (Exception ex) {
                    String message = ex.getLocalizedMessage();
                    Log.e(TAG, message);
                    call.reject(message);
                }
            });
        } catch (Exception ex) {
            String message = ex.getLocalizedMessage();
            Log.e(TAG, message);
            call.reject(message);
        }
    }

    @Override
    protected void handleOnConfigurationChanged(Configuration newConfig) {
        super.handleOnConfigurationChanged(newConfig);
        if (implementation != null) {
            implementation.handleConfigurationChanged(newConfig);
        }
    }

    @Override
    protected void handleOnDestroy() {
        super.handleOnDestroy();
        if (implementation != null) {
            implementation.handleDestroy();
        }
    }

    private DatetimePickerConfig getDatetimePickerConfig() {
        DatetimePickerConfig config = new DatetimePickerConfig();

        String androidDatePickerMode = getConfig().getString("androidDatePickerMode");
        config.setAndroidDatePickerMode(androidDatePickerMode, config.getAndroidDatePickerMode());

        String androidTimePickerMode = getConfig().getString("androidTimePickerMode");
        config.setAndroidTimePickerMode(androidTimePickerMode, config.getAndroidTimePickerMode());

        String theme = getConfig().getString("theme");
        config.setTheme(theme, config.getTheme());

        return config;
    }
}
