### 1. Objective
Design RESTful APIs for the ProductService application by following REST principles, HTTP methods, resource naming conventions, status codes, idempotency, and statelessness.

### 2. Base URL

`http://localhost:8080/api/v1`

### 3. REST API Design Table

| Resource | Method | URL | Request | Response | Status Code |
|---|---|---|---|---|---|
| Products | GET | `/products` | None | List of products | 200 OK |
| Product | GET | `/products/{id}` | Product ID | Product details | 200 OK, 404 Not Found |
| Products | POST | `/products` | Product JSON | Created product | 201 Created |
| Product | PUT | `/products/{id}` | Complete product JSON | Updated product | 200 OK, 404 Not Found |
| Product | PATCH | `/products/{id}` | Fields to update | Updated product | 200 OK, 404 Not Found |
| Product | DELETE | `/products/{id}` | Product ID | No response body | 204 No Content, 404 Not Found |
| Categories | GET | `/categories` | None | List of categories | 200 OK |
| Category | GET | `/categories/{id}` | Category ID | Category details | 200 OK, 404 Not Found |
| Categories | POST | `/categories` | Category JSON | Created category | 201 Created |
| Category | DELETE | `/categories/{id}` | Category ID | No response body | 204 No Content |

### 4. Request and Response Examples

#### GET – Retrieve all products

Endpoint: `GET /api/v1/products`

Response:
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 55000
  },
  {
    "id": 2,
    "name": "Mobile",
    "category": "Electronics",
    "price": 25000
  }
]
```

Status: `200 OK`

#### GET – Retrieve product by ID

Endpoint: `GET /api/v1/products/1`

Response:
```json
{
  "id": 1,
  "name": "Laptop",
  "category": "Electronics",
  "price": 55000
}
```

Status codes:
- 200 OK – Product found.
- 404 Not Found – Product does not exist.

#### POST – Create a product

Endpoint: `POST /api/v1/products`

Request:
```json
{
  "name": "Headphones",
  "category": "Accessories",
  "price": 2000
}
```

Response:
```json
{
  "id": 4,
  "name": "Headphones",
  "category": "Accessories",
  "price": 2000
}
```

Status: `201 Created`

#### PUT – Replace a product

Endpoint: `PUT /api/v1/products/1`

Request:
```json
{
  "name": "Gaming Laptop",
  "category": "Electronics",
  "price": 75000
}
```

Response: Updated product details.

Status: `200 OK`

#### PATCH – Partially update a product

Endpoint: `PATCH /api/v1/products/1`

Request:
```json
{
  "price": 70000
}
```

Response: Updated product details with the new price.

Status: `200 OK`

#### DELETE – Delete a product

Endpoint: `DELETE /api/v1/products/1`

Response: No response body.

Status: `204 No Content`

### 5. HTTP Status Codes

| Status Code | Meaning | Usage |
|---|---|---|
| 200 | OK | Successful request |
| 201 | Created | Resource created successfully |
| 204 | No Content | Resource deleted successfully |
| 400 | Bad Request | Invalid request format |
| 401 | Unauthorized | Authentication required |
| 403 | Forbidden | Access denied |
| 404 | Not Found | Resource does not exist |
| 409 | Conflict | Duplicate resource or conflicting state |
| 422 | Unprocessable Entity | Validation failure |
| 500 | Internal Server Error | Unexpected server error |

### 6. REST Design Principles

1. **Resource-based URLs:** URLs should represent resources rather than actions.
2. **Plural nouns:** Use plural resource names such as `/products` and `/categories`.
3. **Correct HTTP methods:** Use GET, POST, PUT, PATCH, and DELETE according to their purpose.
4. **Statelessness:** Every request should contain the information required by the server to process it. The server should not depend on previous request state.
5. **Idempotency:** Repeating an idempotent request produces the same intended server state.
6. **API versioning:** Use version numbers such as `/api/v1/products`.
7. **Proper status codes:** Return meaningful HTTP status codes for success and failure.

### 7. Safe and Idempotent Methods

| HTTP Method | Safe | Idempotent |
|---|---|---|
| GET | Yes | Yes |
| POST | No | No |
| PUT | No | Yes |
| PATCH | No | Not necessarily |
| DELETE | No | Yes |

- Safe methods do not modify server resources.
- Idempotent methods have the same intended effect when repeated.

### 8. Correcting 10 Badly Designed Endpoints

| Bad Endpoint | Correct Endpoint | Reason |
|---|---|---|
| `GET /getAllProducts` | `GET /products` | Avoid action names |
| `GET /getProduct?id=5` | `GET /products/5` | Use resource identifiers |
| `GET /deleteBook?id=5` | `DELETE /books/5` | Use DELETE for deletion |
| `POST /createProduct` | `POST /products` | Use collection URL |
| `GET /updateProduct/5` | `PUT /products/5` | Use PUT for replacement |
| `POST /deleteProduct/5` | `DELETE /products/5` | Use correct HTTP method |
| `GET /product` | `GET /products` | Use plural collection names |
| `GET /products/getByCategory/electronics` | `GET /products?category=electronics` | Use query parameters for filtering |
| `GET /products/5/reviews/delete/2` | `DELETE /products/5/reviews/2` | Use nested resources |
| `GET /api/products` | `GET /api/v1/products` | Include API versioning |

### 9. Standard Error Response

Example: Product not found.

```json
{
  "timestamp": "2026-12-16T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with ID: 10",
  "path": "/api/v1/products/10"
}
```

### 10. HATEOAS Awareness

HATEOAS stands for Hypermedia as the Engine of Application State.

It allows API responses to provide links to related resources and available actions.

Example:
```json
{
  "id": 1,
  "name": "Laptop",
  "price": 55000,
  "_links": {
    "self": {
      "href": "/api/v1/products/1"
    },
    "allProducts": {
      "href": "/api/v1/products"
    }
  }
}
```

### 11. Learning Outcomes

- Understood REST architectural principles.
- Learned the purpose of HTTP methods.
- Designed resource-based API endpoints.
- Understood safe and idempotent methods.
- Learned appropriate HTTP status codes.
- Practised correcting poorly designed endpoints.
- Understood API versioning, statelessness, and HATEOAS.

### 12. Deliverable

Complete REST API design table for ProductService, including resources, methods, URLs, request examples, response examples, and status codes.
