# Loan Management & Eligibility Evaluation System

A Java web application where customers check loan eligibility, apply for loans and pay EMIs, and an admin approves or rejects applications. Built with **Servlets, JSP, JDBC and MySQL** using an **MVC** structure.

## Tech stack

| Area | Technology |
|------|------------|
| Language | Java 21 |
| Web | Java Servlets (javax.servlet, Tomcat 9), JSP |
| Database | MySQL, JDBC with `PreparedStatement` |
| Architecture | MVC: controller, service, DAO, model layers |
| Server | Apache Tomcat 9 |

## Features

**Customer**
- Register and log in
- Eligibility check based on age, salary and credit score, with the reason shown when not eligible
- Apply for a Home, Personal, Car or Education loan
- Track application status (PENDING / APPROVED / REJECTED)
- Pay EMIs and view payment history

**Admin**
- Separate admin login and dashboard
- See pending applications with applicant details
- Approve or reject applications. On approval, a loan account is created with the EMI calculated from the loan type, in one database transaction

**Security**
- Passwords are stored as salted PBKDF2 hashes (`PasswordUtil`)
- `AuthFilter` protects every URL: login is required, and admin pages and servlets need the ADMIN role
- The session id is renewed on login (prevents session fixation)
- All SQL uses `PreparedStatement` (prevents SQL injection)
- Database settings are read from environment variables or `db.properties`, never from the source code

## Business rules

- **Eligibility:** age 21 to 60, salary at least 25,000, credit score at least 650
- **Maximum loan:** salary x 25 (credit score 750+), x 20 (700+) or x 15 (650+)
- **EMI:** standard reducing-balance formula `P x r x (1+r)^n / ((1+r)^n - 1)`, with `r` = annual rate / 12 / 100
- **Interest rate by loan type** (edit in `InterestRates.java`): Home 8.5%, Car 9.5%, Education 9.0%, Personal 12.0%, other 10.0%
- An application can only be approved or rejected while it is PENDING

## Project structure

```
src/main/java/com/lms
├── controller   servlets (Login, Logout, Register, Eligibility, LoanApply, LoanApprove, LoanReject, EmiPayment, AdminLogin)
├── service      business rules (eligibility, EMI calculator, interest rates)
├── dao          JDBC database access
├── model        plain Java classes
├── filter       AuthFilter (login + role checks)
└── util         PasswordUtil, ValidationUtil, DateUtil
src/main/webapp  JSP pages, CSS, WEB-INF/web.xml
database         SQL scripts
```

## How to run

**Requirements:** Java 21, Apache Tomcat 9, MySQL 8, Eclipse (Dynamic Web Project) or any IDE with Tomcat support.

1. **Create the database** `loan_management` and its tables (see "Database" below).
2. **Database settings:** in `src/main/java`, copy `db.properties.example` to `db.properties` and fill in your MySQL user and password. (Or set the environment variables `DB_URL`, `DB_USER`, `DB_PASSWORD`.)
3. Make sure `mysql-connector-j` is in `src/main/webapp/WEB-INF/lib`.
4. Import the project into Eclipse, add it to Tomcat 9 and start the server.
5. Open `http://localhost:8080/LMMS/` (the last part is your project's context name).

**Admin account:** create one by inserting a user with `role = 'ADMIN'` in the `users` table. Use the Register page to create a normal user, then change its role in MySQL.

## Database

Tables used by the code: `users`, `loan_application`, `loan_account`, `emi_payment`.

Export your own schema once and keep it in the repository so others can create the database:

```bash
mysqldump -u root -p --no-data loan_management > database/schema.sql
```

If you used an older version of this project, run `database/migration_password_hashing.sql` once. Old accounts keep working and are upgraded to hashed passwords automatically at their next login.

## Possible improvements

- Move to Spring Boot (the sibling project in this portfolio shows the REST + JWT version)
- Add unit tests for `LoanEligibilityService` and `EmiCalculatorService`
- Store the interest rate with each loan account
