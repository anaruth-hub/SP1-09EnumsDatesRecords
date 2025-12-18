package level01.exercise01;

public final class DayDemo {
    public static void main(String[] args) {
        DayDemo.run();
    }
    public static void run() {
        System.out.println("\n=== Level 1 / Es01 (Day enum) ===");
        System.out.println(DayTypeService.describe(Day.MONDAY));
        System.out.println(DayTypeService.describe(Day.SATURDAY));


    }
}
