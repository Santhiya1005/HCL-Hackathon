package com.day38.auth.controller;

import com.day38.auth.dto.BookRequest;
import com.day38.auth.entity.Book;
import com.day38.auth.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> getBooks(Authentication auth) {
        return service.findAll(auth);
    }

    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id, Authentication auth) {
        return service.findById(id, auth);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book createBook(
            @Valid @RequestBody BookRequest request, Authentication auth) {
        return service.create(request, auth);
    }

    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request,
            Authentication auth) {
        return service.update(id, request, auth);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> deleteBook(
            @PathVariable Long id, Authentication auth) {
        service.delete(id, auth);
        return Map.of("message", "Book deleted successfully");
    }
}
