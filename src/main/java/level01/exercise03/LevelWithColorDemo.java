package level01.exercise03;

public final class LevelWithColorDemo {
    private LevelWithColorDemo() {}

    public static void main(String[] args){
        LevelWithColorDemo.run();
    }

    public static void run() {
        System.out.println("\n=== Level 1 / (Enum method getColo) ===");

        for (ColorfullLevel level : ColorfullLevel.values()) {
            System.out.println(level + " -> " + level.getColor());
        }
    }
}
