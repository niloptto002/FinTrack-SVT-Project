# FinTrack — Software Verification & Testing Plan

## 1. Scope and strategy
Testing follows an incremental strategy: unit tests first, then integration tests, then web/system-facing checks. The strategy prioritizes financial calculations, validation, date boundaries and module interactions because errors here can cause incorrect financial summaries.

## 2. Test levels
| Level | Scope | Tools |
|---|---|---|
| Unit | TransactionService business rules | JUnit 5, Mockito |
| Integration | Service/repository persistence and query interaction | Spring Boot Test, H2 |
| Web layer | HTTP route, controller, model and view | MockMvc |
| System/manual | Browser workflows and responsive layout | Browser checklist |

## 3. Techniques from the course PDF
- Black-box testing: verify input/output behavior without depending on internal implementation.
- White-box testing: exercise service branches, exception paths and validation logic.
- Equivalence Partitioning: valid positive amounts vs zero/negative amounts.
- Boundary Value Analysis: 0.01, 0.00 and negative amount; yesterday, today and tomorrow for date validation.
- Decision-table thinking: valid transaction requires all mandatory conditions; any missing/invalid condition rejects it.
- Basis-path/branch-oriented testing: exercise valid path, invalid amount, missing date, missing type, missing record and successful delete.
- Negative testing: blank/missing or invalid values must not be persisted.
- Regression testing: rerun the automated suite after changes.

## 4. Test case format and selected cases
| ID | Purpose | Preconditions | Input | Expected result |
|---|---|---|---|---|
| FT-01 | Add valid expense | App running | 120.00, EXPENSE, today | Saved |
| FT-02 | Reject zero amount | App running | 0.00 | Validation failure |
| FT-03 | Reject negative amount | App running | -10.00 | Validation failure |
| FT-04 | Minimum valid amount | App running | 0.01 | Accepted by business validation |
| FT-05 | Reject future date | App running | Tomorrow | Validation failure |
| FT-06 | Accept today | App running | Today | Accepted |
| FT-07 | Reject missing date | App running | null date | Validation failure |
| FT-08 | Reject missing type | App running | null type | Validation failure |
| FT-09 | Update existing record | Record ID exists | New description/amount | Updated |
| FT-10 | Update missing record | ID does not exist | Unknown ID | Exception |
| FT-11 | Delete existing record | Record ID exists | Existing ID | Deleted |
| FT-12 | Delete missing record | ID does not exist | Unknown ID | Exception |
| FT-13 | Persist and retrieve | Test database available | Valid transaction | Same data retrieved |
| FT-14 | Dashboard endpoint | Web context available | GET / | HTTP 200 and dashboard view |

## 5. Test execution
Run:
```bash
mvn clean test
```
The Maven Surefire report is generated under `target/surefire-reports/`.

## 6. Entry criteria
- Java 21+ and Maven installed.
- Dependencies can be downloaded.
- Source compiles successfully.

## 7. Exit criteria
- All automated tests pass.
- No open critical or major defects.
- Browser checklist completed.
- Regression suite passes after the final code change.

## 8. Risk matrix
| Risk | Impact | Priority | Mitigation |
|---|---|---|---|
| Incorrect balance calculation | High | High | Unit + integration tests |
| Invalid amount accepted | High | High | EP + BVA + negative tests |
| Date boundary defect | Medium | High | Date boundary parameterized tests |
| Repository query mismatch | Medium | Medium | H2 integration tests |
| Responsive UI issue | Low | Medium | Manual browser checks |
