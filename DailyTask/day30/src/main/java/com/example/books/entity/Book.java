package com.example.books.entity;

public class Book {

    private Long id;
    private String title;
    private String author;
    private double price;
    private String isbn;

    public Book(Long id, String title, String author,
                double price, String isbn) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public String getIsbn() {
        return isbn;
    }
}
