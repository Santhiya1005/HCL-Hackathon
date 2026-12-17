# JWT Security Lab

## Description
A Spring Boot project demonstrating authentication, role-based authorization, and JWT structure.

## Technologies
- Java 21
- Spring Boot
- Spring Security
- Maven

## Features
- Public health endpoint
- Authenticated profile endpoint
- USER and ADMIN roles
- Admin-only endpoint
- JWT Header, Claims and Signature inspection

## Run the Project
```bash
mvn spring-boot:run
```

## Endpoints
- GET `/api/health`
- GET `/api/profile`
- GET `/api/admin`

## Test Credentials

| Role | Username | Password |
|---|---|---|
| USER | student | user123 |
| ADMIN | admin | admin123 |
