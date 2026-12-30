PS C:\Users\Janarthan S\day37> mvn clean compile

[INFO] Scanning for projects...
[INFO]
[INFO] -------------------< com.day37:books-security >-------------------
[INFO] Building Books Security 1.0.0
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
[INFO] Total time:  5.124 s
[INFO] ------------------------------------------------------------------------


PS C:\Users\Janarthan S\day37> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO] Building Books Security 1.0.0
[INFO]
[INFO] Starting BooksApplication
[INFO] Tomcat initialized with port 8080 (http)
[INFO] Starting service [Tomcat]
[INFO] Starting Servlet engine: [Apache Tomcat]
[INFO] HikariPool-1 - Starting...
[INFO] HikariPool-1 - Start completed.
[INFO] Started BooksApplication in 4.8 seconds

PS C:\Users\Janarthan S> Invoke-RestMethod http://localhost:8080/api/books

Invoke-RestMethod : Response status code does not indicate success:
401 (Unauthorized).

PS C:\Users\Janarthan S> $credential = [Convert]::ToBase64String(
>> [Text.Encoding]::ASCII.GetBytes("student:student123")
>> )

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Headers @{ Authorization = "Basic $credential" }

id title          author
-- -----          ------

PS C:\Users\Janarthan S> $credential = [Convert]::ToBase64String(
>> [Text.Encoding]::ASCII.GetBytes("admin:admin123")
>> )

PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Headers @{ Authorization = "Basic $credential" }

id title          author
-- -----          ------


PS C:\Users\Janarthan S> Invoke-RestMethod `
>> -Uri "http://localhost:8080/api/books" `
>> -Method Post `
>> -Headers @{ Authorization = "Basic $credential" } `
>> -ContentType "application/json" `
>> -Body '{"title":"Java Basics","author":"James"}'

Invoke-RestMethod : Response status code does not indicate success:
403 (Forbidden).
