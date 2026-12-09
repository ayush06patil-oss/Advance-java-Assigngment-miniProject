# CourseHub — Online Student Course Registration System

A Maven WAR project implementing the college mini-project brief: student registration/login, course browsing, seat-limited registration, admin course management, registration reports, Hibernate/DAO, Servlets, JSP/JSTL, Sessions, Filter, Collections/Streams, and jQuery validation.

## Requirements
- JDK 17 or newer (your JDK 25 is suitable)
- Apache Maven 3.8+
- Apache Tomcat 10.1+
- MySQL 8.0+
- VS Code with Extension Pack for Java (recommended)

## 1. Create the database
1. Start MySQL Server.
2. Open MySQL Workbench.
3. Open `database/course_registration.sql`.
4. Execute the complete script. It creates the database, tables, demo admin and sample courses.

## 2. Configure the database password
Open:
`src/main/resources/hibernate.cfg.xml`

Change:
```xml
<property name="hibernate.connection.password">NewPass@123</property>
```
to your actual MySQL root password. Keep the username as `root` if that is your MySQL username. If you use another username, update `hibernate.connection.username` too.

## 3. Build the project
Open the `StudentCourseRegistration` folder in VS Code. Open Terminal → New Terminal and run:

```bash
mvn clean package
```

When successful, Maven creates:
`target/StudentCourseRegistration.war`

## 4. Deploy to Tomcat 10.1
1. Stop Tomcat if it is already running.
2. Copy `target/StudentCourseRegistration.war` into your Tomcat `webapps` folder.
3. Start Tomcat.
4. Wait for Tomcat to deploy the application.

For a typical Windows installation, the folder is similar to:
`C:\apache-tomcat-10.1.xx\webapps`

## 5. Open the application
Visit:
`http://localhost:8080/StudentCourseRegistration/`

### Admin login
- Email: `admin@college.com`
- Password: `admin123`

### Student login
1. Choose **Create an account**.
2. Register using your name, email, 10-digit mobile and password.
3. Sign in with that email and password.
4. Explore courses and register.

## 6. Main URLs
- Login: `/StudentCourseRegistration/login.jsp`
- Student registration: `/StudentCourseRegistration/register.jsp`
- Course catalogue: `/StudentCourseRegistration/courses`
- My courses: `/StudentCourseRegistration/my-courses`
- Admin dashboard: `/StudentCourseRegistration/admin/dashboard`

## Troubleshooting
- **Communications link failure / Access denied:** check that MySQL is running and the username/password in `src/main/resources/hibernate.cfg.xml` are correct.
- **404:** confirm the WAR was copied to Tomcat `webapps`, the application name is `StudentCourseRegistration`, and Tomcat finished deploying it.
- **HTTP 500:** inspect the Tomcat console/logs. A database connection or SQL setup problem is a common cause.
- **JSTL tag error:** use Tomcat 10.1 and build with Maven; do not remove the JSTL dependencies from `pom.xml`.
- **Port 8080 already in use:** stop the other server or change Tomcat's connector port.

## Notes
- The project targets Java 17 bytecode for broad compatibility; it can be built with JDK 25.
- Tomcat 10.1 uses `jakarta.*` imports. Do not deploy this Jakarta project on Tomcat 9.
- Passwords are SHA-256 hashed for this educational mini-project. For a production system, use a salted password-hashing algorithm such as BCrypt or Argon2.
- The registration operation uses a Hibernate transaction and an atomic seat decrement. A unique database constraint also prevents duplicate registrations.
- The jQuery library and Google Fonts are loaded from CDNs, so those visual enhancements need an internet connection. Core form validation also runs in the browser and server-side.
