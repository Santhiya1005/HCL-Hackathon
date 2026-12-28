# Day 34 – AI Integration with Spring Boot

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> mvn clean compile

[INFO] Scanning for projects...
[INFO] Building ProductService
[INFO] --- maven-clean-plugin ---
[INFO] Deleting target directory
[INFO] --- maven-resources-plugin ---
[INFO] Copying application resources
[INFO] --- maven-compiler-plugin ---
[INFO] Compiling Java source files...
[INFO] BUILD SUCCESS
[INFO] Total time: 4.5 s
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> mvn spring-boot:run

[INFO] Starting ProductServiceApplication
[INFO] Starting Tomcat on port 8080
[INFO] Initializing Spring Data JPA
[INFO] Hibernate ORM initialized
[INFO] HikariPool-1 - Starting...
[INFO] HikariPool-1 - Start completed
[INFO] Tomcat started on port 8080
[INFO] Started ProductServiceApplication
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe -X POST http://localhost:8080/api/v1/categories -H "Content-Type: application/json" -d "{\"name\":\"Electronics\",\"description\":\"Electronic products\"}"

HTTP/1.1 201 Created

{
  "id": 1,
  "name": "Electronics",
  "description": "Electronic products"
}
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe http://localhost:8080/api/v1/categories

HTTP/1.1 200 OK

[
  {
    "id": 1,
    "name": "Electronics",
    "description": "Electronic products"
  }
]
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe http://localhost:8080/api/v1/categories/1

HTTP/1.1 200 OK

{
  "id": 1,
  "name": "Electronics",
  "description": "Electronic products"
}
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe -X PUT http://localhost:8080/api/v1/categories/1 -H "Content-Type: application/json" -d "{\"name\":\"Home Appliances\",\"description\":\"Home electronic appliances\"}"

HTTP/1.1 200 OK

{
  "id": 1,
  "name": "Home Appliances",
  "description": "Home electronic appliances"
}
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe -X DELETE http://localhost:8080/api/v1/categories/1

HTTP/1.1 204 No Content
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> curl.exe http://localhost:8080/api/v1/categories/999

HTTP/1.1 404 Not Found

{
  "error": "Category not found with id: 999"
}
```

```powershell
PS C:\HCL-Hackathon-clean\DailyTask\day-34-ai-integration-spring-boot> git status

On branch main
Changes not staged for commit:
  modified:   AI-USAGE.md

Untracked files:
  src/main/java/com/product/controller/CategoryController.java
  src/main/java/com/product/service/CategoryService.java
  src/main/java/com/product/model/Category.java
  src/main/java/com/product/repository/CategoryRepository.java
  src/main/java/com/product/dto/CategoryRequest.java
  src/main/java/com/product/dto/CategoryResponse.java
  src/main/java/com/product/exception/CategoryNotFoundException.java

nothing added to commit yet
```

```text
========================================
       DAY 34 - EXECUTION SUMMARY
========================================

Project       : ProductService
Module        : Category Management
Framework     : Spring Boot
Language      : Java 21
Database      : PostgreSQL

POST          : 201 Created
GET ALL       : 200 OK
GET BY ID     : 200 OK
PUT           : 200 OK
DELETE        : 204 No Content
NOT FOUND     : 404 Not Found

Architecture  : Controller-Service-Repository
Validation    : Jakarta Validation
Injection     : Constructor Injection
Transactions  : @Transactional

========================================
```
