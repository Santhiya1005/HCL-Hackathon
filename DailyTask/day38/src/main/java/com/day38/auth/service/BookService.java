package com.day38.auth.service;

import com.day38.auth.dto.BookRequest;
import com.day38.auth.entity.Book;
import com.day38.auth.repository.BookRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll(Authentication auth) {
        if (isAdmin(auth)) {
            return repository.findAll();
        }
        return repository.findByOwnerUsername(auth.getName());
    }

    public Book findById(Long id, Authentication auth) {
        Book book = getBook(id);
        checkOwnership(book, auth);
        return book;
    }

    public Book create(BookRequest request, Authentication auth) {
        Book book = new Book();
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setOwnerUsername(auth.getName());
        return repository.save(book);
    }

    public Book update(Long id, BookRequest request, Authentication auth) {
        Book book = getBook(id);
        checkOwnership(book, auth);
        book.setTitle(request.title());
        book.setAuthor(request.author());
        return repository.save(book);
    }

    public void delete(Long id, Authentication auth) {
        Book book = getBook(id);
        checkOwnership(book, auth);
        repository.delete(book);
    }

    private Book getBook(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Book not found"));
    }

    private void checkOwnership(Book book, Authentication auth) {
        if (!isAdmin(auth) && !book.getOwnerUsername().equals(auth.getName())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You cannot access another user's book");
        }
    }

    private boolean isAdmin(Authentication auth) {
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
