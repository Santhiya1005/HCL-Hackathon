# Code Quality and Defect Summary

## Tests
- JUnit 5 tests cover grade calculation.
- Parameterized tests cover marks 0, 49, 50, 74, 75 and 100.
- Mockito verifies repository save behavior.
- MockMvc integration test checks student creation and retrieval.

## Defect Review

| Severity | Finding | Action |
|---|---|---|
| High | Marks outside 0–100 could produce invalid grades | Added input range validation |
| Medium | Repository behavior was not previously tested | Added Mockito test |
| Medium | REST endpoint behavior needed verification | Added MockMvc test |
| Low | Boundary values may be missed by normal tests | Added parameterized tests |

## Coverage Report
JaCoCo measures which lines, branches and methods were executed by tests.

It does not prove that:
- All possible inputs are correct.
- Every business requirement is satisfied.
- There are no bugs.
- Tests contain good assertions.

## Code Quality Scan
No dedicated static-analysis scanner is configured in this project. The findings above are from a manual code review, not an automated scan.
