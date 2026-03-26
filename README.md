# Todo API Backend

A **Clean Architecture** REST API built with **Quarkus**, **Hibernate ORM Panache**, and **MySQL**, featuring Firebase authentication and Todo/User management.

## 📋 Overview

This project demonstrates **Clean Architecture** principles with a Todo CRUD API. It implements clear separation of concerns across:

- **Domain Layer** — Pure business logic (no framework dependencies)
- **Application Layer** — Use cases and DTOs
- **Infrastructure Layer** — Persistence, mapping, and configuration
- **Interfaces Layer** — REST controllers

## 🏗️ Architecture

```
org.acme/
├── domain/                    # Pure domain - no dependencies
│   ├── Todo                   # Entity model
│   ├── User                   # Entity model
│   ├── TodoRepository         # Interface (implemented in infrastructure)
│   ├── UserRepository         # Interface (implemented in infrastructure)
│   └── exceptions/            # Domain exceptions
│
├── application/               # Use cases & DTOs
│   ├── usecase/
│   │   ├── CreateTodoUseCase
│   │   ├── FindTodoByIdUseCase
│   │   ├── ListAllTodosUseCase
│   │   ├── RegisterUserUseCase
│   │   ├── GetUserUseCase
│   │   ├── UpdateUserUseCase
│   │   └── DeleteUserUseCase
│   └── dto/
│       ├── RegisterUserDto
│       └── UpdateUserDto
│
├── infrastructure/            # Framework & persistence
│   ├── repository/            # Repository implementations (Panache)
│   │   ├── TodoRepositoryImpl
│   │   └── UserRepositoryImpl
│   ├── entities/              # JPA entities
│   │   ├── TodoEntity
│   │   └── UserEntity
│   ├── mapper/                # Domain <-> Entity mappers
│   │   ├── TodoMapper
│   │   └── UserMapper
│   ├── exception/             # Exception mappers (JAX-RS)
│   ├── security/              # Firebase authentication
│   │   ├── FirebaseAuthFilter
│   │   └── AuthContext
│   └── config/                # Configuration (Firebase, etc)
│
└── interfaces/rest/           # REST controllers
    ├── TodoResource           # /todos endpoints
    └── UserResource           # /users endpoints
```

### Key Design Patterns

- **Repository Pattern** — `TodoRepository` (domain) is implemented by `TodoRepositoryImpl` (infrastructure)
- **Mapper Pattern** — Static mappers convert between domain models and JPA entities
- **Use Case Pattern** — Each use case is an `@ApplicationScoped` bean with a single `execute()` method
- **Dependency Injection** — Quarkus Arc manages beans and dependencies

## 🚀 Quick Start

### Prerequisites

- **Java 17+** (Maven 3.9+)
- **MySQL 8.0+**
- **Apache (port 8080 may conflict)**

### Installation

1. **Clone the repository**
   ```bash
   git clone <repo-url>
   cd JAVA-CLEAN-TODO-BACKEND
   ```

2. **Configure MySQL**
   - Ensure MySQL is running on `localhost:3306`
   - Update credentials in `src/main/resources/application.properties`:
     ```properties
     quarkus.datasource.username = root
     quarkus.datasource.password = YourPassword
     quarkus.datasource.jdbc.url = jdbc:mysql://localhost:3306/todogrupo2
     ```
   - Database will be created automatically on startup

3. **Configure Firebase** (optional for authentication)
   - Place your Firebase Admin SDK JSON at: `src/main/resources/firebase-adminsdk-*.json`
   - Update path in `application.properties`:
     ```properties
     firebase.credentials=src/main/resources/your-firebase-file.json
     ```

### Running the Application

```bash
# Development mode (live reload on http://localhost:8080)
./mvnw quarkus:dev

# Compile only
./mvnw compile

# Package for production
./mvnw package

# Run packaged JAR
java -jar target/code-with-quarkus-1.0.0-SNAPSHOT-runner.jar
```

**Note:** If port 8080 is in use, kill Apache:
```bash
sudo killall -9 httpd
```

## 📡 API Endpoints

### Todo Management

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| `POST` | `/todos` | Create a new todo | ✅ Required |
| `GET` | `/todos/{id}` | Get todo by ID | ✅ Required |
| `GET` | `/todos` | List all todos | ✅ Required |
| `PUT` | `/todos/{id}` | Update a todo | ✅ Required |
| `DELETE` | `/todos/{id}` | Delete a todo | ✅ Required |

**Example Request:**
```bash
curl -X POST http://localhost:8080/todos \
  -H "Authorization: Bearer <firebase-token>" \
  -H "Content-Type: application/json" \
  -d '{"title": "Buy milk", "description": "From the store", "completed": false}'
```

### User Management

| Method | Endpoint | Description | Auth |
|--------|----------|-------------|------|
| `POST` | `/users/register` | Register a new user | ❌ Public |
| `GET` | `/users/{id}` | Get user by ID | ✅ Required |
| `PUT` | `/users/{id}` | Update user info | ✅ Required |
| `DELETE` | `/users/{id}` | Delete user account | ✅ Required |

**Example Request:**
```bash
curl -X POST http://localhost:8080/users/register \
  -H "Content-Type: application/json" \
  -d '{"email": "user@example.com", "name": "John Doe"}'
```

## 🧪 Testing

### Run All Tests
```bash
./mvnw test
```

### Run Specific Test
```bash
./mvnw test -Dtest=GreetingResourceTest#testCreateAndFindTodo
```

**Requirements:**
- MySQL must be running with `todogrupo2` database
- Tests use `@QuarkusTest` annotation
- REST Assured for HTTP assertions

## 🗄️ Database

### Schema

**Automatic generation:** Schema is dropped and recreated on startup (configured in `application.properties`):
```properties
quarkus.hibernate-orm.schema-management.strategy = drop-and-create
```

To preserve data between runs, change to:
```properties
quarkus.hibernate-orm.schema-management.strategy = update
```

### Tables

- **todos** — Todo items with title, description, completion status
- **users** — User accounts with email and profile info

## 🔐 Authentication

### Firebase Integration

The application uses **Firebase Admin SDK** for authentication:

- **Filter:** `FirebaseAuthFilter` intercepts requests with `Authorization: Bearer <token>`
- **Context:** `AuthContext` stores authenticated user info (accessible via `@Inject`)
- **Public endpoints:** `/users/register` bypasses authentication
- **Protected endpoints:** All other endpoints require valid Firebase token

### Protected Routes

All endpoints except `/users/register` require a valid Firebase JWT token in the `Authorization` header.

## 📦 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Quarkus | 3.31.3 | Framework |
| Java | 17+ | Language |
| Hibernate ORM Panache | Latest | ORM |
| MySQL | 8.0+ | Database |
| RESTEasy JSON-B | Latest | REST/JSON |
| Firebase Admin SDK | Latest | Authentication |
| JUnit 5 | Latest | Testing |
| REST Assured | Latest | HTTP Testing |

## 📋 Dependency Rules

Clean Architecture ensures proper layer separation:

```
Domain → Application → Infrastructure → Interfaces
↓         ↓            ↓               ↓
none      domain       domain +        application +
                       application      domain
```

- **Domain** has no dependencies ✅
- **Application** depends only on domain ✅
- **Infrastructure** depends on domain + application ✅
- **Interfaces** depends on application + domain ✅

## 🐛 Troubleshooting

### MySQL Connection Failed
```
Error: Cannot connect to localhost:3306
```
**Solution:**
```bash
# Start MySQL (macOS with Homebrew)
brew services start mysql

# Or verify it's running
mysql -u root -p
```

### Port 8080 Already in Use
```bash
# Kill Apache
sudo killall -9 httpd

# Or change Quarkus port in application.properties
quarkus.http.port=8081
```

### Database Schema Not Found
- Ensure MySQL is running before starting the app
- Check credentials in `application.properties`
- Verify the database `todogrupo2` exists (will be created if it doesn't)

## 📝 Git Workflow

- Main branch: `main`
- Status: Clean (no uncommitted changes)

## 🎯 Next Steps

- [ ] Implement update endpoints for todos
- [ ] Add pagination to list endpoints
- [ ] Implement filtering and sorting
- [ ] Add request validation annotations
- [ ] Enhance error handling and logging
- [ ] Add OpenAPI/Swagger documentation

---

**Project:** CLEAN-ARQ-TAREA-12MAR | **Version:** 1.0.0-SNAPSHOT | **Java:** 17+
