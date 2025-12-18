package level02.exercise05;

import java.time.LocalDate;

public final class DateCheckService {
    private DateCheckService() {}


    public static boolean isBeforeToday(LocalDate date) {
        return date.isBefore(LocalDate.now());
    }
}
