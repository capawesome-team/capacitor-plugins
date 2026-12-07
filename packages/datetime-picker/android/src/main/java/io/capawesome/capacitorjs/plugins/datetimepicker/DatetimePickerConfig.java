package io.capawesome.capacitorjs.plugins.datetimepicker;

public class DatetimePickerConfig {

    private AndroidDatePickerMode androidDatePickerMode = AndroidDatePickerMode.CALENDAR;
    private AndroidTimePickerMode androidTimePickerMode = AndroidTimePickerMode.CLOCK;
    private Theme theme = Theme.AUTO;

    public AndroidDatePickerMode getAndroidDatePickerMode() {
        return androidDatePickerMode;
    }

    public AndroidTimePickerMode getAndroidTimePickerMode() {
        return androidTimePickerMode;
    }

    public Theme getTheme() {
        return theme;
    }

    public void setAndroidDatePickerMode(String value, AndroidDatePickerMode fallback) {
        AndroidDatePickerMode androidDatePickerMode = DatetimePickerHelper.convertStringToDatePickerMode(value);
        if (androidDatePickerMode == null) {
            this.androidDatePickerMode = fallback;
        } else {
            this.androidDatePickerMode = androidDatePickerMode;
        }
    }

    public void setAndroidTimePickerMode(String value, AndroidTimePickerMode fallback) {
        AndroidTimePickerMode androidTimePickerMode = DatetimePickerHelper.convertStringToTimePickerMode(value);
        if (androidTimePickerMode == null) {
            this.androidTimePickerMode = fallback;
        } else {
            this.androidTimePickerMode = androidTimePickerMode;
        }
    }

    public void setTheme(String value, Theme fallback) {
        Theme theme = DatetimePickerHelper.convertStringToTheme(value);
        if (theme == null) {
            this.theme = fallback;
        } else {
            this.theme = theme;
        }
    }
}
