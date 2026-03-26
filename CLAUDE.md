# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
./mvnw quarkus:dev          # Dev mode with live reload (http://localhost:8080)
./mvnw compile              # Compile only
./mvnw test                 # Run unit tests
./mvnw package              # Package the application
./mvnw test -Dtest=GreetingResourceTest#testCreateAndFindTodo  # Run a single test
```

Tests require a running MySQL database (see datasource config in `application.properties`).

## Architecture

This is a **Clean Architecture** Quarkus 3.31 project (Java 17, Maven) implementing a Todo CRUD API.

### Layer Structure (under `org.acme`)

- **`domain`** — Pure domain: models (`Todo`), repository interface (`TodoRepository`), domain exceptions. No framework dependencies.
- **`application`** — Use cases (`CreateTodoUseCase`, `FindTodoByIdUseCase`, `ListAllTodosUseCase`) and DTOs. Each use case is an `@ApplicationScoped` bean with a single `execute()` method that depends only on domain interfaces.
- **`infrastructure`** — Framework/persistence: JPA entity (`TodoEntity`), Panache repository impl (`TodoRepositoryImpl`), `TodoMapper` (domain↔entity), JAX-RS exception mappers.
- **`interfaces.rest`** — REST controllers (`TodoResource` at `/todos`). Controllers inject use cases, not repositories.

### Key Patterns

- **Dependency rule**: domain → nothing; application → domain; infrastructure → domain + application; interfaces → application + domain.
- **Repository pattern**: `TodoRepository` (domain interface) is implemented by `TodoRepositoryImpl` (infrastructure) which extends `PanacheRepositoryBase<TodoEntity, UUID>`.
- **Mapper**: `TodoMapper` converts between `Todo` (domain) and `TodoEntity` (JPA). Static methods, no framework dependency.
- **Exception handling**: Domain throws `TodoNotFoundException`; infrastructure's `TodoNotFoundExceptionMapper` (`@Provider`) maps it to HTTP 404.

### Tech Stack

- Quarkus with RESTEasy + JSON-B, Hibernate ORM Panache, MySQL (JDBC)
- Tests use `@QuarkusTest` + REST Assured

# Troubleshooting
- Probably need to kill apache port at 8080
- mysql is probably not started.