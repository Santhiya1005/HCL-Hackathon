## Project
Category Management CRUD API using Spring Boot.

## Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- REST API
- Jakarta Validation
- Maven

## Features
- Create a category
- Get all categories
- Get category by ID
- Update a category
- Delete a category
- Request validation
- Exception handling
- Constructor injection
- Transaction management

## API Endpoints

| Method | Endpoint |
|---|---|
| POST | `/api/v1/categories` |
| GET | `/api/v1/categories` |
| GET | `/api/v1/categories/{id}` |
| PUT | `/api/v1/categories/{id}` |
| DELETE | `/api/v1/categories/{id}` |

## Run the Project

```bash
mvn clean compile
mvn spring-boot:run
```

## Testing
All CRUD endpoints can be tested using Postman.

## AI Integration
GitHub Copilot was used to generate boilerplate code. The generated code was reviewed and corrected based on REST API and validation best practices.

## Conclusion
Implemented a Category CRUD REST API following Spring Boot layered architecture.
