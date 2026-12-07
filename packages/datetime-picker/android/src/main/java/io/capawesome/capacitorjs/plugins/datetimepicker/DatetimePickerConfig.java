package io.capawesome.capacitorjs.plugins.datetimepicker;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class DatetimePickerConfig {

    @NonNull
    private AndroidDatePickerMode androidDatePickerMode = AndroidDatePickerMode.CALENDAR;

    @NonNull
    private AndroidTimePickerMode androidTimePickerMode = AndroidTimePickerMode.CLOCK;

    @NonNull
    private Theme theme = Theme.AUTO;

    @NonNull
    public AndroidDatePickerMode getAndroidDatePickerMode() {
        return androidDatePickerMode;
    }

    @NonNull
    public AndroidTimePickerMode getAndroidTimePickerMode() {
        return androidTimePickerMode;
    }

    @NonNull
    public Theme getTheme() {
        return theme;
    }

    public void setAndroidDatePickerMode(@Nullable String value, @NonNull AndroidDatePickerMode fallback) {
        AndroidDatePickerMode androidDatePickerMode = DatetimePickerHelper.convertStringToDatePickerMode(value);
        if (androidDatePickerMode == null) {
            this.androidDatePickerMode = fallback;
        } else {
            this.androidDatePickerMode = androidDatePickerMode;
        }
    }

    public void setAndroidTimePickerMode(@Nullable String value, @NonNull AndroidTimePickerMode fallback) {
        AndroidTimePickerMode androidTimePickerMode = DatetimePickerHelper.convertStringToTimePickerMode(value);
        if (androidTimePickerMode == null) {
            this.androidTimePickerMode = fallback;
        } else {
            this.androidTimePickerMode = androidTimePickerMode;
        }
    }

    public void setTheme(@Nullable String value, @NonNull Theme fallback) {
        Theme theme = DatetimePickerHelper.convertStringToTheme(value);
        if (theme == null) {
            this.theme = fallback;
        } else {
            this.theme = theme;
        }
    }
}
