package com.example.checkout.service;

import com.example.checkout.domain.Money;
import com.example.checkout.domain.Product;

public class DiscountService {
    public Money discountFor(Product product, int quantity) {
        return Money.zero();
    }
}
