package io.capawesome.capacitorjs.plugins.datetimepicker.classes.options;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.getcapacitor.PluginCall;
import io.capawesome.capacitorjs.plugins.datetimepicker.AndroidDatePickerMode;
import io.capawesome.capacitorjs.plugins.datetimepicker.AndroidTimePickerMode;
import io.capawesome.capacitorjs.plugins.datetimepicker.DatetimePickerHelper;
import io.capawesome.capacitorjs.plugins.datetimepicker.classes.CustomException;
import io.capawesome.capacitorjs.plugins.datetimepicker.classes.CustomExceptions;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

public class PresentOptions {

    @Nullable
    private final AndroidDatePickerMode androidDatePickerMode;

    @Nullable
    private final AndroidTimePickerMode androidTimePickerMode;

    @NonNull
    private final String cancelButtonText;

    @NonNull
    private final Date date;

    @NonNull
    private final String doneButtonText;

    @NonNull
    private final String format;

    @Nullable
    private final Locale locale;

    @Nullable
    private final Date maxDate;

    @Nullable
    private final Date minDate;

    @NonNull
    private final String mode;

    @Nullable
    private final String theme;

    public PresentOptions(@NonNull PluginCall call) throws Exception {
        String format = call.getString("format", "yyyy-MM-dd'T'HH:mm:ss.sss'Z'");
        this.androidDatePickerMode = PresentOptions.getAndroidDatePickerModeFromCall(call);
        this.androidTimePickerMode = PresentOptions.getAndroidTimePickerModeFromCall(call);
        this.cancelButtonText = call.getString("cancelButtonText", "Cancel");
        this.doneButtonText = call.getString("doneButtonText", "Ok");
        this.format = format;
        this.locale = PresentOptions.getLocaleFromCall(call);
        this.theme = call.getString("theme");
        this.date = PresentOptions.getDateFromCall(call, format, this.locale);
        this.minDate = PresentOptions.getMinDateFromCall(call, format, this.locale);
        this.maxDate = PresentOptions.getMaxDateFromCall(call, format, this.locale);
        this.mode = PresentOptions.getModeFromCall(call);
    }

    @Nullable
    public AndroidDatePickerMode getAndroidDatePickerMode() {
        return androidDatePickerMode;
    }

    @Nullable
    public AndroidTimePickerMode getAndroidTimePickerMode() {
        return androidTimePickerMode;
    }

    @NonNull
    public String getCancelButtonText() {
        return cancelButtonText;
    }

    @NonNull
    public Date getDate() {
        return date;
    }

    @NonNull
    public String getDoneButtonText() {
        return doneButtonText;
    }

    @NonNull
    public String getFormat() {
        return format;
    }

    @Nullable
    public Locale getLocale() {
        return locale;
    }

    @Nullable
    public Date getMaxDate() {
        return maxDate;
    }

    @Nullable
    public Date getMinDate() {
        return minDate;
    }

    @NonNull
    public String getMode() {
        return mode;
    }

    @Nullable
    public String getTheme() {
        return theme;
    }

    @Nullable
    private static AndroidDatePickerMode getAndroidDatePickerModeFromCall(@NonNull PluginCall call) {
        String androidDatePickerMode = call.getString("androidDatePickerMode");
        return DatetimePickerHelper.convertStringToDatePickerMode(androidDatePickerMode);
    }

    @Nullable
    private static AndroidTimePickerMode getAndroidTimePickerModeFromCall(@NonNull PluginCall call) {
        String androidTimePickerMode = call.getString("androidTimePickerMode");
        return DatetimePickerHelper.convertStringToTimePickerMode(androidTimePickerMode);
    }

    @NonNull
    private static Date getDateFromCall(@NonNull PluginCall call, @NonNull String format, @Nullable Locale locale) throws ParseException {
        String value = call.getString("value");
        if (value == null) {
            return new Date();
        }
        return DatetimePickerHelper.convertStringToDate(format, value, locale);
    }

    @Nullable
    private static Locale getLocaleFromCall(@NonNull PluginCall call) {
        String locale = call.getString("locale");
        if (locale == null) {
            return null;
        }
        return DatetimePickerHelper.convertStringToLocale(locale);
    }

    @Nullable
    private static Date getMaxDateFromCall(@NonNull PluginCall call, @NonNull String format, @Nullable Locale locale) throws ParseException {
        String max = call.getString("max");
        if (max == null) {
            return null;
        }
        return DatetimePickerHelper.convertStringToDate(format, max, locale);
    }

    @Nullable
    private static Date getMinDateFromCall(@NonNull PluginCall call, @NonNull String format, @Nullable Locale locale) throws ParseException {
        String min = call.getString("min");
        if (min == null) {
            return null;
        }
        return DatetimePickerHelper.convertStringToDate(format, min, locale);
    }

    @NonNull
    private static String getModeFromCall(@NonNull PluginCall call) throws CustomException {
        String mode = call.getString("mode", "datetime");
        if (!Arrays.asList("date", "datetime", "month", "time").contains(mode)) {
            throw CustomExceptions.MODE_INVALID;
        }
        return mode;
    }
}
