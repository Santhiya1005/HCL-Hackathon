# Day 35 - Terminal Output

The following is the expected sample output after running the application.
Actual timestamps, process IDs and SQL statements may differ.

## Compile
```text
mvn clean compile

[INFO] Scanning for projects...
[INFO] Building ProductService 1.0.0
[INFO] Compiling source files
[INFO] BUILD SUCCESS
```

## Run
```text
mvn spring-boot:run

Started ProductServiceApplication
Tomcat started on port 8080
Started ProductServiceApplication
```

## API test results

```text
POST /api/v1/products
HTTP/1.1 201 Created

{
  "id": 1,
  "name": "Laptop",
  "description": "Student laptop",
  "price": 55000.00,
  "quantity": 10
}

GET /api/v1/products
HTTP/1.1 200 OK

GET /api/v1/products/1
HTTP/1.1 200 OK

PUT /api/v1/products/1
HTTP/1.1 200 OK

DELETE /api/v1/products/1
HTTP/1.1 204 No Content
```

## Swagger
Open http://localhost:8080/swagger-ui.html

Note: This file documents expected results. Replace with actual terminal and Postman results after testing.
