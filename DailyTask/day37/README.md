# Day 37 - Authentication and Authorization

## Objective
Secure the Books REST API using Spring Security.

## Technologies
- Java 21
- Spring Boot 3.5
- Spring Security
- Spring Data JPA
- H2 Database
- BCrypt Password Encoder
- Maven

## Features
- Database-backed user authentication
- USER and ADMIN roles
- BCrypt password encryption
- UserDetailsService
- SecurityFilterChain configuration
- URL-based authorization
- Method-level authorization using @PreAuthorize
- Custom JSON 401 and 403 responses
- CORS configuration
- CSRF configuration

## Sample Users

Admin:
Username: admin
Password: admin123

User:
Username: student
Password: student123

## Endpoints

POST /api/auth/register
GET /api/books
GET /api/books/{id}
POST /api/books
PUT /api/books/{id}
DELETE /api/books/{id}

## Authorization

USER:
- View all books
- View a single book

ADMIN:
- View all books
- View a single book
- Add books
- Update books
- Delete books

## Run Application

mvn clean compile
mvn spring-boot:run

## Swagger / OpenAPI
http://localhost:8080/swagger-ui/index.html

OpenAPI documentation is not included in this assignment's dependencies;
test the endpoints using Postman or curl.

## Database
H2 in-memory database.

H2 Console:
http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:securitydb
Username: sa
Password: (empty)

## Security Notes
Passwords are stored using BCrypt hashes.
CSRF is disabled for this stateless-style HTTP Basic REST demo.
CORS allows requests from http://localhost:3000.
Newly registered users always receive USER role.
