package com.example.checkout.domain;

import java.util.List;

public record Receipt(List<Line> lines, Money subtotal, Money discountTotal, Money total) {
    public record Line(String productId, String name, int quantity, Money unitPrice, Money lineTotal) {}
}
