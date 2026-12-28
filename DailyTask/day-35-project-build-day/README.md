# Day 35 – Project Build Day

## Project
Product Management REST API using Spring Boot.

## Technologies
- Java 21
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Maven
- Swagger

## Features
- Create product
- Get all products
- Get product by ID
- Update product
- Delete product
- Input validation
- Exception handling
- Transaction management

## API Endpoints

| Method | Endpoint |
|---|---|
| POST | `/api/v1/products` |
| GET | `/api/v1/products` |
| GET | `/api/v1/products/{id}` |
| PUT | `/api/v1/products/{id}` |
| DELETE | `/api/v1/products/{id}` |

## Run the Project

```bash
mvn clean test
mvn spring-boot:run
```

## Swagger

`http://localhost:8080/swagger-ui.html`

## Conclusion
Built a Product CRUD API using Spring Boot with database integration, validation, and Swagger documentation.
