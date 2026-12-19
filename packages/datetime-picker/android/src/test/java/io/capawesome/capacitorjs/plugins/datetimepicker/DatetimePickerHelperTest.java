package io.capawesome.capacitorjs.plugins.datetimepicker;

import static org.junit.Assert.assertEquals;

import java.text.ParseException;
import java.util.Date;
import java.util.Locale;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class DatetimePickerHelperTest {

    private static final String FORMAT = "yyyy-MM-dd";

    private Locale originalDefaultLocale;

    @Before
    public void setUp() {
        originalDefaultLocale = Locale.getDefault();
        // Persian uses its own digits, so a value formatted with the device locale would not match.
        Locale.setDefault(Locale.forLanguageTag("fa-IR"));
    }

    @After
    public void tearDown() {
        Locale.setDefault(originalDefaultLocale);
    }

    @Test
    public void valueDoesNotDependOnTheDeviceLocale() throws ParseException {
        Date date = DatetimePickerHelper.convertStringToDate(FORMAT, "2026-10-09");
        assertEquals("2026-10-09", DatetimePickerHelper.convertDateToString(FORMAT, date));
    }
}
