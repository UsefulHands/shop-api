package io.github.usefulhands.shop.common;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

import jakarta.persistence.Embeddable;

@Embeddable
public record Money(BigDecimal amount, Currency currency) {
    public Money {
        Objects.requireNonNull(amount, "amount can't be null");
        Objects.requireNonNull(currency, "currency can't be null");
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public Money add(Money money) {
        requireSameCurrency(money);
        return new Money(amount.add(money.amount), this.currency);
    }

    public Money subtract(Money money) {
        requireSameCurrency(money);
        return new Money(amount.subtract(money.amount), this.currency);
    }

    public Money multiply(int times) {
        return new Money(amount.multiply(new BigDecimal(times)), this.currency);
    }

    private void requireSameCurrency(Money other) {
        if(!currency.equals(other.currency)) throw new IllegalArgumentException("Currencies must be the same");
    }
} 
