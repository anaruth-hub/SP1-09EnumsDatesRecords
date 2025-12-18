package level02.exercise04;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class FormatterDemo {
    private FormatterDemo() {}

    public static void main(String[] args) {
        FormatterDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 2 / Ex04 (Formatting) ===");

        LocalDateTime now = LocalDateTime.now();

        DateTimeFormatter cuteFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        DateTimeFormatter isoFormat = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        System.out.println("Cute format: " + now.format(cuteFormat));
        System.out.println("ISO format: " + now.format(isoFormat));
    }
}
