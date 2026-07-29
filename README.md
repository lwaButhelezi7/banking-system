# Banking System

A console-based banking system built in Java, backed by a real MySQL database. Supports account deposits, withdrawals, transfers between accounts, and full transaction history — with proper validation and custom exception handling throughout.

## Features

- Deposit, withdraw, and transfer funds between accounts
- Full transaction history with timestamps, persisted to the database
- Custom exceptions for insufficient funds, invalid accounts, and invalid amounts
- Money handled with `BigDecimal` throughout (never `double`) to avoid floating-point rounding errors on currency
- Layered architecture: model → DAO (persistence) → service (business logic) → CLI
- Unit tested with JUnit 5

## Tech stack

- Java 17
- JDBC with PostgreSQL (hosted on [Supabase](https://supabase.com))
- Maven
- JUnit 5

## Project structure

```
banking-system/
├── src/main/java/com/lwandiso/banking/
│   ├── model/        # Account, Customer, Transaction, enums
│   ├── exception/     # Custom checked exceptions
│   ├── dao/           # Database access (JDBC)
│   ├── service/        # Business logic (BankService)
│   └── Main.java       # CLI entry point
├── src/test/java/...   # JUnit tests
├── sql/schema.sql       # Database schema + seed data
└── pom.xml
```

## Setup

1. Create a free project at [supabase.com](https://supabase.com) (or reuse an existing one).
2. Open the Supabase SQL Editor for your project and run the contents of `sql/schema.sql`.
3. Get your JDBC connection string from Project Settings -> Database -> Connection string -> JDBC, and set it as environment variables (never commit real credentials):
   ```
   export BANKING_DB_URL=jdbc:postgresql://<your-project-ref>.supabase.co:5432/postgres
   export BANKING_DB_USER=postgres
   export BANKING_DB_PASSWORD=yourpassword
   ```
4. Build and run:
   ```
   mvn clean package
   java -jar target/banking-system-1.0.0.jar
   ```

## Running tests

```
mvn test
```

## Design decisions

- **Layered architecture**: models know nothing about SQL, DAOs know nothing about business rules, and the service layer ties them together. This keeps each class small and independently testable — `AccountTest` covers all the money-math logic without touching a database.
- **Checked exceptions** (`InsufficientFundsException`, `InvalidAccountException`, `InvalidAmountException`) instead of return codes or unchecked exceptions, so the compiler forces every caller to actually handle failure cases rather than silently ignoring them.
- **`BigDecimal` over `double`** for all monetary values, since floating-point binary representation can't exactly represent most decimal fractions — a well-known source of subtle bugs in financial software.

## Possible extensions

- Interest calculation for savings accounts
- Multi-currency support
- A JavaFX or web front end in place of the CLI
- Authentication/PIN protection per account

## License

MIT
