package com.product.dto;

public record ProductRequest(
        String name,
        String category,
        double price
) {
}
