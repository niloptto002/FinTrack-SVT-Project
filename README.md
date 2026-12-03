# FinTrack — Smart Expense Tracker (SVT Project)

A browser-based finance tracker built entirely with Java on the application side using Spring Boot, Thymeleaf, Spring Data JPA and H2. The UI is HTML/CSS rendered in the browser.

## Features
- Monthly income, expenses and balance summary
- Add and delete transactions
- Income/expense categories
- Transaction history
- Input and business-rule validation
- Responsive dashboard UI
- H2 file database (data persists locally)
- Automated unit, integration and web-layer tests

## Requirements
- JDK 21 or later
- Maven 3.9+
- Internet on first run to download Maven dependencies

## Run the web application
From this folder:
```bash
mvn spring-boot:run
```
Open: http://localhost:8080

## Run automated tests
```bash
mvn clean test
```
Test reports: `target/surefire-reports/`

## Open in IntelliJ IDEA
1. Extract the ZIP.
2. Open the extracted `FinTrack-SVT-Project` folder.
3. Choose `pom.xml` / Open as Maven project.
4. Set Project SDK to JDK 21 or newer.
5. Wait for Maven dependencies to load.
6. Run `FinTrackApplication.java`, or use the Maven `spring-boot:run` command.

## Project structure
```text
FinTrack-SVT-Project/
├── src/main/java/com/fintrack/
│   ├── FinTrackApplication.java
│   ├── controller/
│   ├── model/
│   ├── repository/
│   └── service/
├── src/main/resources/
│   ├── static/css/style.css
│   ├── templates/dashboard.html
│   └── application.properties
├── src/test/java/com/fintrack/
│   ├── service/TransactionServiceTest.java
│   ├── TransactionIntegrationTest.java
│   └── controller/DashboardControllerTest.java
├── docs/
│   ├── PROJECT_SPECIFICATION.md
│   ├── TEST_PLAN.md
│   ├── TEST_CASES.csv
│   └── BROWSER_CHECKLIST.md
└── pom.xml
```

## Testing coverage included
- JUnit 5 lifecycle and assertions
- Mockito `@Mock`, `@InjectMocks`, stubbing and `verify`
- `@ValueSource`, `@CsvSource`, `@MethodSource`
- Equivalence partitioning and boundary-value test data
- Exception/negative-path tests
- Unit, integration and MVC/web-layer tests
- Regression test execution via Maven

## Notes
This is an academic/demo application, not a production banking system. It does not include authentication, multi-user isolation, bank integrations or deployment hardening. The dashboard uses BDT as its display currency.
