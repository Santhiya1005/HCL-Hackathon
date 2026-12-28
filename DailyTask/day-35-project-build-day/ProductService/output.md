# Day 35 – Project Build Day Output

## 1. Compile and Test

```powershell
PS C:\HCL-Hackathon-clean> cd DailyTask\day-35-project-build-day\ProductService

PS ...\ProductService> mvn clean test

[INFO] Scanning for projects...
[INFO] Building ProductService 1.0.0
[INFO] 
[INFO] --- maven-clean-plugin ---
[INFO] Deleting target directory
[INFO]
[INFO] --- maven-compiler-plugin ---
[INFO] Compiling source files...
[INFO]
[INFO] --- maven-surefire-plugin ---
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
[INFO]
[INFO] BUILD SUCCESS
```

## 2. Start Spring Boot Application

```powershell
PS ...\ProductService> mvn spring-boot:run

[INFO] Starting ProductServiceApplication
[INFO] Tomcat initialized with port 8080
[INFO] Starting service on port 8080
[INFO] Started ProductServiceApplication
```

## 3. Test API Endpoints

### Create Product – POST

```http
POST http://localhost:8080/api/v1/products
Content-Type: application/json
```

Request:
```json
{
  "name": "Laptop",
  "description": "HP Laptop",
  "price": 55000,
  "quantity": 10
}
```

Expected response:
```json
{
  "id": 1,
  "name": "Laptop",
  "description": "HP Laptop",
  "price": 55000.0,
  "quantity": 10
}
```

Status: `201 Created`

### Get All Products – GET

```http
GET http://localhost:8080/api/v1/products
```

Expected response:
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "description": "HP Laptop",
    "price": 55000.0,
    "quantity": 10
  }
]
```

Status: `200 OK`

### Get Product by ID – GET

```http
GET http://localhost:8080/api/v1/products/1
```

Status: `200 OK`

### Update Product – PUT

```http
PUT http://localhost:8080/api/v1/products/1
Content-Type: application/json
```

Request:
```json
{
  "name": "HP Victus",
  "description": "Gaming Laptop",
  "price": 65000,
  "quantity": 8
}
```

Status: `200 OK`

### Delete Product – DELETE

```http
DELETE http://localhost:8080/api/v1/products/1
```

Status: `204 No Content`

## 4. Swagger API Documentation

Open in browser:

```text
http://localhost:8080/swagger-ui.html
```

Expected:
```text
Swagger UI loaded successfully.
Product CRUD endpoints displayed.
```

## 5. Validation Test

Request with invalid product data:

```json
{
  "name": "",
  "description": "Test",
  "price": -100,
  "quantity": -5
}
```

Expected:
```text
HTTP/1.1 400 Bad Request
Validation error returned.
```

## 6. Final Result

```text
Project          : ProductService
Framework        : Spring Boot
Database         : PostgreSQL
ORM              : Spring Data JPA
API              : REST
Documentation    : Swagger / OpenAPI
Validation       : Jakarta Validation
Transaction      : @Transactional

CRUD Operations  : Implemented
Request Validation: Implemented
Exception Handling: Implemented
API Documentation : Configured

BUILD STATUS     : SUCCESS (expected)
```
