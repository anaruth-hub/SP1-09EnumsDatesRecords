package level02.exercise06;

import java.time.LocalDateTime;
import java.util.List;

public class AgendDemo {
    private AgendDemo() {}

    public static void main(String[] args) {
        AgendDemo.run();
    }

    public static void run() {
        System.out.println("\n=== Level 2 / Ex06 (Agenda) ===");

        LocalDateTime now = LocalDateTime.now();

        List<CuteAppointment> agenda = List.of(
                new CuteAppointment("Coffee with future-me", now.plusHours(2)),
                new CuteAppointment("Study session", now.plusDays(1)),
                new CuteAppointment("Old meeting", now.minusDays(1))
        );

        AgendaService.upcoming(agenda, now).forEach(a ->
                System.out.println(a.when() + " -> " + a.title())
        );
    }
}
