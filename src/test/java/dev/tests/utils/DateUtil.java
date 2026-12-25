package dev.tests.utils;

import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateUtil {
    public static final DateTimeFormatter REGISTRATION_DATE_FORMAT =
            DateTimeFormatter.ofPattern("EEE MMM dd yyyy", Locale.ENGLISH);
}
