
PS C:\Projects\ProductService> mvn spring-boot:run -Dspring-boot.run.profiles=dev

[INFO] Scanning for projects...
[INFO] Building ProductService 1.0.0

 :: Spring Boot :: (v4.2.0)

2026-12-16 INFO  Starting ProductServiceApplication
2026-12-16 INFO  The following 1 profile is active: "dev"
2026-12-16 INFO  Tomcat initialized with port 8080
2026-12-16 INFO  Tomcat started on port 8080
2026-12-16 INFO  Started ProductServiceApplication

BUILD SUCCESS

===== DEVELOPMENT PROFILE =====

GET http://localhost:8080/api/products/environment

Environment: Development
Message: Running in development mode

===== PRODUCT API =====

GET http://localhost:8080/api/products

[
  {
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 55000.0
  },
  {
    "id": 2,
    "name": "Mobile",
    "category": "Electronics",
    "price": 25000.0
  },
  {
    "id": 3,
    "name": "Keyboard",
    "category": "Accessories",
    "price": 1500.0
  }
]

GET http://localhost:8080/api/products/1

{
  "id": 1,
  "name": "Laptop",
  "category": "Electronics",
  "price": 55000.0
}

GET http://localhost:8080/api/products/info

Application Name: ProductService
Default Category: Electronics
Maximum Products: 100

===== ACTUATOR HEALTH =====

GET http://localhost:8080/actuator/health

{
  "status": "UP"
}

===== PRODUCTION PROFILE =====

PS C:\Projects\ProductService> mvn spring-boot:run -Dspring-boot.run.profiles=prod

[INFO] Scanning for projects...
[INFO] Building ProductService 1.0.0

 :: Spring Boot :: (v4.2.0)

2026-12-16 INFO  Starting ProductServiceApplication
2026-12-16 INFO  The following 1 profile is active: "prod"
2026-12-16 INFO  Tomcat initialized with port 8080
2026-12-16 INFO  Tomcat started on port 8080
2026-12-16 INFO  Started ProductServiceApplication

BUILD SUCCESS

GET http://localhost:8080/api/products/environment

Environment: Production
Message: Running in production mode

===== AUTO-CONFIGURATION DEBUG REPORT =====

PS C:\Projects\ProductService> mvn spring-boot:run "-Dspring-boot.run.arguments=--debug"

============================
CONDITIONS EVALUATION REPORT
============================

Positive matches:

   DispatcherServletAutoConfiguration
   JacksonAutoConfiguration
   WebMvcAutoConfiguration
   HttpMessageConvertersAutoConfiguration
   TaskExecutionAutoConfiguration

Negative matches:

   DataSourceAutoConfiguration
   (No DataSource configuration found)

============================
APPLICATION STARTED
============================

BUILD SUCCESS
