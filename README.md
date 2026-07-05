# springboot-enterprise-template

Personal Spring Boot starter for backend services.

The repository starts small on purpose: basic application bootstrap, PostgreSQL configuration, Actuator, Docker support, and a place for Flyway-style migrations. Packages like `config`, `controller`, `dto`, `entity`, `exception`, `repository`, `security`, `service`, and `util` are intended to be added when code actually needs them, not kept around as empty scaffolding.

## Stack

- Java 25
- Spring Boot 4
- Spring Framework 7
- Spring Web MVC
- Spring Data JPA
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

## Notes

- Configuration lives in `application.yml`
- Database credentials come from environment variables
- Database migrations run from `src/main/resources/db/migration`
- Only `health` and `info` actuator endpoints are exposed
- The `info` endpoint includes build metadata from the Maven build
- Graceful shutdown is enabled for cleaner container stops
- JPA Open Session in View is disabled by default
- The project stays intentionally lean until real application code lands

## License

MIT
