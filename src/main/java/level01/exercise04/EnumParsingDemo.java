package level01.exercise04;

import level01.exercise02.PriorityLevel;

public class EnumParsingDemo {
    private EnumParsingDemo() {}

    public static void main(String[] args) {
      EnumParsingDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 1 / Ex04 (valueOf - error handling) ===");

        System.out.println(SafeEnumParser.parseEnum(PriorityLevel.class, "high"));
        System.out.println(SafeEnumParser.parseEnum(PriorityLevel.class, "super-high"));

    }
}
