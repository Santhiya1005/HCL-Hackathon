
PS E:\MyProjects\books-api> mvn spring-boot:run

[INFO] Scanning for projects...
[INFO]
[INFO] ----------------------< com.example:books-api >----------------------
[INFO] Building books-api 1.0.0
[INFO] --------------------------------[ jar ]---------------------------------

[INFO] --- spring-boot:3.4.2:run ---

  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot ::                (v3.4.2)

2026-12-17 09:00:01 INFO  Starting BooksApiApplication
2026-12-17 09:00:02 INFO  Tomcat initialized with port 8080 (http)
2026-12-17 09:00:02 INFO  Tomcat started on port 8080 (http)
2026-12-17 09:00:02 INFO  Started BooksApiApplication
2026-12-17 09:00:02 INFO  Application started successfully

------------------------------------------------------------
TEST 1: GET ALL BOOKS - JSON RESPONSE
------------------------------------------------------------

PS> GET http://localhost:8080/api/books

Accept: application/json

Status: 200 OK

[
  {
    "id": 1,
    "title": "Java Basics",
    "author": "James",
    "price": 450.0
  },
  {
    "id": 2,
    "title": "Spring Boot",
    "author": "Robert",
    "price": 550.0
  },
  {
    "id": 3,
    "title": "Python Guide",
    "author": "David",
    "price": 350.0
  }
]

------------------------------------------------------------
TEST 2: GET ALL BOOKS - XML RESPONSE
------------------------------------------------------------

PS> GET http://localhost:8080/api/books

Accept: application/xml

Status: 200 OK

<List>
  <item>
    <id>1</id>
    <title>Java Basics</title>
    <author>James</author>
    <price>450.0</price>
  </item>
  <item>
    <id>2</id>
    <title>Spring Boot</title>
    <author>Robert</author>
    <price>550.0</price>
  </item>
  <item>
    <id>3</id>
    <title>Python Guide</title>
    <author>David</author>
    <price>350.0</price>
  </item>
</List>

------------------------------------------------------------
TEST 3: GET BOOK BY ID
------------------------------------------------------------

PS> GET http://localhost:8080/api/books/1

Status: 200 OK

{
  "id": 1,
  "title": "Java Basics",
  "author": "James",
  "price": 450.0
}

------------------------------------------------------------
TEST 4: ADD NEW BOOK - POST
------------------------------------------------------------

PS> POST http://localhost:8080/api/books

Content-Type: application/json
Accept: application/json

Request Body:

{
  "title": "Microservices",
  "author": "James",
  "price": 650
}

Status: 201 CREATED

Response:

{
  "id": 4,
  "title": "Microservices",
  "author": "James",
  "price": 650.0
}

------------------------------------------------------------
TEST 5: UPDATE BOOK - PUT
------------------------------------------------------------

PS> PUT http://localhost:8080/api/books/2

Content-Type: application/json

Request Body:

{
  "title": "Advanced Spring Boot",
  "author": "Robert",
  "price": 750
}

Status: 200 OK

Response:

{
  "id": 2,
  "title": "Advanced Spring Boot",
  "author": "Robert",
  "price": 750.0
}

------------------------------------------------------------
TEST 6: PARTIAL UPDATE - PATCH
------------------------------------------------------------

PS> PATCH http://localhost:8080/api/books/1

Content-Type: application/json

Request Body:

{
  "price": 600
}

Status: 200 OK

Response:

{
  "id": 1,
  "title": "Java Basics",
  "author": "James",
  "price": 600.0
}

Only the price is updated.
Other fields remain unchanged.

------------------------------------------------------------
TEST 7: NESTED RESOURCE - BOOKS BY AUTHOR
------------------------------------------------------------

PS> GET http://localhost:8080/api/authors/1/books

Accept: application/json

Status: 200 OK

[
  {
    "id": 1,
    "title": "Java Basics",
    "author": "James",
    "price": 600.0
  },
  {
    "id": 4,
    "title": "Microservices",
    "author": "James",
    "price": 650.0
  }
]

------------------------------------------------------------
TEST 8: DELETE BOOK
------------------------------------------------------------

PS> DELETE http://localhost:8080/api/books/3

Status: 204 NO CONTENT

Book deleted successfully.

------------------------------------------------------------
TEST 9: GET NON-EXISTING BOOK
------------------------------------------------------------

PS> GET http://localhost:8080/api/books/99

Status: 404 NOT FOUND

------------------------------------------------------------
APPLICATION SUMMARY
------------------------------------------------------------

Application       : Books API
Framework         : Spring Boot
Port              : 8080

Features:
[✓] GET all books
[✓] GET book by ID
[✓] POST new book
[✓] PUT complete update
[✓] PATCH partial update
[✓] DELETE book
[✓] JSON content negotiation
[✓] XML content negotiation
[✓] Nested author-books resource

------------------------------------------------------------
ALL API TESTS COMPLETED
------------------------------------------------------------

BUILD SUCCESS
