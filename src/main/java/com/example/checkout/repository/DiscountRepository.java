package com.example.checkout.repository;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.Map;

public class DiscountRepository {
    private final ObjectMapper objectMapper;
    private final Path discountsFile;

    public DiscountRepository(ObjectMapper objectMapper, Path discountsFile) {
        this.objectMapper = objectMapper;
        this.discountsFile = discountsFile;
    }

    public Map<String, Integer> loadCategoryDiscounts() {
        // Candidate task: read discountsFile and return valid active discounts by category.
        // Use lower-case category keys so matching is case-insensitive.
        // If several discounts apply to the same category, keep the highest valid percent.
        return Map.of();
    }
}
