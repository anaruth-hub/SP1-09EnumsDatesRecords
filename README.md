# SP1-09 Enums, Dates & Records

**Description:** Java project (Maven) with exercises to practice **Enums**, **Java Time (Dates & Hours)**, and **Records** using clean, modern Java (Java 21).  
Project is structured by **levels** and **exercises**, designed to keep `main()` lightweight by delegating logic to small service/utility classes.

---

## 📌 Exercise statement

This repository covers three core Java topics:

- **Enums**: safer constants with controlled values, optional behavior (methods) and parsing from `String`.
- **Dates & Hours (java.time)**: robust date/time handling with `LocalDate`, `LocalTime`, `LocalDateTime`, `Period`, `Duration`, and formatting.
- **Records**: concise immutable data carriers with optional validation and custom methods.

---

## 🗂️ Project structure

```text
src/
 └─ main/
    └─ java/
       ├─ level01/
       │  ├─ exercise01/
       │  ├─ exercise02/
       │  ├─ exercise03/
       │  └─ exercise04/
       ├─ level02/
       │  ├─ exercise01/
       │  ├─ exercise02/
       │  ├─ exercise03/
       │  ├─ exercise04/
       │  ├─ exercise05/
       │  └─ exercise06/
       └─ level03/
          ├─ exercise01/
          ├─ exercise02/
          ├─ exercise03/
          ├─ exercise04/
          └─ exercise05/
resources/
test/
pom.xml
.gitignore
.gitattributes

✨ Features

Strong typing via enums instead of strings/ints.

Clear time operations using java.time (no legacy Date).

Immutable data models via records with:

auto equals/hashCode/toString

optional validation in compact constructors

Level-based organization for fast evaluation and navigation.

Console-focused examples (no UI).

🛠 Technologies

Java 21

Maven (pom.xml)

IntelliJ IDEA

Git + GitHub

🚀 Installation & Execution
1) Clone the repository
https://github.com/anaruth-hub/SP1-09EnumsDatesRecords.git

2) Run from IntelliJ (recommended)

Open the project root (folder with pom.xml).

Navigate to the exercise package you want to run (e.g. level01/exercise01).

Right click the class with main() → Run.

▶️ Exercises and how to execute them

Each folder levelXX/exerciseYY contains the classes for that exercise.
Typically there is a Main or *Demo class to execute the example.

✅ Level 1 — Enums

Exercise 01: Day enum + function that prints whether a day is weekday or weekend.
Run: level01.exercise01.Main

Exercise 02: PriorityLevel enum (LOW, MEDIUM, HIGH) + Task entity to show behavior changes by level.
Run: level01.exercise02.Main

Exercise 03: Add methods inside the enum (e.g. getColor() for each priority).
Run: level01.exercise03.Main

Exercise 04: Convert String to enum via valueOf() + error handling for invalid values.
Run: level01.exercise04.Main

✅ Level 2 — Dates & Hours (java.time)

Exercise 01: Print current date/time using LocalDate, LocalTime, LocalDateTime.
Run: level02.exercise01.Main

Exercise 02: Compute differences using Period and Duration.
Run: level02.exercise02.Main

Exercise 03: Add/subtract days, months, hours.
Run: level02.exercise03.Main

Exercise 04: Format dates using DateTimeFormatter (multiple formats).
Run: level02.exercise04.Main

Exercise 05: Function that checks if a given date is before today.
Run: level02.exercise05.Main

Exercise 06: Simple agenda of appointments using LocalDateTime and show upcoming events.
Run: level02.exercise06.Main

✅ Level 3 — Records

Exercise 01: Create and instantiate record Person(String name, int age).
Run: level03.exercise01.Main

Exercise 02: Add custom methods inside a record.
Run: level03.exercise02.Main

Exercise 03: Add validation in the record constructor (e.g., age can’t be negative).
Run: level03.exercise03.Main

Exercise 04: Create a list of Person and filter using lambdas/streams (e.g., adults only).
Run: level03.exercise04.Main

Exercise 05: Compare record vs traditional class (readability, immutability, boilerplate).
Run: level03.exercise05.Main

🧪 Tests

This repository is focused on practice exercises and may not include automated tests yet.

If tests are added later:

IntelliJ: right click /test → Run tests

Maven: mvn test (if Maven is available in PATH)

📸 Demo

Console project — output is printed in the Run console.

🧩 Design notes and technical decisions

Enums are used to avoid invalid states and provide clean branching (switch) and behavior (enum methods).

java.time types are preferred over legacy Date because they are immutable, safer, and clearer.

Records reduce boilerplate for data models and encourage immutability.

main() is kept small; heavy logic is moved to:

small service classes (e.g. *Service)

small demo classes per exercise to showcase behavior

📄 License

Educational repository for bootcamp practice.
