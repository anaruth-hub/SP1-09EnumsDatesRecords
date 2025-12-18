package level03.exercise03;

public record ValidatedPerson(String name, int age){
    public ValidatedPerson {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }

        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
    }
}
