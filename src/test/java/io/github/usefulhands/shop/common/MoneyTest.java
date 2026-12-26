package io.github.usefulhands.shop.common;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;
import org.junit.jupiter.api.Test;

class MoneyTest {
    private static final Currency TRY = Currency.getInstance("TRY");
    private static final Currency USD = Currency.getInstance("USD");
    

    @Test
    void subtractsSameCurrency() {
        Money price = new Money(new BigDecimal("10.50"), TRY);
        Money discount = new Money(new BigDecimal("3"), TRY);

        assertEquals(new Money(new BigDecimal("7.50"), TRY), price.subtract(discount));
    }

    @Test
    void addSameCurrency() {
        Money price = new Money(new BigDecimal("10"), TRY);
        Money tax = new Money(new BigDecimal("0.5"), TRY);

        assertEquals(new Money(new BigDecimal("10.5"), TRY), price.add(tax));
    }

    @Test
    void addDifferentCurrency() {
        Money price = new Money(new BigDecimal("10"), TRY);
        Money tax = new Money(new BigDecimal("0.5"), USD);
        
        assertThrows(IllegalArgumentException.class, () -> price.add(tax));
    }

    @Test
    void validDifferentScale() {
        Money price = new Money(new BigDecimal("10"), TRY);
        Money tax = new Money(new BigDecimal("10.00"), TRY);

        assertEquals(price, tax);
    }

    @Test
    void validDifferentScaleHalfUp() {
        Money price = new Money(new BigDecimal("10.005"), TRY);
        Money tax = new Money(new BigDecimal("10.01"), TRY);

        assertEquals(price, tax);
    }
}
