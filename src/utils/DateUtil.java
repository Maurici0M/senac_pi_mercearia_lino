package utils;

import enums.DatePatterns;
import formatters.DateFormatter;

public class DateUtil {

    private final DateFormatter formatter = new DateFormatter();

    public String actualDate(DatePatterns type) {

        return formatter.dateTimeFormatter(type);
    }
}
