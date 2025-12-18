package level03.exercise03;

public class RecodValidationDemo {
    private RecodValidationDemo() {}

    public static void main(String[] args) {
        RecodValidationDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 3 / Ex03 (Record validation) ===");

        try {
            System.out.println(new ValidatedPerson("Mimi", 10));
            System.out.println(new ValidatedPerson("Oops", -1));
        } catch (IllegalArgumentException ex) {
            System.out.println("Validation error: " + ex.getMessage());
        }
    }
}
