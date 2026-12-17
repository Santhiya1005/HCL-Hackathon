# Books API - RESTful API Development Part 2

## Description
A Spring Boot REST API for managing books with JSON/XML support, partial updates and nested resources.

## Technologies
- Java 21
- Spring Boot
- Spring Web
- Maven
- Jackson XML

## Features
- CRUD operations
- JSON and XML responses
- Content negotiation using Accept header
- PATCH for partial updates
- Nested author-books resource

## API Endpoints

| Method | Endpoint |
|---|---|
| GET | `/api/books` |
| GET | `/api/books/{id}` |
| POST | `/api/books` |
| PUT | `/api/books/{id}` |
| PATCH | `/api/books/{id}` |
| DELETE | `/api/books/{id}` |
| GET | `/api/authors/{id}/books` |

## Run the Project

```bash
mvn spring-boot:run
```

Server: `http://localhost:8080`

## Testing
Test all endpoints using Postman with JSON and XML requests.
