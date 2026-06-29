# Enterprise Student Management System

Spring Boot 21 enterprise student management system with PostgreSQL, JWT security, role-based access control, Thymeleaf UI, reporting, dashboard analytics, and a Tailwind-based frontend.

## Tech Stack

- Java 21
- Spring Boot
- Spring Security + JWT
- Spring Data JPA + Hibernate
- PostgreSQL
- Thymeleaf + Tailwind CSS
- Swagger / OpenAPI

## Modules

- Authentication and role-based access
- Student, faculty, department, and course management
- Attendance and marks management
- Fee tracking and payment history
- Dashboard analytics
- Notifications and audit logs
- PDF and Excel report export

## Run Locally

1. For local development, run with the `dev` profile to use the in-memory H2 database.
2. Set `SPRING_PROFILES_ACTIVE=dev` and run `mvn spring-boot:run`.
3. To point at PostgreSQL, set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`, and `JWT_SECRET` before starting.

## Default Roles

- `ROLE_ADMIN`
- `ROLE_FACULTY`
- `ROLE_STUDENT`