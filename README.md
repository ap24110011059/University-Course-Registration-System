# University Course Registration System

A Java 17 / Spring Boot / MySQL full-stack university course registration website.

## Features
- Student sign-up and secure BCrypt password storage
- Spring Security login and role-based student/admin access
- Course catalog with search
- Course registration and dropping with seat updates
- Duplicate registration prevention and 24-credit semester limit
- Admin dashboard, course creation/deletion, student list and registration history
- Responsive Thymeleaf/Bootstrap-inspired custom interface

## Requirements
- JDK 17 or newer
- Maven 3.8+
- MySQL 8+

## 1. Create the database
You can let the application create the database automatically if your MySQL user has permission. Alternatively run:

```sql
CREATE DATABASE university_course_registration;
```

## 2. Configure MySQL
The defaults in `src/main/resources/application.properties` are username `root` and password `root`. Change them to match your local MySQL installation, or set environment variables:

Windows PowerShell:
```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Optional connection override: `DB_URL`.

## 3. Run the application
From this folder:

```bash
mvn spring-boot:run
```

Open http://localhost:8080

## Demo administrator
- Email: `admin@university.edu`
- Password: `Admin@123`

Change this demo password before any real deployment. Student accounts are created through the registration page.

## Notes
- Hibernate creates/updates tables on first startup (`ddl-auto=update`). Sample courses and the demo admin are inserted automatically when the database is empty.
- This is an academic demonstration starter. Before production use, add email verification, password reset delivery, audit logging, stronger admin provisioning, database migrations, and comprehensive automated tests.
- The course catalog is seeded with sample offerings; admins can add and delete courses. The initial version keeps course editing intentionally simple.
