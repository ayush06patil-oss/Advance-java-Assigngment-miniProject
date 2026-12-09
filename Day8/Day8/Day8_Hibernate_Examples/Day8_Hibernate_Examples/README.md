# Day 8 – ORM and Hibernate Examples (Sections 1–8)

This project contains the code examples from the uploaded Day 8 ORM/Hibernate notes, arranged by section.

## Included sections

1. **ORM introduction** – concept and object/table mapping explanation (the PDF has no standalone Java program for this section).
2. **Hibernate configuration** – `hibernate.cfg.xml` and `HibernateUtil`.
3. **Entity mapping** – `Student` entity and mapping annotations.
4. **Entity relationships** – `Student`, `Course`, and `Registration` entities.
5. **HQL** – select all students, find available courses, and update course seats.
6. **Session and transactions** – insert a student with commit/rollback.
7. **JPA** – `persistence.xml` and an `EntityManager` example.
8. **Spring Data JPA** – repository interfaces and a Spring Boot runner.

## Requirements

- JDK 17 or newer
- Apache Maven 3.9 or newer
- MySQL Server 8.x
- VS Code (optional) with Extension Pack for Java

The examples use Jakarta Persistence (`jakarta.persistence.*`) and Spring Boot 3.4.x.

## 1. Create the database

Start MySQL and run this SQL in MySQL Workbench or the MySQL command line:

```sql
CREATE DATABASE studentdb;
```

The examples use:
- Database: `studentdb`
- Username: `root`
- Password: `password`

If your MySQL password is different, change it in:
- `src/main/resources/hibernate.cfg.xml`
- `src/main/resources/META-INF/persistence.xml`
- `src/main/resources/application.properties`

## 2. Check Java and Maven

Open a terminal in the project folder and run:

```bash
java -version
mvn -version
```

If `mvn` is not recognized on Windows, run Maven using its full path, for example:

```powershell
& "C:\Users\apache-maven-3.10.2\bin\mvn.cmd" -version
```

You can also replace `mvn` with that full path in the commands below.

## 3. Open the project

1. Extract `Day8_Hibernate_Examples.zip`.
2. Open the extracted `Day8_Hibernate_Examples` folder in VS Code.
3. Wait for Maven to download dependencies.
4. Make sure MySQL is running and the database credentials are correct.

## 4. Compile all examples

From the folder containing `pom.xml`:

```bash
mvn clean compile
```

This checks that the Java examples compile. It does not require the database to be contacted.

## 5. Run the examples

Run one example at a time, from the project root.

### Section 2 – Hibernate configuration check

```bash
mvn exec:java -Dexec.mainClass="com.college.examples.section2.ConfigurationDemo"
```

### Section 3 – Entity mapping check

```bash
mvn exec:java -Dexec.mainClass="com.college.examples.section3.EntityMappingDemo"
```

### Section 5 – HQL examples

```bash
mvn exec:java -Dexec.mainClass="com.college.examples.section5.HQLDemo"
```

The HQL demo first adds sample courses, then runs the select and update queries.

### Section 6 – Session and transaction example

```bash
mvn exec:java -Dexec.mainClass="com.college.examples.section6.TransactionDemo"
```

This inserts a sample student. Run it again only if you change the email, because email is unique.

### Section 7 – JPA example

```bash
mvn exec:java -Dexec.mainClass="com.college.examples.section7.JPADemo"
```

This uses `persistence.xml` and inserts a sample student. Change the email before rerunning.

### Section 8 – Spring Data JPA example

```bash
mvn spring-boot:run
```

The Spring Boot runner saves a sample student and demonstrates repository query methods. Change the sample email in `SpringDataRunner.java` before rerunning if it already exists.

## 6. Run in VS Code

You can also:
1. Open the required `.java` file.
2. Use the **Run** link above the `main` method for sections 2, 3, 5, 6 and 7.
3. For Section 8, use the terminal command `mvn spring-boot:run`.

For Maven projects, prefer running from the terminal so Maven supplies the required libraries.

## Important notes

- Section 1 in the PDF is a definition and advantages of ORM; it does not contain a separate code listing.
- The code is arranged as examples of the PDF topics. Section 4 entity classes are shared by the HQL, transaction, JPA, and Spring Data examples.
- Hibernate/JPA may create or update mapped tables because the sample configuration uses `hbm2ddl.auto=update`.
- Do not use the sample database password in a real application. Use your own local credentials.
- The PDF shows older Hibernate/JPA method names in places. This project uses modern Jakarta Persistence imports and Hibernate 6-compatible APIs.
