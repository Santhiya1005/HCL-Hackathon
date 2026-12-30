package com.day37.books.service;

import com.day37.books.entity.Book;
import com.day37.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Book getBook(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public Book addBook(Book book) {
        book.setTitle(book.getTitle());
        return repository.save(book);
    }

    public Book updateBook(Long id, Book updatedBook) {
        Book book = getBook(id);
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        return repository.save(book);
    }

    public void deleteBook(Long id) {
        repository.delete(getBook(id));
    }
}
