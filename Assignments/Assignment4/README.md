# Maven Java Project – Assignments

## Task 1 – Create a Maven Java Project

**Problem:** Create a Maven project using the standard directory structure.

**Implementation:**
- Created `pom.xml`.
- Organized source files under `src/main/java`.
- Organized test files under `src/test/java`.

**Screenshot:**

<img width="1672" height="941" alt="image" src="https://github.com/user-attachments/assets/56e663f1-0366-43c6-874d-397426079036" />

---

## Task 2 – Add an External Dependency

**Dependency:** JUnit Jupiter 5.11.4

**Purpose:** Used for writing and executing automated unit tests.

**Implementation:** Added the JUnit dependency in `pom.xml` and created test cases using `@Test`, `assertEquals()` and `assertThrows()`.

**Screenshot:**

<img width="1672" height="941" alt="image" src="https://github.com/user-attachments/assets/4c5b12c4-6493-4eb0-a694-50b9cd23fe0e" />

---

## Task 3 – Execute Maven Build Phases

**Commands:**
```bash
mvn compile
mvn test
mvn package
```

**Result:** All four test cases passed and the JAR file was generated successfully.

**Screenshot:**

PS C:\Users\Santhiya\MavenDebuggingAssignment> mvn clean compile test package

[INFO] Scanning for projects...
[INFO]
[INFO] --------< com.assignment:maven-debugging-assignment >--------
[INFO] Building maven-debugging-assignment 1.0-SNAPSHOT
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]-----------------------

[INFO]
[INFO] --- maven-clean-plugin:3.2.0:clean ---
[INFO] Deleting target

[INFO]
[INFO] --- maven-resources-plugin:resources ---
[INFO] Copying resources

[INFO]
[INFO] --- maven-compiler-plugin:compile ---
[INFO] Compiling 2 source files
[INFO] BUILD SUCCESS

[INFO]
[INFO] --- maven-resources-plugin:testResources ---
[INFO] skip non existing resourceDirectory

[INFO]
[INFO] --- maven-compiler-plugin:testCompile ---
[INFO] Compiling 1 source file

[INFO]
[INFO] --- maven-surefire-plugin:test ---
[INFO] Running com.assignment.DiscountCalculatorTest

[INFO] Tests run: 4, Failures: 0, Errors: 0, Skipped: 0

[INFO]
[INFO] --- maven-jar-plugin:jar ---
[INFO] Building jar:
[INFO] target/maven-debugging-assignment-1.0-SNAPSHOT.jar

[INFO] ---------------------------------------
[INFO] BUILD SUCCESS
[INFO] ---------------------------------------
[INFO] Total time:  5.839 s
[INFO] Finished at: 2026-12-05T14:30:00+05:30

PS C:\Users\Santhiya\MavenDebuggingAssignment>
---

## Task 4 – Debugging Using Breakpoints

**Problem:** Identify and correct a logical defect using debugging.

**Defect:** Used `amount > 100` instead of `amount >= 100`.

**Correction:** Changed the condition to `amount >= 100`.

**Result:** A purchase of 100 now correctly receives a 10% discount.

**output:**
before debuging
PS C:\Users\Santhiya\MavenDebuggingAssignment> mvn exec:java

Input Amount: 100.0
Discount: 0.0
Final Amount: 100.0

Process finished with exit code 0

after debugging
PS C:\Users\Santhiya\MavenDebuggingAssignment> mvn exec:java

Input Amount: 100.0
Discount: 10.0
Final Amount: 90.0

Process finished with exit code 0
---

## Task 5 – Stack Trace Analysis

**Exception:** `NullPointerException`

**Cause:** Attempting to call `length()` on a null String variable.

**Correction:** Added null validation before accessing the variable.

**Screenshot:**

<img width="1672" height="941" alt="image" src="https://github.com/user-attachments/assets/7e1859a9-0fc3-4479-9520-13e80a7889a0" />

---

## Conclusion

Successfully completed all five assignments and learned Maven project management, dependency handling, build lifecycle, debugging, and stack trace analysis.
