# Employee Service

A Spring Boot microservice for managing employees, built with clean architecture principles.

## Architecture

This service follows a clean architecture with hexagonal design:

- **Domain Layer**: Contains business entities (Employee, Department) and value objects.
- **Application Layer**: Contains DTOs, mappers, services, and business logic.
- **Infrastructure Layer**: Contains persistence (JPA repositories), messaging (Kafka), and external clients (Feign).
- **API Layer**: REST controllers for public APIs.

## Features

- CRUD operations for employees
- Department management
- Event-driven architecture with Kafka
- Feign client for external services
- Validation and error handling

## Technologies

- Spring Boot 4.0.5
- Spring Data JPA
- Spring Kafka
- Spring Cloud OpenFeign
- MapStruct
- H2 Database
- Java 17

## Running the Application

1. Ensure Kafka is running on localhost:9092
2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. Access H2 console at http://localhost:8080/h2-console
4. API endpoints available at http://localhost:8080/api/employees

## API Endpoints

- `POST /api/employees` - Create employee
- `GET /api/employees/{id}` - Get employee by ID
- `GET /api/employees` - Get all employees (summary)
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee