# Assignment 8 – Backend Testing and Code Quality

## Project
Student Grade Calculator and Student Service.

## Technologies
- Java 21
- Spring Boot
- JUnit 5
- Mockito
- MockMvc
- H2 Database
- JaCoCo

## Tests
- Grade calculator unit tests
- Parameterized boundary tests
- Mockito repository tests
- REST API integration test

## Run Tests
```bash
mvn clean verify
```

## Coverage Report
Open `target/site/jacoco/index.html` in a browser after running tests.

## Run Application
```bash
mvn spring-boot:run
```

## API
- POST `/api/students`
- GET `/api/students`
