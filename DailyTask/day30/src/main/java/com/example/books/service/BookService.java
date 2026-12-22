package com.example.books.service;

import com.example.books.dto.BookRequest;
import com.example.books.dto.BookResponse;
import com.example.books.entity.Book;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    private Long nextId = 1L;

    public BookResponse addBook(BookRequest request) {

        Book book = new Book(
                nextId++,
                request.getTitle(),
                request.getAuthor(),
                request.getPrice(),
                request.getIsbn()
        );

        books.add(book);

        return convertToResponse(book);
    }

    public List<BookResponse> getAllBooks() {

        return books.stream()
                .map(this::convertToResponse)
                .toList();
    }

    private BookResponse convertToResponse(Book book) {

        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getPrice(),
                book.getIsbn()
        );
    }
}
