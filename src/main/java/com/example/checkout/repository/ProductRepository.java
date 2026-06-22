package com.example.checkout.repository;

import com.example.checkout.domain.Money;
import com.example.checkout.domain.Product;
import com.example.checkout.dto.ProductDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class ProductRepository {
    private final ObjectMapper objectMapper;
    private final Path productsFile;

    public ProductRepository(ObjectMapper objectMapper, Path productsFile) {
        this.objectMapper = objectMapper;
        this.productsFile = productsFile;
    }

    public List<Product> findAll() {
        try {
            List<ProductDto> dtos = objectMapper.readValue(productsFile.toFile(), new TypeReference<>() {});
            return dtos.stream().map(this::toProduct).toList();
        } catch (IOException e) {
            throw new IllegalStateException("Could not read products from " + productsFile, e);
        }
    }

    public Optional<Product> findById(String productId) {
        return findAll().stream()
                .filter(product -> product.id().equals(productId))
                .findFirst();
    }

    public Map<String, Product> findAllById() {
        Map<String, Product> products = new HashMap<>();
        for (Product product : findAll()) {
            if (products.put(product.id(), product) != null) {
                throw new IllegalStateException("Duplicate product id: " + product.id());
            }
        }
        return products;
    }

    private Product toProduct(ProductDto dto) {
        return new Product(
                dto.id,
                dto.name,
                dto.category,
                Money.fromMajor(dto.price)
        );
    }
}
