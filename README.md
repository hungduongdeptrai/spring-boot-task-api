# Task API

A task management REST API built with Spring Boot and a layered architecture. This portfolio project focuses on the core of a Java backend: REST endpoints, input validation, consistent error handling, SQL persistence through JPA, and automated tests.

## Tech Stack

- Java 21 (Temurin 21.0.13.1)
- Spring Boot 4.1.3
- Spring Web MVC, Spring Data JPA, Bean Validation
- H2 Database (SQL, in-memory for development)
- Maven Wrapper
- JUnit 5, MockMvc

## Architecture

```
Controller -> Service -> Repository -> Database
```

- `controller`: handles HTTP requests, validates input, returns HTTP responses.
- `service`: business logic and transaction management.
- `repository`: data access with Spring Data JPA.
- `model`: JPA entity mapped to the `tasks` table.
- `dto`: request/response payloads kept separate from the entity.
- `exception`: centralized error handling with a consistent JSON error format.

## Getting Started

Requires JDK 21 or newer.

```bash
./mvnw spring-boot:run
```

The API runs at `http://localhost:8080`. The H2 console is available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:taskdb`, user: `sa`, empty password).

On Windows, use `mvnw.cmd spring-boot:run`.

## API

| Method | Endpoint | Description |
| --- | --- | --- |
| GET | `/api/tasks` | List tasks, filter by `status` or search by `keyword` |
| GET | `/api/tasks/{id}` | Get a single task |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

Task statuses: `TODO`, `IN_PROGRESS`, `DONE`.

Create a task:

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Layered REST API","status":"TODO"}'
```

## Tests

```bash
./mvnw test
```

Integration tests cover the full create, list, update, and delete flow, plus a blank title being rejected with 400 and a missing task returning 404.

## Design Decisions

- DTOs are separate from the entity so the API does not expose the table structure.
- Input is validated at the boundary with Bean Validation, and every error uses the same JSON shape.
- The service layer owns the business logic; controllers stay thin.
- H2 is used for development and tests. Switching to PostgreSQL only requires changing the datasource configuration.
