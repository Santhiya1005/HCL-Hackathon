PS C:\Users\Janarthan S\day38> mvn clean compile

[INFO] Scanning for projects...
[INFO]
[INFO] ----------------< com.day38:jwt-authentication >----------------
[INFO] Building Day 38 JWT Authentication 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- maven-clean-plugin ---
[INFO] Deleting target
[INFO]
[INFO] --- maven-resources-plugin ---
[INFO] Copying resources
[INFO]
[INFO] --- maven-compiler-plugin ---
[INFO] Compiling source files with javac [debug release 21]
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time: 5.321 s
[INFO] ------------------------------------------------------------------------


PS C:\Users\Janarthan S\day38> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO] Building Day 38 JWT Authentication 1.0.0
[INFO]
[INFO] Starting JwtAuthApplication
[INFO] Tomcat initialized with port 8080 (http)
[INFO] Starting service [Tomcat]
[INFO] Starting Servlet engine: [Apache Tomcat]
[INFO] HikariPool-1 - Starting...
[INFO] HikariPool-1 - Start completed.
[INFO] Started JwtAuthApplication in 5.2 seconds

PS C:\Users\Janarthan S> $body = @{
>> username = "student"
>> password = "student123"
>> } | ConvertTo-Json

PS C:\Users\Janarthan S> $login = Invoke-RestMethod `
>> -Uri "http://localhost:8080/auth/login" `
>> -Method Post `
>> -ContentType "application/json" `
>> -Body $body

PS C:\Users\Janarthan S> $login.tokenType
Bearer

PS C:\Users\Janarthan S> $login.expiresInSeconds
300

PS C:\Users\Janarthan S> $login.accessToken
eyJhbGciOiJIUzI1NiJ9...

PS C:\Users\Janarthan S> $login.refreshToken
<refresh-token>

  PS C:\Users\Janarthan S> $book = @{
>> title = "Spring Security"
>> author = "John Smith"
>> } | ConvertTo-Json

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Method Post `
>> -Headers @{ Authorization = "Bearer $($login.accessToken)" } `
>> -ContentType "application/json" `
>> -Body $book

id            : 1
title         : Spring Security
author        : John Smith
ownerUsername : student

PS C:\Users\Janarthan S> $book = @{
>> title = "Spring Security"
>> author = "John Smith"
>> } | ConvertTo-Json

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Method Post `
>> -Headers @{ Authorization = "Bearer $($login.accessToken)" } `
>> -ContentType "application/json" `
>> -Body $book

id            : 1
title         : Spring Security
author        : John Smith
ownerUsername : student

PS C:\Users\Janarthan S> $refreshBody = @{
>> refreshToken = $login.refreshToken
>> } | ConvertTo-Json

PS C:\Users\Janarthan S> $newTokens = Invoke-RestMethod `
>> -Uri "http://localhost:8080/auth/refresh" `
>> -Method Post `
>> -ContentType "application/json" `
>> -Body $refreshBody

PS C:\Users\Janarthan S> $newTokens.tokenType
Bearer

PS C:\Users\Janarthan S> $newTokens.expiresInSeconds
300

PS C:\Users\Janarthan S> $tamperedToken = $newTokens.accessToken + "abc"

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Headers @{ Authorization = "Bearer $tamperedToken" }

Invoke-RestMethod : Response status code does not indicate success:
401 (Unauthorized).

PS C:\Users\Janarthan S> $logoutBody = @{
>> refreshToken = $newTokens.refreshToken
>> } | ConvertTo-Json

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/auth/logout" `
>> -Method Post `
>> -ContentType "application/json" `
>> -Body $logoutBody

message
-------
Logged out successfully

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/auth/refresh" `
>> -Method Post `
>> -ContentType "application/json" `
>> -Body $logoutBody

Invoke-RestMethod : Response status code does not indicate success:
401 (Unauthorized).

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books/1" `
>> -Headers @{ Authorization = "Bearer $($student2.accessToken)" }

Invoke-RestMethod : Response status code does not indicate success:
403 (Forbidden).
