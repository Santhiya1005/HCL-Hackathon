
# ProductService - Spring Boot Fundamentals

## Project Description

ProductService is a Spring Boot application developed to demonstrate Spring Boot fundamentals, including auto-configuration, starters, layered architecture, externalized configuration, configuration properties, and environment-based profiles.

The application provides REST APIs to manage products and supports separate development and production configurations.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring Web
- Spring Boot Actuator
- Spring Boot DevTools
- YAML Configuration
- REST API

## Project Structure

```text
ProductService/
│
├── src/main/java/com/product/
│   ├── ProductServiceApplication.java
│   │
│   ├── controller/
│   │   └── ProductController.java
│   │
│   ├── service/
│   │   └── ProductService.java
│   │
│   ├── model/
│   │   └── Product.java
│   │
│   └── config/
│       └── ProductProperties.java
│
├── src/main/resources/
│   ├── application.yml
│   ├── application-dev.yml
│   └── application-prod.yml
│
└── pom.xml
```

## Concepts Implemented

### 1. Spring Boot Auto-Configuration

Spring Boot automatically configures application components based on the dependencies available in the classpath.

`@SpringBootApplication` enables:
- Auto-configuration
- Component scanning
- Spring configuration

### 2. Spring Boot Starters

The project uses:
- Spring Web for REST API development.
- Spring Boot Actuator for application monitoring.
- Spring Boot DevTools for development support.
- Spring Boot Configuration Processor for configuration metadata.

### 3. Layered Architecture

The application follows a layered structure:

- **Controller Layer:** Handles HTTP requests and responses.
- **Service Layer:** Contains product business logic.
- **Model Layer:** Represents product data.
- **Config Layer:** Manages externalized configuration properties.

### 4. Externalized Configuration

Application settings are maintained in YAML files instead of hardcoding them in Java classes.

Three properties are configured:

- Application name
- Default product category
- Maximum products allowed

### 5. Configuration Properties

`@ConfigurationProperties(prefix = "app.product")` binds YAML configuration values to the ProductProperties Java class.

### 6. Spring Profiles

The application supports separate environments.

**Development Profile (application-dev.yml)**
- Environment: Development
- Logging level: DEBUG

**Production Profile (application-prod.yml)**
- Environment: Production
- Logging level: INFO

Profiles can be switched without modifying Java code.

### 7. Actuator

Spring Boot Actuator provides application monitoring.

Health endpoint:

```text
http://localhost:8080/actuator/health
```

Expected response:

```json
{
  "status": "UP"
}
```

### 8. Auto-Configuration Report

The application can be started with `--debug` to display the condition evaluation report.

This report shows positive and negative auto-configuration matches.

## REST API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | Retrieve all products |
| GET | /api/products/{id} | Retrieve product by ID |
| POST | /api/products | Add a new product |
| GET | /api/products/info | Display application settings |
| GET | /api/products/environment | Display active environment |

## How to Run

### Prerequisites

- Java 21 or later
- Maven
- IntelliJ IDEA or another Java IDE

### 1. Clone the Repository

```bash
git clone <repository-url>
```

### 2. Navigate to Project

```bash
cd ProductService
```

### 3. Run Development Profile

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 4. Run Production Profile

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

### 5. Run Auto-Configuration Debug Report

```bash
mvn spring-boot:run "-Dspring-boot.run.arguments=--debug"
```

## Sample Product Data

| ID | Product Name | Category | Price |
|---|---|---|---:|
| 1 | Laptop | Electronics | 55000 |
| 2 | Mobile | Electronics | 25000 |
| 3 | Keyboard | Accessories | 1500 |

## Learning Outcomes

- Understanding Spring Boot auto-configuration.
- Working with Spring Boot starters.
- Implementing layered architecture.
- Building REST APIs.
- Externalizing application configuration.
- Using `@ConfigurationProperties`.
- Managing development and production profiles.
- Monitoring applications using Actuator.
- Understanding auto-configuration condition reports.

