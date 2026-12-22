package com.example.books.dto;

import com.example.books.validation.ValidIsbn;
import jakarta.validation.constraints.*;

public class BookRequest {

    @NotBlank(message = "Book title is required")
    @Size(min = 2, max = 100,
          message = "Title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Author name is required")
    private String author;

    @Positive(message = "Price must be greater than zero")
    private double price;

    @NotBlank(message = "ISBN is required")
    @ValidIsbn
    private String isbn;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
