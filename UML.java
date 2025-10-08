# Person — Problems: UML and Code

This document contains:

1. UML class diagram (PlantUML + ASCII sketch)
2. Java implementation (classes, enum, and a short demo `main`)

---

## 1) UML (PlantUML)

```plantuml
@startuml
skinparam classAttributeIconSize 0

enum ProblemType {
  SPIRITUAL
  EDUCATION
  BUSINESS
  TECHNICAL
}

class Problem {
  - id: String
  - name: String
  - type: ProblemType
  - solved: boolean
  + Problem(name: String, type: ProblemType)
  + solve(): void
  + isSolved(): boolean
}

class Person {
  - name: String
  - problems: List<Problem>
  + Person(name: String)
  + createProblem(name: String, type: ProblemType): Problem
  + addProblem(p: Problem): void
  + solveProblem(id: String): boolean
  + recountUnsolved(): List<Problem>
}

Person "1" -- "*" Problem : has >

@enduml
```

### ASCII sketch

```
+---------------+            1      *       +----------------+
|    Person     |----------------------------|    Problem     |
+---------------+                           +----------------+
| - name        |                           | - id           |
| - problems[]  |                           | - name         |
+---------------+                           | - type         |
| +createProblem()|                          | - solved       |
| +addProblem()  |                          +----------------+
| +solveProblem()|                          | +solve()       |
| +recountUnsolved()|                       | +isSolved()    |
+---------------+                           +----------------+
```

---

## 2) Java implementation

```java
import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

enum ProblemType {
    SPIRITUAL, EDUCATION, BUSINESS, TECHNICAL
}

class Problem {
    private final String id;
    private final String name;
    private final ProblemType type;
    private boolean solved;

    public Problem(String name, ProblemType type) {
        this.id = UUID.randomUUID().toString();
        this.name = Objects.requireNonNull(name, "name");
        this.type = Objects.requireNonNull(type, "type");
        this.solved = false;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public ProblemType getType() { return type; }
    public boolean isSolved() { return solved; }

    public void solve() { this.solved = true; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", id, name, type, solved ? "SOLVED" : "UNSOLVED");
    }
}

class Person {
    private final String name;
    private final List<Problem> problems = new ArrayList<>();

    public Person(String name) {
        this.name = Objects.requireNonNull(name);
    }

    // create + add a problem using only name and type
    public Problem createProblem(String name, ProblemType type) {
        Problem p = new Problem(name, type);
        problems.add(p);
        return p;
    }

    public void addProblem(Problem p) {
        if (p != null) problems.add(p);
    }

    // returns true if solved a problem with matching id
    public boolean solveProblem(String id) {
        for (Problem p : problems) {
            if (p.getId().equals(id) && !p.isSolved()) {
                p.solve();
                return true;
            }
        }
        return false;
    }

    // recount (return) unsolved problems
    public List<Problem> recountUnsolved() {
        return problems.stream()
            .filter(p -> !p.isSolved())
            .collect(Collectors.toList());
    }

    public List<Problem> getAllProblems() { return Collections.unmodifiableList(problems); }
}

// Demo
public class Main {
    public static void main(String[] args) {
        Person alice = new Person("Alice");

        Problem p1 = alice.createProblem("Find spiritual mentor", ProblemType.SPIRITUAL);
        Problem p2 = alice.createProblem("Finish course", ProblemType.EDUCATION);
        Problem p3 = alice.createProblem("Start side business", ProblemType.BUSINESS);

        System.out.println("All problems:");
        alice.getAllProblems().forEach(System.out::println);

        // Solve one
        alice.solveProblem(p2.getId());

        System.out.println("\nUnsolved problems recounted:");
        alice.recountUnsolved().forEach(System.out::println);
    }
}
```

---

If you want:

* A Python version
* A runnable Maven/Gradle project skeleton
* A PlantUML rendered PNG or SVG

Tell me which and I'll add it.
