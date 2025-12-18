package level03.exercise02;

public class RecordMethodDemo {
    private RecordMethodDemo() {}

    public static void main(String[] args) {
        RecordMethodDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 3 / Ex02 (Record methods) ===");

        SweetPerson lily = new SweetPerson("Lily", 17);
        System.out.println("Is adult? " + lily.isAdult());
        System.out.println("After birthday: " + lily.birthday());

    }
}
