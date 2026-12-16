## Project: ProductService

### Objective
Develop REST APIs using Spring Boot with CRUD operations and search functionality.

### Technologies
- Java 21
- Spring Boot
- Spring Web
- Maven
- Postman

### Features
- Get all products.
- Get product by ID.
- Create a product.
- Update a product.
- Delete a product.
- Search products by name.
- Filter products by category.
- In-memory data storage.

### API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/v1/products` | Get all products |
| GET | `/api/v1/products/{id}` | Get product by ID |
| POST | `/api/v1/products` | Create product |
| PUT | `/api/v1/products/{id}` | Update product |
| DELETE | `/api/v1/products/{id}` | Delete product |
| GET | `/api/v1/products/search?name=Laptop` | Search products |
| GET | `/api/v1/products?category=Electronics` | Filter products |

### Concepts Used
- REST Controller
- Request Mapping
- Path Variables
- Request Parameters
- Request and Response DTOs
- ResponseEntity
- HTTP status codes
- Location header

### Testing
All API endpoints are tested using Postman.

### Run Application

```bash
mvn spring-boot:run
```

### Learning Outcome
Learned to develop and test RESTful APIs using Spring Boot.
