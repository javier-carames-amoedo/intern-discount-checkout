package com.example.checkout;

import com.example.checkout.config.AppConfig;
import com.example.checkout.domain.CartItem;
import com.example.checkout.domain.Receipt;
import com.example.checkout.repository.ProductRepository;
import com.example.checkout.service.CheckoutService;
import com.example.checkout.service.DiscountService;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.util.List;

public class App {
    public static void main(String[] args) {
        AppConfig config = AppConfig.fromDotEnv(Path.of(".env"));
        ObjectMapper objectMapper = new ObjectMapper();
        ProductRepository productRepository = new ProductRepository(objectMapper, config.productsFile());
        CheckoutService checkoutService = new CheckoutService(productRepository, new DiscountService());

        Receipt receipt = checkoutService.checkout(List.of(
                new CartItem("book-001", 1),
                new CartItem("coffee-001", 2)
        ));

        System.out.println("Subtotal: " + receipt.subtotal());
        System.out.println("Discounts: " + receipt.discountTotal());
        System.out.println("Total: " + receipt.total());
    }
}
