# FSAD End Exam Hibernate Project

This Maven project demonstrates Hibernate persistence for a `Supplier` entity using the database `fsadendexam`.

## Package
- `com.klef.fsad.exam`

## Classes
- `Supplier` - entity with ID, name, description, date, status, contact email, and phone number.
- `ClientDemo` - inserts a new `Supplier` record and updates its name/status by ID.

## Setup
1. Install MySQL and create a database named `fsadendexam`.
2. Update `src/main/resources/hibernate.cfg.xml` with your MySQL username/password if needed.

## Run
- Build:
  ```bash
  mvn clean compile
  ```
- Execute:
  ```bash
  mvn exec:java -Dexec.mainClass="com.klef.fsad.exam.ClientDemo"
  ```

## Notes
- `hibernate.hbm2ddl.auto` is set to `update` so schema will be created automatically.
- The project assumes `localhost:3306` and default MySQL credentials `root`/`root`.
