package com.example.checkout.service;

import com.example.checkout.domain.CartItem;
import com.example.checkout.domain.Money;
import com.example.checkout.domain.Product;
import com.example.checkout.domain.Receipt;
import com.example.checkout.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CheckoutService {
    private final ProductRepository productRepository;
    private final DiscountService discountService;

    public CheckoutService(ProductRepository productRepository, DiscountService discountService) {
        this.productRepository = productRepository;
        this.discountService = discountService;
    }

    public Receipt checkout(List<CartItem> cartItems) {
        Map<String, Product> products = productRepository.findAllById();
        List<Receipt.Line> lines = new ArrayList<>();
        Money subtotal = Money.zero();
        Money discountTotal = Money.zero();

        for (CartItem item : cartItems) {
            Product product = products.get(item.productId());
            if (product == null) {
                throw new IllegalArgumentException("Unknown product: " + item.productId());
            }

            Money lineTotal = product.price().multiply(item.quantity());
            Money discount = discountService.discountFor(product, item.quantity());

            subtotal = subtotal.plus(lineTotal);
            discountTotal = discountTotal.plus(discount);
            lines.add(new Receipt.Line(product.id(), product.name(), item.quantity(), product.price(), lineTotal.minus(discount)));
        }

        return new Receipt(List.copyOf(lines), subtotal, discountTotal, subtotal.minus(discountTotal));
    }
}
