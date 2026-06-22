package com.example.checkout.service;

import com.example.checkout.domain.CartItem;
import com.example.checkout.domain.Money;
import com.example.checkout.domain.Receipt;
import com.example.checkout.repository.ProductRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CheckoutServiceTest {
    @Test
    void calculatesSubtotalFromProductPrices() {
        CheckoutService service = checkoutService();

        Receipt receipt = service.checkout(List.of(new CartItem("book", 2)));

        assertThat(receipt.subtotal()).isEqualTo(Money.fromMajor("20.00"));
        assertThat(receipt.total()).isEqualTo(Money.fromMajor("20.00"));
    }


    @Disabled("Candidate task: enable after category discounts are loaded from data/discounts.json")
    @Test
    void appliesCategoryDiscounts() {
        CheckoutService service = checkoutService();

        Receipt receipt = service.checkout(List.of(new CartItem("book", 1)));

        assertThat(receipt.discountTotal()).isEqualTo(Money.fromMajor("1.00"));
        assertThat(receipt.total()).isEqualTo(Money.fromMajor("9.00"));
    }

    private CheckoutService checkoutService() {
        ProductRepository repository = new ProductRepository(new ObjectMapper(), Path.of("src/test/resources/test-products.json"));
        return new CheckoutService(repository, new DiscountService());
    }
}
