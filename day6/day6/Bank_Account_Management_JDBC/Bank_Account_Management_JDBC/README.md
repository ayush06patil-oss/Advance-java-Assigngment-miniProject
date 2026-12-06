# Bank Account Management System using JDBC

Console-based Java + JDBC + MySQL mini project based on the Day 6 JDBC-2 practical PDF.

## Requirements
- JDK 17 or later
- Apache Maven
- MySQL Server
- VS Code or another Java IDE

## 1. Create the database
Open MySQL Workbench and run all commands in `schema.sql`.

## 2. Configure MySQL password
Open:
`src/main/java/bank/DBConnection.java`

Set `PASSWORD` to your local MySQL password:
```java
private static final String PASSWORD = "your_password";
```
The default username is `root`. Change `USER` too if your MySQL username is different.

## 3. Open and run
1. Extract this ZIP.
2. Open the extracted `Bank_Account_Management_JDBC` folder in VS Code.
3. Open Terminal in that folder.
4. Run:
   `mvn clean compile`
5. Run:
   `mvn exec:java -Dexec.mainClass=bank.BankApp`

If the `exec:java` command is unavailable in your Maven setup, use the VS Code Java extension to run `BankApp.java`, or add the Maven Exec Plugin to `pom.xml`.

## Menu operations
1. Create New Account
2. Deposit Money
3. Withdraw Money
4. Fund Transfer
5. View Account Details
6. View All Accounts
7. Mini Statement (last 5 transactions)
8. Batch Create Accounts
9. Exit
10. Update Balance via Updatable ResultSet (bonus)

## JDBC concepts demonstrated
- PreparedStatement and JDBC data types
- BigDecimal for money
- ResultSet and ResultSetMetaData
- DAO design pattern (`AccountDAO`, `TransactionDAO`)
- Transactions using `setAutoCommit(false)`, `commit()` and `rollback()`
- Batch processing using `addBatch()` and `executeBatch()`
- Updatable ResultSet bonus example
- SQL exception details (error code, SQL state, message)
- try-with-resources

## Important notes
- Use this project only with your own local/test database. It is a learning demo, not production banking software.
- The bonus updatable ResultSet balance edit does not create a transaction history record; use deposit/withdraw/transfer for normal balance changes.
- Keep your database password private. Do not commit it to a public GitHub repository.
