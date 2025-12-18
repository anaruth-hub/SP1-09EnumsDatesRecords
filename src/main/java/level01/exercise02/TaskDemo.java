package level01.exercise02;

public final class TaskDemo {
    private TaskDemo() {}
    public static void main(String[] args) {
        TaskDemo.run();

    }
    private static void run(){
        System.out.println("\n=== Level 1 /  Ex02 (Task + Level) ===");

        CuteTask cozyTask = new CuteTask("Tidy the desk", PriorityLevel.LOW);
        CuteTask braveTask = new CuteTask("Submit the sprint", PriorityLevel.HIGH);

        System.out.println(cozyTask.title() + " -> " + TaskBehaviorService.suggestedAction(cozyTask));
        System.out.println(braveTask.title() + " -> " + TaskBehaviorService.suggestedAction(braveTask));

    }
}
