# Student Management System — College Mini Project

This project topic is taken directly from the capstone mini-project in the supplied **Hibernate, JPA & Spring Boot** module: **Student Management API**. It implements the module's entities and relationships:
- `Student`, `Department`, `Course`
- Department 1-to-many Student
- Student many-to-many Course
- Student search by department / name / email
- CRUD screens for students, departments and courses

It also retains the practical web concepts from your previous BookStore project and adds JSP:
- Java 17, Maven, WAR packaging, Servlet API / Jakarta Servlet, Tomcat
- JSP views, HTML, CSS
- Servlet filter for session-based authentication
- HttpSession login, logout and session timeout
- Cookie to remember username
- ServletContext application attribute and HttpSessionListener
- `web.xml` configuration
- Spring Boot, Spring MVC, Spring Data JPA, JPA and Hibernate
- MySQL database

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+
- For WAR deployment: Tomcat 10.1+ (Jakarta EE 10)

## Database setup
1. Start MySQL.
2. Create a database (optional; `createDatabaseIfNotExist=true` is enabled):
   ```sql
   CREATE DATABASE student_management;
   ```
3. Open `src/main/resources/application.properties`.
4. Set `spring.datasource.username` and `spring.datasource.password` to your local MySQL credentials.

Hibernate creates/updates tables from the JPA entities on startup (`ddl-auto=update`).

## Run with Spring Boot
From this project directory:
```bash
mvn clean spring-boot:run
```
Open `http://localhost:8080/login`.

## Build WAR
```bash
mvn clean package
```
Output: `target/StudentManagementSystem.war`.

For external Tomcat deployment, copy the WAR to Tomcat 10.1+'s `webapps` folder and start Tomcat. Configure the external Tomcat datasource credentials in the packaged app's `application.properties` before deployment.

## Demo login
- Username: `student`
- Password: `java123`

This is a classroom demonstration login, not production authentication. Change it and add password hashing / role-based authorization before real use.

## Features / test flow
1. Login.
2. Add departments such as CSE, IT and Mechanical.
3. Add courses such as Advanced Java, DBMS and Computer Networks.
4. Add students, assign a department and enroll them in multiple courses.
5. Edit or delete student records.
6. Search students by name or email; use pagination.
7. Manage departments and courses.
8. Logout and try opening `/students` to verify the authentication filter redirects to login.

## Project structure
```text
src/main/java/com/college/sms/
  StudentManagementApplication.java
  model/          Department, Student, Course (JPA entities)
  repository/     Spring Data JPA repositories
  service/        StudentService
  web/            MVC controllers, auth filter, application/session listener
src/main/resources/application.properties
src/main/webapp/
  WEB-INF/jsp/    JSP views
  WEB-INF/web.xml
  css/style.css
```

## Notes
- This combines Spring Boot's embedded Tomcat mode with WAR packaging for external Tomcat.
- JSPs are stored under `WEB-INF` so they cannot be requested directly; controllers return view names.
- The demo login is intentionally simple for learning. It is not intended for deployment as a production login system.
