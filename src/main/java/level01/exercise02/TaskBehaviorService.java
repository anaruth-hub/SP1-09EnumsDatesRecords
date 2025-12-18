package level01.exercise02;

public final class TaskBehaviorService {
    private TaskBehaviorService() {}

    public static String suggestedAction(CuteTask task) {
        return switch (task.level()) {
            case LOW -> "Take it easy: schedule it for later.";
            case MEDIUM -> "Plan it today: give it a time slot.";
            case HIGH -> "Do it now: high priority!";
        };
    }
}
