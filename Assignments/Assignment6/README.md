# JWT Security Lab

## Objective
To implement authentication and role-based authorization using Spring Boot and Spring Security.

## Technologies Used
- Java 21
- Spring Boot
- Spring Security
- Maven
- JWT
- Postman

## Exercises
1. Configure a public health endpoint.
2. Configure an authenticated endpoint.
3. Create two roles: USER and ADMIN.
4. Restrict the admin endpoint to the ADMIN role.
5. Inspect a sample JWT and identify its Header, Claims and Signature.

## API Endpoints

| Method | Endpoint | Access |
|---|---|---|
| GET | `/api/health` | Public |
| GET | `/api/profile` | Authenticated |
| GET | `/api/admin` | ADMIN only |

## Test Credentials

| Role | Username | Password |
|---|---|---|
| USER | student | user123 |
| ADMIN | admin | admin123 |

## Expected Results
- Public endpoint returns 200 OK.
- Authenticated endpoint requires valid credentials.
- USER accessing admin endpoint returns 403 Forbidden.
- ADMIN accessing admin endpoint returns 200 OK.

## JWT Structure
A JWT contains three parts:
1. Header – token type and algorithm.
2. Payload – claims such as username, role and expiration.
3. Signature – verifies token integrity.

## Run the Application

```bash
mvn spring-boot:run
```

Application URL: `http://localhost:8080`

## Conclusion
Successfully demonstrated public access, authentication, role-based authorization and JWT structure inspection using Spring Security.

Note: The current endpoint implementation uses HTTP Basic authentication. Full JWT Bearer authentication requires token generation and filter registration.
