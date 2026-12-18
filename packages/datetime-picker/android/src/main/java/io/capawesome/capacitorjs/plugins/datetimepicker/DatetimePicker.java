package io.capawesome.capacitorjs.plugins.datetimepicker;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.text.format.DateFormat;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.NumberPicker;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.capawesome.capacitorjs.plugins.datetimepicker.classes.options.PresentOptions;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DatetimePicker {

    private static final int CONFIGURATION_CHANGES_REQUIRING_DISMISS =
        ActivityInfo.CONFIG_LOCALE | ActivityInfo.CONFIG_FONT_SCALE | ActivityInfo.CONFIG_LAYOUT_DIRECTION;

    private final DatetimePickerPlugin plugin;
    private final DatetimePickerConfig config;
    private Dialog activeDialog;
    private Configuration lastConfiguration;

    public DatetimePicker(DatetimePickerPlugin plugin, DatetimePickerConfig config) {
        this.plugin = plugin;
        this.config = config;
        this.lastConfiguration = new Configuration(plugin.getContext().getResources().getConfiguration());
    }

    public void handleConfigurationChanged(@NonNull Configuration newConfiguration) {
        int diff = lastConfiguration.diff(newConfiguration);
        lastConfiguration = new Configuration(newConfiguration);
        if ((diff & CONFIGURATION_CHANGES_REQUIRING_DISMISS) != 0) {
            cancel();
        }
    }

    public void handleDestroy() {
        cancel();
    }

    public void present(@NonNull PresentOptions options, @NonNull PresentResultCallback callback) {
        switch (options.getMode()) {
            case "date":
                presentDatePicker(options, callback);
                break;
            case "datetime":
                presentDatetimePicker(options, callback);
                break;
            case "month":
                presentMonthPicker(options, callback);
                break;
            case "time":
                presentTimePicker(options, options.getDate(), callback);
                break;
        }
    }

    private void presentDatePicker(@NonNull PresentOptions options, @NonNull PresentResultCallback callback) {
        if (options.getLocale() != null) {
            this.updateLocaleConfiguration(options.getLocale());
        }

        Calendar calendar = this.createCalendarFromDate(options.getDate(), options.getLocale());

        final DatePickerDialog dialog = new DatePickerDialog(
            plugin.getContext(),
            getTheme(options.getTheme(), getAndroidDatePickerMode(options), getAndroidTimePickerMode(options)),
            (view, year, month, dayOfMonth) -> {
                calendar.set(year, month, dayOfMonth);
                callback.success(calendar.getTime());
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        );
        dialog.setOnDismissListener(_dialog -> {
            if (activeDialog == _dialog) {
                activeDialog = null;
            }
            callback.dismiss();
        });
        dialog.create();
        activeDialog = dialog;

        Button doneButton = dialog.getButton(Dialog.BUTTON_POSITIVE);
        doneButton.setText(options.getDoneButtonText());

        Button cancelButton = dialog.getButton(Dialog.BUTTON_NEGATIVE);
        cancelButton.setText(options.getCancelButtonText());
        cancelButton.setOnClickListener(view -> {
            callback.cancel();
            dialog.dismiss();
        });

        DatePicker picker = dialog.getDatePicker();
        if (options.getMinDate() != null) {
            picker.setMinDate(options.getMinDate().getTime());
        }
        if (options.getMaxDate() != null) {
            picker.setMaxDate(options.getMaxDate().getTime());
        }

        dialog.show();
    }

    private void presentDatetimePicker(@NonNull PresentOptions options, @NonNull PresentResultCallback callback) {
        PresentResultCallback dateResultCallback = new PresentResultCallback();
        dateResultCallback.setSuccessListener(selectedDate -> {
            PresentResultCallback timeResultCallback = new PresentResultCallback();
            timeResultCallback.setSuccessListener((Date selectedDateAndTime) -> callback.success(selectedDateAndTime));
            timeResultCallback.setCancelListener(() -> callback.cancel());
            timeResultCallback.setDismissListener(() -> callback.dismiss());
            presentTimePicker(options, selectedDate, timeResultCallback);
        });
        dateResultCallback.setCancelListener(() -> callback.cancel());
        dateResultCallback.setDismissListener(() -> callback.dismiss());
        presentDatePicker(options, dateResultCallback);
    }

    private void presentMonthPicker(@NonNull PresentOptions options, @NonNull PresentResultCallback callback) {
        Locale locale = options.getLocale();
        Date minDate = options.getMinDate();
        Date maxDate = options.getMaxDate();
        if (locale != null) {
            this.updateLocaleConfiguration(locale);
        }

        Locale effectiveLocale = locale != null ? locale : Locale.getDefault();
        Calendar selected = this.createCalendarFromDate(options.getDate(), effectiveLocale);

        int currentYear = Calendar.getInstance(effectiveLocale).get(Calendar.YEAR);
        int rawMinYear = minDate != null ? getYearFromDate(minDate, effectiveLocale) : currentYear - 100;
        int rawMaxYear = maxDate != null ? getYearFromDate(maxDate, effectiveLocale) : currentYear + 100;
        final int minYear = rawMinYear > rawMaxYear ? rawMaxYear : rawMinYear;
        final int maxYear = rawMaxYear;

        int initialYear = clamp(selected.get(Calendar.YEAR), minYear, maxYear);
        int initialMonth = selected.get(Calendar.MONTH);

        int themeRes = getTheme(options.getTheme(), null, null);
        Context themedContext = new ContextThemeWrapper(plugin.getContext(), themeRes);
        LayoutInflater inflater = LayoutInflater.from(themedContext);
        View dialogView = inflater.inflate(R.layout.dialog_month_picker, null);

        NumberPicker monthPicker = dialogView.findViewById(R.id.month_picker_month);
        NumberPicker yearPicker = dialogView.findViewById(R.id.month_picker_year);

        String[] monthNames = new DateFormatSymbols(effectiveLocale).getMonths();
        String[] displayedMonths = new String[12];
        System.arraycopy(monthNames, 0, displayedMonths, 0, 12);

        yearPicker.setMinValue(minYear);
        yearPicker.setMaxValue(maxYear);
        yearPicker.setValue(initialYear);
        yearPicker.setWrapSelectorWheel(false);
        yearPicker.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);
        monthPicker.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);

        applyMonthRange(monthPicker, displayedMonths, initialYear, minYear, maxYear, minDate, maxDate, initialMonth, effectiveLocale);

        yearPicker.setOnValueChangedListener((picker, oldVal, newVal) ->
            applyMonthRange(monthPicker, displayedMonths, newVal, minYear, maxYear, minDate, maxDate, monthPicker.getValue(), effectiveLocale)
        );

        final AlertDialog dialog = new AlertDialog.Builder(themedContext)
            .setView(dialogView)
            .setPositiveButton(options.getDoneButtonText(), (DialogInterface d, int which) -> {
                Calendar result = Calendar.getInstance(effectiveLocale);
                result.set(yearPicker.getValue(), monthPicker.getValue(), 1, 0, 0, 0);
                result.set(Calendar.MILLISECOND, 0);
                callback.success(result.getTime());
            })
            .setNegativeButton(options.getCancelButtonText(), (DialogInterface d, int which) -> {
                callback.cancel();
                d.dismiss();
            })
            .create();

        dialog.setOnDismissListener(_dialog -> {
            if (activeDialog == _dialog) {
                activeDialog = null;
            }
            callback.dismiss();
        });

        activeDialog = dialog;
        dialog.show();
    }

    private void presentTimePicker(@NonNull PresentOptions options, @NonNull Date date, @NonNull PresentResultCallback callback) {
        if (options.getLocale() != null) {
            this.updateLocaleConfiguration(options.getLocale());
        }

        Calendar calendar = this.createCalendarFromDate(date, options.getLocale());
        boolean is24HourView = DateFormat.is24HourFormat(plugin.getContext());
        if (options.getLocale() != null) {
            is24HourView = DatetimePickerHelper.is24HourLocale(options.getLocale());
        }

        final TimePickerDialog dialog = new TimePickerDialog(
            plugin.getContext(),
            getTheme(options.getTheme(), getAndroidDatePickerMode(options), getAndroidTimePickerMode(options)),
            (view, hourOfDay, minute) -> {
                calendar.set(
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH),
                    hourOfDay,
                    minute
                );
                callback.success(calendar.getTime());
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            is24HourView
        );
        dialog.setOnDismissListener(_dialog -> {
            if (activeDialog == _dialog) {
                activeDialog = null;
            }
            callback.dismiss();
        });
        dialog.create();
        activeDialog = dialog;

        Button doneButton = dialog.getButton(Dialog.BUTTON_POSITIVE);
        doneButton.setText(options.getDoneButtonText());

        Button cancelButton = dialog.getButton(Dialog.BUTTON_NEGATIVE);
        cancelButton.setText(options.getCancelButtonText());
        cancelButton.setOnClickListener(view -> {
            callback.cancel();
            dialog.dismiss();
        });

        dialog.show();
    }

    private void applyMonthRange(
        NumberPicker monthPicker,
        String[] monthNames,
        int year,
        int minYear,
        int maxYear,
        @Nullable Date minDate,
        @Nullable Date maxDate,
        int currentMonth,
        Locale locale
    ) {
        int minMonth = 0;
        int maxMonth = 11;
        if (minDate != null && year == minYear) {
            minMonth = getMonthFromDate(minDate, locale);
        }
        if (maxDate != null && year == maxYear) {
            maxMonth = getMonthFromDate(maxDate, locale);
        }
        if (minMonth > maxMonth) {
            minMonth = maxMonth;
        }

        int rangeSize = maxMonth - minMonth + 1;
        String[] displayed = new String[rangeSize];
        System.arraycopy(monthNames, minMonth, displayed, 0, rangeSize);

        monthPicker.setDisplayedValues(null);
        monthPicker.setMinValue(minMonth);
        monthPicker.setMaxValue(maxMonth);
        monthPicker.setDisplayedValues(displayed);
        monthPicker.setWrapSelectorWheel(false);
        monthPicker.setValue(clamp(currentMonth, minMonth, maxMonth));
    }

    private int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private int getYearFromDate(@NonNull Date date, Locale locale) {
        return this.createCalendarFromDate(date, locale).get(Calendar.YEAR);
    }

    private int getMonthFromDate(@NonNull Date date, Locale locale) {
        return this.createCalendarFromDate(date, locale).get(Calendar.MONTH);
    }

    private Calendar createCalendarFromDate(Date date, @Nullable Locale locale) {
        return DatetimePickerHelper.convertDateToCalendar(date, locale);
    }

    @NonNull
    private AndroidDatePickerMode getAndroidDatePickerMode(@NonNull PresentOptions options) {
        AndroidDatePickerMode androidDatePickerMode = options.getAndroidDatePickerMode();
        return androidDatePickerMode == null ? config.getAndroidDatePickerMode() : androidDatePickerMode;
    }

    @NonNull
    private AndroidTimePickerMode getAndroidTimePickerMode(@NonNull PresentOptions options) {
        AndroidTimePickerMode androidTimePickerMode = options.getAndroidTimePickerMode();
        return androidTimePickerMode == null ? config.getAndroidTimePickerMode() : androidTimePickerMode;
    }

    private int getTheme(
        @Nullable String unconvertedTheme,
        @Nullable AndroidDatePickerMode androidDatePickerMode,
        @Nullable AndroidTimePickerMode androidTimePickerMode
    ) {
        Theme theme = config.getTheme();
        Theme overrideConfig = DatetimePickerHelper.convertStringToTheme(unconvertedTheme);
        if (overrideConfig != null) {
            theme = overrideConfig;
        }
        if (androidDatePickerMode != AndroidDatePickerMode.SPINNER && androidTimePickerMode != AndroidTimePickerMode.SPINNER) {
            switch (theme) {
                case LIGHT:
                    return R.style.MaterialLightTheme;
                case DARK:
                    return R.style.MaterialDarkTheme;
                case AUTO: {
                    int nightModeFlags = plugin.getContext().getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                    switch (nightModeFlags) {
                        case Configuration.UI_MODE_NIGHT_YES:
                            return R.style.MaterialDarkTheme;
                        case Configuration.UI_MODE_NIGHT_NO:
                            return R.style.MaterialLightTheme;
                        case Configuration.UI_MODE_NIGHT_UNDEFINED:
                            return R.style.MaterialLightTheme;
                    }
                }
            }
        }
        if (androidDatePickerMode == AndroidDatePickerMode.SPINNER && androidTimePickerMode != AndroidTimePickerMode.SPINNER) {
            switch (theme) {
                case LIGHT:
                    return R.style.MaterialLightTheme_DatePickerStyleSpinner;
                case DARK:
                    return R.style.MaterialDarkTheme_DatePickerStyleSpinner;
                case AUTO: {
                    int nightModeFlags = plugin.getContext().getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                    switch (nightModeFlags) {
                        case Configuration.UI_MODE_NIGHT_YES:
                            return R.style.MaterialDarkTheme_DatePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_NO:
                            return R.style.MaterialLightTheme_DatePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_UNDEFINED:
                            return R.style.MaterialLightTheme_DatePickerStyleSpinner;
                    }
                }
            }
        }
        if (androidDatePickerMode != AndroidDatePickerMode.SPINNER && androidTimePickerMode == AndroidTimePickerMode.SPINNER) {
            switch (theme) {
                case LIGHT:
                    return R.style.MaterialLightTheme_TimePickerStyleSpinner;
                case DARK:
                    return R.style.MaterialDarkTheme_TimePickerStyleSpinner;
                case AUTO: {
                    int nightModeFlags = plugin.getContext().getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                    switch (nightModeFlags) {
                        case Configuration.UI_MODE_NIGHT_YES:
                            return R.style.MaterialDarkTheme_TimePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_NO:
                            return R.style.MaterialLightTheme_TimePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_UNDEFINED:
                            return R.style.MaterialLightTheme_TimePickerStyleSpinner;
                    }
                }
            }
        }
        if (androidDatePickerMode == AndroidDatePickerMode.SPINNER && androidTimePickerMode == AndroidTimePickerMode.SPINNER) {
            switch (theme) {
                case LIGHT:
                    return R.style.MaterialLightTheme_DateTimePickerStyleSpinner;
                case DARK:
                    return R.style.MaterialDarkTheme_DateTimePickerStyleSpinner;
                case AUTO: {
                    int nightModeFlags = plugin.getContext().getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK;
                    switch (nightModeFlags) {
                        case Configuration.UI_MODE_NIGHT_YES:
                            return R.style.MaterialDarkTheme_DateTimePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_NO:
                            return R.style.MaterialLightTheme_DateTimePickerStyleSpinner;
                        case Configuration.UI_MODE_NIGHT_UNDEFINED:
                            return R.style.MaterialLightTheme_DateTimePickerStyleSpinner;
                    }
                }
            }
        }
        return R.style.MaterialLightTheme;
    }

    private void updateLocaleConfiguration(@NonNull Locale locale) {
        Configuration config = new Configuration();
        config.locale = locale;
        plugin.getContext().getResources().updateConfiguration(config, plugin.getContext().getResources().getDisplayMetrics());
    }

    public void cancel() {
        if (activeDialog != null && activeDialog.isShowing()) {
            activeDialog.dismiss();
            activeDialog = null;
        }
    }
}
