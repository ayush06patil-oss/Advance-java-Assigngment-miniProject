# Student Management System using JDBC

A menu-driven Java console mini project using JDBC and MySQL. It follows the mini-project requirements in the supplied JDBC practical PDF.

## Features
1. Add New Student
2. View All Students
3. Search Student by ID or Name
4. Update Student Details
5. Delete Student
6. Display Table Metadata using ResultSetMetaData
7. Exit

## Requirements
- JDK 21
- MySQL Community Server
- VS Code with Extension Pack for Java (or another Java IDE)
- Maven

## Setup

### 1. Create the database
Open MySQL Workbench, open `sql/studentdb.sql`, and execute it.

### 2. Configure the MySQL password
Open:
`src/main/java/com/student/DBConnection.java`

Change:
`private static final String PASSWORD = "your_password";`

Replace `your_password` with your MySQL root password. If your MySQL user is not `root`, update USER too.

### 3. Open the project
Extract the ZIP file and open the `Student_Management_System_JDBC` folder in VS Code.

### 4. Run the project
Open the VS Code terminal in the project folder and run:

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.student.StudentDB"
```

If the `exec:java` command is unavailable in your Maven setup, use the VS Code Java Run button on `StudentDB.java`. Make sure Maven has downloaded the MySQL Connector/J dependency first.

## Project structure

```text
Student_Management_System_JDBC/
├── pom.xml
├── README.md
├── sql/
│   └── studentdb.sql
└── src/
    └── main/
        └── java/
            └── com/
                └── student/
                    ├── DBConnection.java
                    └── StudentDB.java
```

## JDBC concepts demonstrated
- `Connection` for connecting Java to MySQL
- `PreparedStatement` for parameterized INSERT, SELECT, UPDATE and DELETE
- `ResultSet` for retrieving records
- `ResultSetMetaData` for displaying column names and SQL types
- try-with-resources for automatic resource closing
- SQL exception handling and basic input validation

## Important
The MySQL database must be running before you start the Java program. The project does not include your database password; configure it in `DBConnection.java`.
