  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/

 :: Spring Boot :: 

Started BooksApplication in 2.456 seconds

POST /api/books
201 CREATED

POST /api/books
400 BAD REQUEST

Validation Failed
- title: Book title is required
- author: Author name is required
- price: Price must be greater than zero
- isbn: Invalid ISBN format
