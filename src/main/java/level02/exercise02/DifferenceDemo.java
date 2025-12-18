package level02.exercise02;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

public class DifferenceDemo {
    public static void main(String[] args) {
        DifferenceDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 2 / Ex02 (Period & Duration) ===");
        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = LocalDate.of(2025, 12, 31);
        Period period = Period.between(startDate, endDate);
        System.out.println("Period: " + period);

        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = startTime.plusHours(5).plusMinutes(30);
        Duration duration = Duration.between(startTime, endTime);
        System.out.println("Duration: " + duration.toMinutes() + " minutes");
    }
}
