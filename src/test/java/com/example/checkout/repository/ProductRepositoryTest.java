package com.example.checkout.repository;

import com.example.checkout.domain.Money;
import com.example.checkout.domain.Product;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ProductRepositoryTest {
    @Test
    void loadsProductsFromJson() {
        ProductRepository repository = new ProductRepository(new ObjectMapper(), Path.of("src/test/resources/test-products.json"));

        List<Product> products = repository.findAll();

        assertThat(products).extracting(Product::id).containsExactly("book", "snack");
        assertThat(products.get(0).price()).isEqualTo(Money.fromMajor("10.00"));
        assertThat(products.get(0).category()).isEqualTo("books");
    }
}
