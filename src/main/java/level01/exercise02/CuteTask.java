package level01.exercise02;

import java.util.Objects;

public final class CuteTask {
    private final String title;
    private final PriorityLevel level;

    public CuteTask(String title, PriorityLevel level) {
        this.title = Objects.requireNonNull(title, "title must not be null");
        this.level = Objects.requireNonNull(level, "level must not be null");

    }

    public String title() {
        return title;

    }

    public PriorityLevel level() {
        return level;

    }
}
