# Spring Boot Enterprise Template

## Project Overview

`springboot-enterprise-template` is a reusable backend starter kit for Spring Boot services. It includes a practical baseline for authentication, API documentation, operational health endpoints, and database migration support.

## Features

- JWT authentication with stateless security configuration
- Account CRUD module with validation and consistent API responses
- Global exception handling with RFC 7807 `ProblemDetail`
- Flyway database migrations for schema versioning
- Swagger/OpenAPI documentation with bearer auth support
- Actuator health and info endpoints with readiness/liveness probes
- Docker and Docker Compose setup for local development

## Technology Stack

- Java 25
- Spring Boot 4.x / Spring Framework 7
- Spring Web MVC, Spring Security, Spring Data JPA
- PostgreSQL
- Flyway
- SpringDoc OpenAPI
- Maven
- Docker

## Architecture

The project uses a layered structure:

- `controller`: HTTP API endpoints
- `dto`: request/response payload models
- `service`: application use-case logic
- `repository`: JPA data access
- `entity`: persistence model
- `security`: JWT and security configuration
- `exception`: centralized error handling
- `config`: framework-level configuration

## Folder Structure

```text
src/main/java/dev/shasank/template/
├── config/
├── controller/
├── dto/
├── entity/
├── exception/
├── repository/
├── security/
├── service/
└── SpringbootEnterpriseTemplateApplication.java

src/main/resources/
├── application.yml
└── db/migration/
```

## Authentication Flow

1. Client posts credentials to `POST /api/auth/login`
2. Server validates credentials and returns a JWT token
3. Client sends `Authorization: Bearer <token>` for protected endpoints
4. JWT filter validates token and sets Spring Security context

Public endpoints:

- `POST /api/auth/login`
- `GET /api/health`
- `GET /api/version`
- `GET /actuator/health`
- `GET /actuator/info`
- Swagger/OpenAPI endpoints

## Database

PostgreSQL is configured through environment variables in `application.yml`:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Flyway

Flyway migrations are located in `src/main/resources/db/migration`.

Current baseline migration:

- `V1__create_accounts_table.sql`

## Swagger

- UI: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Docker

The repository includes:

- `Dockerfile` for the Spring Boot application
- `docker-compose.yml` for app + PostgreSQL

## Running Locally

```powershell
Copy-Item .env.example .env
.\mvnw.cmd spring-boot:run
```

Optional Docker run:

```powershell
docker compose up --build
```

## Future Roadmap

- Add refresh-token flow for JWT
- Add role/permission authorization model
- Add test coverage for Account module endpoints
- Add CI pipeline with quality gates

## Screenshots Placeholder

- Swagger UI screenshot
- Login API response screenshot
- Protected Account API screenshot

## License

MIT
