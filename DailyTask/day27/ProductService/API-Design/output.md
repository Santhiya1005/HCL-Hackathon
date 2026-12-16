PS C:\ProductService> tree API-Design /F

API-Design
    README.md
    output.txt

PS C:\ProductService> Get-Content API-Design\README.md

DAY 27 - REST DESIGN PRINCIPLES

Project: ProductService

Base URL:
http://localhost:8080/api/v1

API ENDPOINTS:

GET     /products
GET     /products/{id}
POST    /products
PUT     /products/{id}
PATCH   /products/{id}
DELETE  /products/{id}

REST PRINCIPLES:
[PASS] Resource-based URLs
[PASS] Plural resource names
[PASS] Correct HTTP methods
[PASS] Statelessness
[PASS] Idempotency
[PASS] API versioning
[PASS] HTTP status codes
[PASS] HATEOAS awareness

BAD ENDPOINT REVIEW:
10 endpoints reviewed
10 endpoints corrected

PS C:\ProductService>
