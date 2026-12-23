
## Project Description
A Books REST API developed using Spring Boot, Spring Data JPA, MySQL, and Flyway.

This project replaces in-memory storage with MySQL database storage.

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- MySQL
- Flyway
- Maven
- Postman

## Features
- Add a book
- Get all books
- Get book by ID
- Update a book
- Delete a book
- Search books by author
- Find books above a given price
- Store data permanently using MySQL

## JPA Concepts Used
- @Entity
- @Id
- @GeneratedValue
- JpaRepository
- Derived Query Methods
- @Query (JPQL)
- Flyway Migration

## Database Configuration
Create a database named `books_db` in MySQL.

Update the MySQL username and password in `application.properties`.

## Run the Application

```bash
mvn spring-boot:run
```

Application URL: `http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/books | Add book |
| GET | /api/books | Get all books |
| GET | /api/books/{id} | Get book by ID |
| PUT | /api/books/{id} | Update book |
| DELETE | /api/books/{id} | Delete book |
| GET | /api/books/search?author=james | Search by author |
| GET | /api/books/above-price?price=500 | Find books above price |

## Expected Result
Book records are stored in MySQL and remain available even after restarting the application.
