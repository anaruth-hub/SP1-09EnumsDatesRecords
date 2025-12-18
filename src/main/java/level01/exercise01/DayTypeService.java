package level01.exercise01;

import java.util.EnumSet;

public final class DayTypeService {
    private static final EnumSet<Day> WEEKEND = EnumSet.of(Day.SATURDAY, Day.SUNDAY);

    private DayTypeService() {}

    public static boolean isWeekend(Day day) {
        return WEEKEND.contains(day);

    }

    public static String describe(Day day) {
    return isWeekend(day) ? day + " is weekend. " :  day + " is a workday. ";
    }
}
