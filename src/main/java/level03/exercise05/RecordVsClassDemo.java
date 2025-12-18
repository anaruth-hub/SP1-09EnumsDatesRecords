package level03.exercise05;

import level03.exercise04.RecordStreamsDemo;

public final class RecordVsClassDemo {
    private RecordVsClassDemo() {}

    public static void main(String[] args) {
        RecordVsClassDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 3 / Ex05 (Record vs Class) ===");

        ClassicPerson classic = new ClassicPerson("Nina", 22);
        TinyRecordPerson record = new TinyRecordPerson("Nina", 22);

        System.out.println("Classic: " + classic);
        System.out.println("Record : " + record);
    }
}
