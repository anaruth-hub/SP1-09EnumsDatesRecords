package level03.exercise02;

public record SweetPerson(String name, int age) {
    public boolean isAdult() {
        return age >= 18;

    }

    public SweetPerson birthday() {
        return new SweetPerson(name, age + 1);
    }
}
