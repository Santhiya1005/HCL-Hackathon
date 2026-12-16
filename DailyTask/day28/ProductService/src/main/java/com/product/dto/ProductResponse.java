package com.product.dto;

public record ProductResponse(
        int id,
        String name,
        String category,
        double price
) {
}
