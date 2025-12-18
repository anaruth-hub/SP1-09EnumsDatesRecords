package level02.exercise01;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public final class NowDemo {
    private NowDemo() {}

    public static void main(String[] args) {
        NowDemo.run();
    }
    public static void run() {
        System.out.println("\n=== Level 2 / Ex01 (Now) ===");
        System.out.println("LocalDate: " + LocalDate.now());
        System.out.println("LocalTime: " + LocalTime.now());
        System.out.println("LocalDateTime: " + LocalDateTime.now());
    }
}
