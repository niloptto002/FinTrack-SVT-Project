# FinTrack — Project Specification

## 1. Purpose
FinTrack is a browser-based personal finance tracker. It helps a user record income and expenses and understand monthly cash flow.

## 2. Functional requirements
- FR-01: The system shall record a transaction description, amount, type, category and date.
- FR-02: The system shall reject blank descriptions, missing fields and non-positive amounts.
- FR-03: The system shall reject future-dated transactions.
- FR-04: The dashboard shall calculate monthly income, monthly expenses and balance.
- FR-05: The system shall list transactions newest first.
- FR-06: The system shall allow a user to delete an existing transaction.
- FR-07: The system shall show a useful success or error message.

## 3. Non-functional requirements
- NFR-01: The web interface shall be responsive on desktop and mobile.
- NFR-02: Monetary values shall use BigDecimal to avoid floating-point rounding errors.
- NFR-03: The application shall validate inputs on the server.
- NFR-04: The application shall separate controller, service, repository and model layers.
- NFR-05: The application shall provide automated tests.

## 4. Business rules
- Amount must be greater than zero.
- Amount supports up to two decimal places.
- Date cannot be in the future.
- A transaction must have a type: INCOME or EXPENSE.
- Monthly balance = monthly income − monthly expenses.
