package com.example.books.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public class BookRequest {

    @Schema(example = "Java Programming")
    @NotBlank
    private String title;

    @Schema(example = "James Gosling")
    @NotBlank
    private String author;

    @Schema(example = "599.0")
    @Positive
    private double price;

    @Schema(example = "9780306406157")
    @NotBlank
    private String isbn;

    // Generate getters and setters
}
