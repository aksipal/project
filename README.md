# Platform Monorepo

Production-grade monorepo skeleton for a modern web application with modular monolith architecture.

## 🏗️ Architecture Overview

This monorepo follows a **modular monolith** pattern with clear microservice boundaries, making it easy to split into real microservices later. The backend uses **Clean/Hexagonal Architecture** principles with clear separation of concerns.

### Tech Stack

- **Backend**: Java 21 + Spring Boot 3.5.8 + Spring Framework 6.2.x
- **Frontend**: Next.js 16 (App Router, React Server Components) + TypeScript + Tailwind CSS
- **Database**: PostgreSQL 16
- **Build Tools**: Gradle (Kotlin DSL) + npm/pnpm
- **Migration**: Flyway
- **Testing**: JUnit 5 + Testcontainers
- **Documentation**: springdoc-openapi (Swagger UI)

## 📁 Project Structure

```
.
├── backend/                    # Backend monorepo (Gradle multi-module)
│   ├── apps/
│   │   └── api/               # Spring Boot application entrypoint
│   ├── modules/
│   │   ├── common/            # Cross-cutting utilities
│   │   ├── identity/          # User/Account/Auth domain
│   │   └── blockchain/        # Blockchain domain (stub)
│   ├── build.gradle.kts       # Root build configuration
│   ├── settings.gradle.kts    # Module definitions
│   └── gradle/
│       └── libs.versions.toml # Dependency version catalog
├── frontend/                   # Next.js application
│   ├── app/                   # App Router pages
│   ├── components/            # Shared UI components
│   └── lib/                   # Utilities and API clients
├── docker-compose.yml         # PostgreSQL container
└── README.md                  # This file
```

## 🚀 Getting Started

### Prerequisites

- **Java 21+** (OpenJDK or Oracle JDK)
- **Node.js 18+** and npm/pnpm
- **Docker** and Docker Compose
- **Git**

### Quick Start

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd newCursor
   ```

2. **Start PostgreSQL database**
   ```bash
   docker compose up -d postgres
   ```
   Wait a few seconds for the database to be ready (healthcheck will verify).

3. **Start Backend**
   ```bash
   cd backend
   ./gradlew :apps:api:bootRun
   ```
   The backend will start on `http://localhost:8080`
   
   - API Docs: http://localhost:8080/swagger-ui.html
   - Health Check: http://localhost:8080/actuator/health

4. **Start Frontend** (in a new terminal)
   ```bash
   cd frontend
   npm install
   npm run dev
   ```
   The frontend will start on `http://localhost:3000`

5. **Test the registration flow**
   - Visit http://localhost:3000/register
   - Fill in the registration form
   - Submit and verify the user is created

### Environment Variables

#### Backend

Backend uses Spring profiles. Default configuration is in `backend/apps/api/src/main/resources/application.yml`.

For local development, use `application-local.yml` (not committed) or set environment variables:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=appdb
export DB_USERNAME=appuser
export DB_PASSWORD=apppassword
```

#### Frontend

Create `frontend/.env.local` (not committed):

```bash
NEXT_PUBLIC_API_BASE_URL=http://localhost:8080
```

## 🧪 Running Tests

### Backend Tests

```bash
cd backend
./gradlew test              # Run all tests
./gradlew :apps:api:test    # Run tests for specific module
```

Integration tests use Testcontainers and will automatically spin up PostgreSQL containers.

### Frontend Tests

```bash
cd frontend
npm run lint                # ESLint
```

## 📦 Module Details

### Backend Modules

#### `apps/api`
- Spring Boot application entrypoint
- REST controllers
- Security configuration
- Global exception handling
- Flyway migrations

#### `modules/common`
- Shared utilities
- Error handling
- Common DTOs and exceptions
- Base configuration classes

#### `modules/identity`
- User domain (Clean Architecture)
  - `domain/`: Entities, value objects, domain services, repository interfaces
  - `application/`: Use cases, service layer, DTOs
  - `infrastructure/`: JPA entities, repositories, mappers

#### `modules/blockchain`
- Placeholder module for future blockchain integrations

### Architecture Pattern

Each domain module follows **Clean/Hexagonal Architecture**:

```
modules/identity/
├── domain/              # Core business logic (framework-independent)
│   ├── User.java       # Domain entity
│   └── UserRepository.java  # Repository interface
├── application/        # Use cases / application services
│   ├── RegisterUserService.java
│   └── dto/
├── infrastructure/     # Framework-specific implementations
│   ├── persistence/    # JPA entities, repositories
│   └── mappers/        # Domain <-> Persistence mappers
```

## 🔐 Security

- **Password Encoding**: BCrypt (Spring Security)
- **Authentication**: JWT (stateless)
- **CORS**: Configured for frontend (localhost:3000 in dev)
- **Security Config**: Located in `apps/api/src/main/java/com/example/platform/api/config/SecurityConfig.java`

## 📚 API Documentation

Once the backend is running:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## 🔄 Database Migrations

Flyway migrations are located in:
```
backend/apps/api/src/main/resources/db/migration/
```

Migrations run automatically on application startup.

## 🛠️ Development Workflow

1. **Database Changes**: Add Flyway migration scripts
2. **Domain Logic**: Add to `modules/{domain}/domain/` and `application/`
3. **API Endpoints**: Add controllers in `apps/api/src/main/java/com/example/platform/api/web/`
4. **Frontend**: Add pages in `frontend/app/` and components in `frontend/components/`

## 📝 Best Practices

- **Never call infrastructure layer directly from controllers** - always go through application services
- **Domain entities are framework-independent** - use JPA entities only in infrastructure layer
- **Use DTOs** for API requests/responses - never expose domain entities directly
- **Write tests** - especially integration tests for critical flows

## 🐛 Troubleshooting

### Backend won't start
- Check PostgreSQL is running: `docker compose ps`
- Verify database connection in `application-local.yml`
- Check logs: `./gradlew :apps:api:bootRun --info`

### Frontend can't connect to backend
- Verify `NEXT_PUBLIC_API_BASE_URL` in `.env.local`
- Check backend is running on port 8080
- Check CORS configuration in `SecurityConfig`

### Database connection errors
- Ensure PostgreSQL container is healthy: `docker compose ps`
- Check environment variables match docker-compose.yml
- Verify Flyway migrations completed successfully

## 📄 License

[Add your license here]

## 👥 Contributing

[Add contribution guidelines here]

