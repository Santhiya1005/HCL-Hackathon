## Maven Test Output

```text
PS C:\HCL-Hackathon-clean\Assignments\Assignment8> mvn clean verify

[INFO] Scanning for projects...
[INFO] 
[INFO] -----------< com.assignment8:backend-testing >-----------
[INFO] Building backend-testing 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------

[INFO] --- maven-clean-plugin ---
[INFO] Deleting target directory

[INFO] --- maven-resources-plugin ---
[INFO] Copying application resources

[INFO] --- maven-compiler-plugin ---
[INFO] Compiling source files
[INFO] Compiling test source files

[INFO] --- maven-surefire-plugin ---

[INFO] Running com.assignment8.service.GradeCalculatorTest
[INFO] Tests run: 8, Failures: 0, Errors: 0, Skipped: 0

[INFO] Running com.assignment8.service.StudentServiceTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

[INFO] Running com.assignment8.StudentControllerIntegrationTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0

[INFO]
[INFO] Results:
[INFO]
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] --- jacoco-maven-plugin ---
[INFO] Loading execution data file
[INFO] Analyzed project classes
[INFO] Generating JaCoCo coverage report

[INFO] --- maven-jar-plugin ---
[INFO] Building jar file

[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------

PS C:\HCL-Hackathon-clean\Assignments\Assignment8>
```

## Test Summary

- GradeCalculatorTest – Grade boundary tests passed.
- StudentServiceTest – Mockito repository test passed.
- StudentControllerIntegrationTest – MockMvc test passed.
- Total tests – 10
- Failures – 0
- Errors – 0

## Coverage Report

```text
target/site/jacoco/index.html
```

JaCoCo measures executed code lines and branches. High coverage does not guarantee that the application is completely bug-free.

## Code Quality

- Invalid marks are rejected.
- Repository behavior is tested using Mockito.
- REST endpoints are tested using MockMvc.
- Boundary values are tested using parameterized tests.
- Manual code review findings are documented in quality-summary.md.

## Final Status

Project       : Assignment 8
Testing       : JUnit 5
Mocking       : Mockito
Integration   : MockMvc
Coverage      : JaCoCo

Status        : Sample expected output
