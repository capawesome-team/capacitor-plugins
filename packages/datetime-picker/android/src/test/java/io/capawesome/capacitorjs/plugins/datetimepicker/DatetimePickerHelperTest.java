package io.capawesome.capacitorjs.plugins.datetimepicker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * The Android implementation used to format/parse with the device locale while
 * the dialog was styled with the requested one: on a device whose locale uses a
 * non-Gregorian calendar or non-Latin digits the returned value did not match
 * the yyyy-MM-dd contract (or was a different year). These tests pin the value
 * contract to the requested locale and make the device locale irrelevant.
 */
public class DatetimePickerHelperTest {

    private static final String FORMAT = "yyyy-MM-dd";

    private Locale originalDefault;

    @Before
    public void setUp() {
        originalDefault = Locale.getDefault();
    }

    @After
    public void tearDown() {
        Locale.setDefault(originalDefault);
    }

    private Date fixedDate() {
        Calendar calendar = Calendar.getInstance(Locale.US);
        calendar.clear();
        calendar.set(2026, Calendar.OCTOBER, 9);
        return calendar.getTime();
    }

    @Test
    public void convertDateToStringUsesTheGivenLocale() {
        Locale.setDefault(Locale.forLanguageTag("ar-EG"));
        assertEquals("2026-10-09", DatetimePickerHelper.convertDateToString(FORMAT, fixedDate(), Locale.US));
    }

    @Test
    public void convertStringToDateUsesTheGivenLocale() throws ParseException {
        Locale.setDefault(Locale.forLanguageTag("ar-EG"));
        Date parsed = DatetimePickerHelper.convertStringToDate(FORMAT, "2026-10-09", Locale.US);
        assertEquals("2026-10-09", DatetimePickerHelper.convertDateToString(FORMAT, parsed, Locale.US));
    }

    @Test
    public void convertDateToCalendarUsesTheGivenLocale() {
        //Thai defaults to the Buddhist calendar: the year must stay Gregorian
        Locale.setDefault(Locale.forLanguageTag("th-TH"));
        Calendar calendar = DatetimePickerHelper.convertDateToCalendar(fixedDate(), Locale.US);
        assertEquals(2026, calendar.get(Calendar.YEAR));
        assertEquals(Calendar.OCTOBER, calendar.get(Calendar.MONTH));
        assertEquals(9, calendar.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void outputStaysAsciiWhateverTheDeviceLocale() {
        Locale.setDefault(Locale.forLanguageTag("fa-IR"));
        String value = DatetimePickerHelper.convertDateToString(FORMAT, fixedDate(), Locale.US);
        assertTrue(value.matches("\\d{4}-\\d{2}-\\d{2}"));
    }
}
