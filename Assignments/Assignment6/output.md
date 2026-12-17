
PS E:\MyProjects\jwt-security-lab> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO] Building jwt-security-lab 1.0.0
[INFO] BUILD SUCCESS

  :: Spring Boot :: (v3.4.2)

INFO  Tomcat initialized with port 8080
INFO  Tomcat started on port 8080
INFO  Started SecurityLabApplication

--------------------------------------------------
TEST 1: PUBLIC HEALTH ENDPOINT
--------------------------------------------------

PS> GET http://localhost:8080/api/health

Status: 200 OK

Application is running!


--------------------------------------------------
TEST 2: AUTHENTICATED ENDPOINT (USER)
--------------------------------------------------

PS> GET http://localhost:8080/api/profile

Username: student
Password: user123

Status: 200 OK

Welcome! You are authenticated.


--------------------------------------------------
TEST 3: ADMIN ENDPOINT (USER ROLE)
--------------------------------------------------

PS> GET http://localhost:8080/api/admin

Username: student
Password: user123

Status: 403 FORBIDDEN


--------------------------------------------------
TEST 4: ADMIN ENDPOINT (ADMIN ROLE)
--------------------------------------------------

PS> GET http://localhost:8080/api/admin

Username: admin
Password: admin123

Status: 200 OK

Welcome Admin! Access granted.


--------------------------------------------------
JWT TOKEN INSPECTION
--------------------------------------------------

JWT Structure:

xxxxx.yyyyy.zzzzz

1. HEADER
{
  "alg": "HS256",
  "typ": "JWT"
}

2. PAYLOAD / CLAIMS
{
  "sub": "student",
  "role": "USER",
  "iat": 1765000000,
  "exp": 1765003600
}

3. SIGNATURE
HMAC SHA256

--------------------------------------------------
ALL TESTS COMPLETED
--------------------------------------------------

BUILD SUCCESS
