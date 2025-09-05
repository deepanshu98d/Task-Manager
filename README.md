# Task Management API

A Spring Boot-based task management system with JWT authentication, role-based access control, and RESTful API endpoints.

## Features

- User authentication and authorization with JWT
- Role-based access control (Admin/User)
- Task CRUD operations
- Task assignment to multiple users
- Task categorization and prioritization
- Comprehensive exception handling
- API documentation with OpenAPI/Swagger

## Technology Stack

- Java 17
- Spring Boot 3.1.5
- Spring Security with JWT
- Spring Data JPA
- PostgreSQL database
- Lombok for reducing boilerplate code
- MapStruct for object mapping
- Maven for dependency management
- OpenAPI/Swagger for API documentation

## Project Structure

```
src/main/java/com/example/taskmanagement/
├── config/                  # Security configurations
├── controller/              # REST API endpoints
├── dto/                     # Data Transfer Objects
├── exception/               # Custom exceptions and handlers
├── mapper/                  # MapStruct mapper interfaces
├── model/                   # JPA entity classes
├── repository/              # Spring Data JPA repositories
├── service/                 # Business logic implementation
│   └── impl/                # Service implementations
└── util/                    # Utility classes
```

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven
- PostgreSQL database

### Setup

1. Clone the repository:
   ```bash
   git clone [repository-url]
   cd task-management
   ```

2. Configure database settings in `src/main/resources/application.properties`

3. Build the project:
   ```bash
   mvn clean install
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

5. Access the API documentation:
   ```
   http://localhost:8080/swagger-ui.html
   ```

## API Endpoints

### Authentication
- `POST /api/auth/register` - Register a new user
- `POST /api/auth/login` - Authenticate and get JWT token

### Tasks
- `GET /api/tasks` - Get all tasks for current user
- `GET /api/tasks/{id}` - Get task by ID
- `POST /api/tasks` - Create a new task
- `PUT /api/tasks/{id}` - Update an existing task
- `DELETE /api/tasks/{id}` - Delete a task
- `PATCH /api/tasks/{id}/status` - Update task status
- `PATCH /api/tasks/{id}/assign` - Assign task to users
- `GET /api/tasks/category/{category}` - Get tasks by category
- `GET /api/tasks/admin/all` - Admin endpoint to get all tasks



