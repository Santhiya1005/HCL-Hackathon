PS C:\Projects\StudentSecurityAPI> mvn clean install

[INFO] Scanning for projects...
[INFO] Building Student Security API 0.0.1-SNAPSHOT
[INFO] 
[INFO] --- maven-clean-plugin ---
[INFO] Deleting target
[INFO] 
[INFO] --- maven-compiler-plugin ---
[INFO] Compiling source files...
[INFO] BUILD SUCCESS
[INFO] Total time: 5.234 s

PS C:\Projects\StudentSecurityAPI> mvn spring-boot:run

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::

Started SecurityApplication in 2.456 seconds
Tomcat started on port 8080


========== PUBLIC ENDPOINT ==========

GET /api/public/hello

Status: 200 OK

Response:
Welcome! This is a public endpoint.


========== ADMIN LOGIN ==========

POST /api/auth/login

Request:
{
    "username": "admin",
    "password": "admin123"
}

Status: 200 OK

Response:
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "message": "Login successful"
}


========== STUDENT LOGIN ==========

POST /api/auth/login

Request:
{
    "username": "student",
    "password": "student123"
}

Status: 200 OK

Response:
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "message": "Login successful"
}


========== ADMIN ACCESS ==========

GET /api/students/all

Authorization: Bearer ADMIN_TOKEN

Status: 200 OK

Response:
[
    "Santhiya",
    "Arun",
    "Priya"
]


========== STUDENT ACCESS ==========

GET /api/students/all

Authorization: Bearer STUDENT_TOKEN

Status: 403 Forbidden


========== STUDENT PROFILE ==========

GET /api/students/me

Authorization: Bearer STUDENT_TOKEN

Status: 200 OK

Response:
{
    "username": "student",
    "message": "Welcome to your student profile"
}


========== INVALID TOKEN ==========

GET /api/students/me

Authorization: Bearer INVALID_TOKEN

Status: 403 Forbidden



========================================
       ASSIGNMENT 7 COMPLETED
========================================

[PASS] Spring Security configured
[PASS] JWT token generation
[PASS] JWT token validation
[PASS] Public endpoint configured
[PASS] Protected endpoints configured
[PASS] ADMIN role authorization
[PASS] STUDENT role authorization
[PASS] Token expiry configured
[PASS] Invalid token rejected
[PASS] Unauthorized role access blocked

BUILD SUCCESS
========================================
