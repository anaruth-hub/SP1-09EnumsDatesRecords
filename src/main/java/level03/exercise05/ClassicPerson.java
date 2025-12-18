package level03.exercise05;

import java.util.Objects;

public final class ClassicPerson {
    private final String name;
    private final int age;

    public ClassicPerson(String name, int age) {
        this.name = Objects.requireNonNull(name);
        this.age = age;
    }

    public String name() { return name; }
    public int age() { return age; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ClassicPerson other)) return false;
        return age == other.age && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "ClassicPerson{name='%s', age=%d}".formatted(name, age);
    }
}
