package com.example.checkout.domain;

public record Product(String id, String name, String category, Money taxIncludedPrice) {
    public Product {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Product id is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name is required");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Product category is required");
        }
        if (taxIncludedPrice == null) {
            throw new IllegalArgumentException("Product price is required");
        }
    }
}
