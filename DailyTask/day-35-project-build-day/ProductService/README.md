# Day 35 - Project Build Day

## Product Service

A Spring Boot REST API for product management using Java 21, Spring Data JPA and PostgreSQL.

## Features
- Create, read, update and delete products.
- DTO-based request and response.
- Bean validation.
- Global exception handling.
- PostgreSQL persistence.
- Transaction management.
- Swagger / OpenAPI documentation.

## Requirements
- Java 21
- Maven
- PostgreSQL

## Database
Create a PostgreSQL database named `productdb`.

Default local connection:
- URL: jdbc:postgresql://localhost:5432/productdb
- Username: postgres
- Password: postgres

Change the credentials in `application.yml` or set DB_URL, DB_USERNAME and DB_PASSWORD environment variables.

## Run
```bash
mvn clean spring-boot:run
```

## Swagger
http://localhost:8080/swagger-ui.html

## API endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/v1/products | Get all products |
| GET | /api/v1/products/{id} | Get product |
| POST | /api/v1/products | Create product |
| PUT | /api/v1/products/{id} | Update product |
| DELETE | /api/v1/products/{id} | Delete product |

## Sample POST body
```json
{
  "name": "Laptop",
  "description": "Student laptop",
  "price": 55000.00,
  "quantity": 10
}
```

Import `Postman/ProductService.postman_collection.json` into Postman to test the API.
