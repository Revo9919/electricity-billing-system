# Electricity Billing System

A Java Swing desktop program from a university course on design patterns. Customers, administrators and utility companies each log in to their own menu.

## What works and what does not

The login works against MySQL. The billing rules, payments and meter states work as Java classes and are tested. **Most screens behind the menus are prototypes**: the buttons show a notice and do not save anything yet.

## Design patterns

| Pattern | Where |
| --- | --- |
| Strategy | `CalculatorStrategy` with residential and commercial rates; `PaymentStrategy` with card and bank transfer |
| State | `MeterState` with active, inactive and maintenance states |
| Observer | `Customer` implements `Observer`; the `Subject` interface has no class that sends notices yet |
| Singleton | `dbtest.DB`, the database connection |
| Read-only interface | `MeterCollectionRO` |

Card and bank payments are simulated. No money moves and no payment provider is contacted.

## Run it

You need Java 17 or newer and MySQL 8.

1. Create the database:

   ```
   mysql -u root -p < database/schema.sql
   ```

2. Compile. Use `:` instead of `;` in the class path on Linux and macOS.

   ```
   javac -encoding UTF-8 -d build -cp mysql-connector-java-8.0.15.jar src/Boundary/*.java src/dbtest/*.java src/electricitybsystem/*.java
   ```

3. Add the first administrator. This prints a password hash to use in the insert:

   ```
   java -cp "build;mysql-connector-java-8.0.15.jar" dbtest.DB "choose a password"
   ```

   ```sql
   INSERT INTO admin (ID, AdminSalary, email, password, fullName, gender, phone)
   VALUES (1, 0, 'admin@example.com', 'the printed hash', 'Admin', 'F', 0);
   ```

4. Start the program:

   ```
   java -cp "build;mysql-connector-java-8.0.15.jar" electricitybsystem.ElectricityBillingSystem
   ```

The connection uses `localhost:3306` and the user `root` with no password unless you set `DB_URL`, `DB_USER` and `DB_PASSWORD`. The project also opens in NetBeans.

## Test

```
javac -encoding UTF-8 -d build -cp "build;mysql-connector-java-8.0.15.jar" test/SelfCheck.java
java -ea -cp "build;mysql-connector-java-8.0.15.jar" SelfCheck
```

Set `DB_URL` to an empty test database to check the login as well.
