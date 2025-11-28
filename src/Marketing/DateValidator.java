package Marketing;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateValidator {
    public static boolean isValidDate(String dateStr, String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        try {
            Date d = sdf.parse(dateStr);
            return sdf.format(d).equals(dateStr);
        } catch (ParseException e) {
            return false;
        }
    }
}

