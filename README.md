# Local Issues Reporting System

Spring Boot application for reporting and tracking local civic issues.

## Quick start (Dev)

- Requirements: Java 17, Maven
- Run: `mvn spring-boot:run`
- App: http://localhost:8080
- H2 console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:issuesdb`)

## Profiles

- `dev`: In-memory H2, schema auto-update, H2 console enabled
- `prod`: PostgreSQL (configure credentials or use docker-compose)

## Docker (Postgres)

```
docker compose up -d
```

Then run the app with `--spring.profiles.active=prod`.

## Next

- Implement full auth (JWT with Spring Security)
- More entities: Comment, Attachment, StatusHistory, Category
- File upload for photos
- Search/filter endpoints and moderation actions
