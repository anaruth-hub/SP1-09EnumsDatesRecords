package level03.exercise01;

public class RecordPersonDemo {
    private RecordPersonDemo() {}
    public static void main(String[] args){
        RecordPersonDemo.run();

    }

    public static void run() {
        System.out.println("\n=== Level 3 / Ex01 (Record Person) ===");
        Person person = new Person("Sunny", 27);
        System.out.println(person);
    }
}
