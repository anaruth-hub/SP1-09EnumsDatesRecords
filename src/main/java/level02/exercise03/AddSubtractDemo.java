package level02.exercise03;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class AddSubtractDemo {

    public static void main(String[] args) {
        AddSubtractDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 2 / Ex03 (Add/Subtract) ===");

        LocalDate today = LocalDate.now();
        System.out.println("Today: " + today);
        System.out.println("Plus 10 days: " + today.plusDays(10));
        System.out.println("Minus 2 months: " + today.minusMonths(2));

        LocalDateTime now = LocalDateTime.now();
        System.out.println("Now: " + now);
        System.out.println("Plus 3 hours: " + now.plusHours(3));
    }
}
