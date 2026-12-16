PS C:\ProductService> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO] Building ProductService
[INFO] --- spring-boot:run ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::

Started ProductServiceApplication
Tomcat started on port 8080
Started ProductServiceApplication in 2.5 seconds

--------------------------------------------
          PRODUCT REST API TESTING
--------------------------------------------

1. GET ALL PRODUCTS
GET http://localhost:8080/api/v1/products

Status: 200 OK

[
  {"id":1,"name":"Laptop","category":"Electronics","price":55000.0},
  {"id":2,"name":"Mobile","category":"Electronics","price":25000.0},
  {"id":3,"name":"Keyboard","category":"Accessories","price":1500.0}
]

2. GET PRODUCT BY ID
GET http://localhost:8080/api/v1/products/1

Status: 200 OK

{
  "id":1,
  "name":"Laptop",
  "category":"Electronics",
  "price":55000.0
}

3. CREATE PRODUCT
POST http://localhost:8080/api/v1/products

Request:
{
  "name":"Headphones",
  "category":"Accessories",
  "price":2000
}

Status: 201 Created

Response:
{
  "id":4,
  "name":"Headphones",
  "category":"Accessories",
  "price":2000.0
}

Response Header:
Location: http://localhost:8080/api/v1/products/4

4. UPDATE PRODUCT
PUT http://localhost:8080/api/v1/products/1

Status: 200 OK

{
  "id":1,
  "name":"Gaming Laptop",
  "category":"Electronics",
  "price":75000.0
}

5. SEARCH PRODUCTS
GET http://localhost:8080/api/v1/products/search?name=Laptop

Status: 200 OK

[
  {
    "id":1,
    "name":"Gaming Laptop",
    "category":"Electronics",
    "price":75000.0
  }
]

6. FILTER PRODUCTS BY CATEGORY
GET http://localhost:8080/api/v1/products?category=Electronics

Status: 200 OK

[
  {
    "id":1,
    "name":"Gaming Laptop",
    "category":"Electronics",
    "price":75000.0
  },
  {
    "id":2,
    "name":"Mobile",
    "category":"Electronics",
    "price":25000.0
  }
]

7. DELETE PRODUCT
DELETE http://localhost:8080/api/v1/products/1

Status: 204 No Content

Product deleted successfully.

--------------------------------------------
          ALL API TESTS COMPLETED
--------------------------------------------
