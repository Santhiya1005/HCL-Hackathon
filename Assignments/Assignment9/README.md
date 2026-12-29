# Logging and Monitoring Lab

## Technologies
- Java 21
- Spring Boot
- Maven
- SLF4J and Logback
- Spring Boot Actuator

## Features
1. SLF4J application logging.
2. INFO, DEBUG, WARN and ERROR log levels.
3. Correlation ID using MDC.
4. Sensitive information is excluded from logs.
5. Actuator health and metrics endpoints.

## Run Application

mvn spring-boot:run

## API Endpoints

POST /api/tasks

GET /api/tasks/1

GET /api/tasks/500

GET /actuator/health

GET /actuator/metrics

## Test Request

POST http://localhost:8080/api/tasks

Body:
{
  "name": "Spring Boot Logging"
}

## Correlation ID

Check the X-Correlation-ID response header.
