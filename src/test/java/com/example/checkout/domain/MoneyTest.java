package com.example.checkout.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {
    @Test
    void parsesMajorUnitAmount() {
        assertThat(Money.fromMajor("10.99").cents()).isEqualTo(1099);
    }

    @Test
    void addsAndSubtractsExactly() {
        Money result = Money.fromMajor("10.00")
                .plus(Money.fromMajor("2.50"))
                .minus(Money.fromMajor("1.25"));

        assertThat(result).isEqualTo(Money.fromMajor("11.25"));
    }

    @Test
    void calculatesPercentageInCents() {
        assertThat(Money.fromMajor("10.00").percentage(10)).isEqualTo(Money.fromMajor("1.00"));
    }

    @Test
    void rejectsNegativeMoney() {
        assertThatThrownBy(() -> Money.ofCents(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
