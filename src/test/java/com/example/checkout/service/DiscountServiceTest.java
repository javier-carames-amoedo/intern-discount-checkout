package com.example.checkout.service;

import com.example.checkout.domain.Money;
import com.example.checkout.domain.Product;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DiscountServiceTest {
    @Test
    void returnsZeroBeforeDiscountsAreImplemented() {
        Product product = new Product("snack", "Snack", "grocery", Money.fromMajor("2.50"));

        assertThat(new DiscountService().discountFor(product, 1)).isEqualTo(Money.zero());
    }

    @Disabled("Candidate task: load and apply configured category discounts")
    @Test
    void returnsDiscountForConfiguredCategory() {
        Product product = new Product("book", "Book", "books", Money.fromMajor("10.00"));

        assertThat(new DiscountService().discountFor(product, 1)).isEqualTo(Money.fromMajor("1.00"));
    }
}
