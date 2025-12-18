package level02.exercise05;

import java.time.LocalDate;

public final  class IsBeforeTodayDemo {
    private IsBeforeTodayDemo() {}
    public static void main(String[] args) {
        IsBeforeTodayDemo.run();
    }

    public static void run() {
        System.out.println("\n=== Level 2 / Ex05 (Is before today) ===");

        LocalDate yesterday = LocalDate.now().minusDays(1);
        System.out.println(yesterday + " is before today? " + DateCheckService.isBeforeToday(yesterday));
    }
}



