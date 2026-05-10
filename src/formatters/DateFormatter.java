package formatters;

import enums.DatePatterns;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateFormatter {

    private final LocalDateTime localDateTime = LocalDateTime.now();

    private final String patternDMY = "dd/MM/yyyy";

    private final String patterDMYHM = this.patternDMY + " HH:mm";

    private final String patterDMYHMS = this.patterDMYHM + ":ss";

    private DateTimeFormatter formatter(String pattern) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                pattern
        );

        return formatter;
    }

    public String dateTimeFormatter(DatePatterns type) {

        String pattern;

        switch (type) {
            case DATA:
                pattern = this.patternDMY;
                break;

            case DATA_E_HORA:
                pattern = this.patterDMYHM;
                break;

            case DATA_HORA_E_SEGUNDOS:
                pattern = this.patterDMYHMS;
                break;

            default:
                pattern = this.patternDMY;
                break;
        }

        return this.localDateTime.format(
                this.formatter(
                        pattern
                )
        );
    }

}
