# springboot-enterprise-template

Personal Spring Boot starter for backend services.

The repository starts small on purpose: basic application bootstrap, PostgreSQL configuration, Actuator, Docker support, and a place for Flyway-style migrations. Packages like `config`, `controller`, `dto`, `entity`, `exception`, `repository`, `security`, `service`, and `util` are intended to be added when code actually needs them, not kept around as empty scaffolding.

## Stack

- Java 25
- Spring Boot 4
- Spring Framework 7
- Spring Web MVC
- Spring Data JPA
- Spring Security
- Swagger / OpenAPI (SpringDoc)
- Flyway
- PostgreSQL
- Maven
- Docker

## Current structure

```text
src/
├── main/
│   ├── java/
│   │   └── dev/shasank/template/
│   │       └── SpringbootEnterpriseTemplateApplication.java
│   └── resources/
│       ├── application.yml
│       └── db/
│           └── migration/
└── test/
    └── java/
        └── dev/shasank/template/
            └── SpringbootEnterpriseTemplateApplicationTests.java
```

## Local development

Copy the example environment file if you want local defaults to work unchanged:

```powershell
Copy-Item .env.example .env
```

The application expects these variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`
- `SECURITY_AUTH_USERNAME`
- `SECURITY_AUTH_PASSWORD`
- `JWT_SECRET`
- `JWT_EXPIRATION_MS`

Run the app with Maven:

```powershell
.\mvnw.cmd spring-boot:run
```

## Docker

Start the application and PostgreSQL together:

```powershell
docker compose up --build
```

Default endpoints:

- App: `http://localhost:8080`
- Health: `http://localhost:8080/actuator/health`
- Info: `http://localhost:8080/actuator/info`
- Login (public): `POST http://localhost:8080/api/auth/login`
- Protected sample: `GET http://localhost:8080/api/secure/ping`
- Employees list: `GET http://localhost:8080/api/employees`
- Employees create: `POST http://localhost:8080/api/employees`
- Employees by id: `GET http://localhost:8080/api/employees/{id}`
- Employees update: `PUT http://localhost:8080/api/employees/{id}`
- Employees delete: `DELETE http://localhost:8080/api/employees/{id}`
- Swagger UI (public): `http://localhost:8080/swagger-ui/index.html`
- OpenAPI JSON (public): `http://localhost:8080/v3/api-docs`

## Notes

- Configuration lives in `application.yml`
- Database credentials come from environment variables
- Database migrations run from `src/main/resources/db/migration`
- JWT-based bearer authentication is enabled for non-public endpoints
- Swagger UI and OpenAPI docs are public for local API exploration
- Only `health` and `info` actuator endpoints are exposed
- The `info` endpoint includes build metadata from the Maven build
- Graceful shutdown is enabled for cleaner container stops
- JPA Open Session in View is disabled by default
- The project stays intentionally lean until real application code lands

## License

MIT
