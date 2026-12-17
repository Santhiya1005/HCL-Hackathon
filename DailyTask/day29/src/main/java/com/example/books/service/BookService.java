
package com.example.books.service;

import com.example.books.model.Book;
import com.example.books.model.Author;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    private final Map<Long, Book> books = new HashMap<>();
    private final Map<Long, Author> authors = new HashMap<>();

    private Long nextId = 4L;

    public BookService() {

        books.put(1L, new Book(1L, "Java Basics", "James", 450));
        books.put(2L, new Book(2L, "Spring Boot", "Robert", 550));
        books.put(3L, new Book(3L, "Python Guide", "David", 350));

        authors.put(1L, new Author(1L, "James"));
        authors.put(2L, new Author(2L, "Robert"));
        authors.put(3L, new Author(3L, "David"));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public Book getBookById(Long id) {
        return books.get(id);
    }

    public Book addBook(Book book) {
        book.setId(nextId++);
        books.put(book.getId(), book);
        return book;
    }

    public Book updateBook(Long id, Book updatedBook) {

        if (!books.containsKey(id)) {
            return null;
        }

        updatedBook.setId(id);
        books.put(id, updatedBook);

        return updatedBook;
    }

    public Book patchBook(Long id, Map<String, Object> updates) {

        Book book = books.get(id);

        if (book == null) {
            return null;
        }

        if (updates.containsKey("title")) {
            book.setTitle((String) updates.get("title"));
        }

        if (updates.containsKey("author")) {
            book.setAuthor((String) updates.get("author"));
        }

        if (updates.containsKey("price")) {
            book.setPrice(
                ((Number) updates.get("price")).doubleValue()
            );
        }

        return book;
    }

    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }

    public List<Book> getBooksByAuthor(Long authorId) {

        Author author = authors.get(authorId);

        if (author == null) {
            return null;
        }

        return books.values().stream()
                .filter(book ->
                    book.getAuthor().equalsIgnoreCase(author.getName()))
                .toList();
    }
}
