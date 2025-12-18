package level03.exercise04;

import level03.exercise03.RecodValidationDemo;

import java.util.List;

public final class RecordStreamsDemo {
    private RecordStreamsDemo() {}

    public record Person(String name, int age) {}

    public static void main(String[] args) {
        RecordStreamsDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 3 / Ex04 (Records + Streams) ===");

        List<Person> people = List.of(
                new Person("Ari", 27),
                new Person("Bo", 16),
                new Person("Coco", 18)
        );

        people.stream()
                .filter(p -> p.age() >= 18)
                .forEach(p -> System.out.println("Adult: " + p));
    }
}
