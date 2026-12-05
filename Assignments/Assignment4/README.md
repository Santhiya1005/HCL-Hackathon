# Maven Java Project – Assignments

## Task 1 – Create a Maven Java Project

**Problem:** Create a Maven project using the standard directory structure.

**Implementation:**
- Created `pom.xml`.
- Organized source files under `src/main/java`.
- Organized test files under `src/test/java`.

---

## Task 2 – Add an External Dependency

**Dependency:** JUnit Jupiter 5.11.4

**Purpose:** Used for writing and executing automated unit tests.

**Implementation:** Added the JUnit dependency in `pom.xml` and created test cases using `@Test`, `assertEquals()` and `assertThrows()`.


## Task 3 – Execute Maven Build Phases

**Commands:**
```bash
mvn compile
mvn test
mvn package
```

**Result:** All four test cases passed and the JAR file was generated successfully.


PS C:\Users\Santhiya\MavenDebuggingAssignment>
---

## Task 4 – Debugging Using Breakpoints

**Problem:** Identify and correct a logical defect using debugging.

**Defect:** Used `amount > 100` instead of `amount >= 100`.

**Correction:** Changed the condition to `amount >= 100`.

**Result:** A purchase of 100 now correctly receives a 10% discount.

Process finished with exit code 0
---

## Task 5 – Stack Trace Analysis

**Exception:** `NullPointerException`

**Cause:** Attempting to call `length()` on a null String variable.

**Correction:** Added null validation before accessing the variable.


## Conclusion

Successfully completed all five assignments and learned Maven project management, dependency handling, build lifecycle, debugging, and stack trace analysis.
