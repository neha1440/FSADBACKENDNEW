# FSAD Platform Backend

Spring Boot + MySQL backend for educational webinars/workshops platform.

## Stack
- Java 21
- Spring Boot 3
- Spring Web + Spring Data JPA + Validation
- MySQL

## Configure MySQL
Update credentials in `src/main/resources/application.properties`:
- `spring.datasource.username`
- `spring.datasource.password`

Default DB URL:
- `jdbc:mysql://localhost:3306/fsad_platform`

## Run
If Maven is installed:
```bash
mvn spring-boot:run
```

API base:
- `http://localhost:8080/api`

## Main APIs

### Auth
- `POST /api/auth/signup`
- `POST /api/auth/signin`

### Events
- `GET /api/events?category=WEBINAR`
- `GET /api/events?category=WORKSHOP`
- `POST /api/events/{eventId}/register?userId={id}`
- `GET /api/events/my-learning?userId={id}`
- `POST /api/events/{eventId}/resources`

### Admin
- `POST /api/admin/events`
