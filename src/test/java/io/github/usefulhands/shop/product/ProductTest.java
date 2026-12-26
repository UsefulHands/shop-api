package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;

import io.github.usefulhands.shop.common.Money;

public class ProductTest {
    private static final Currency TRY = Currency.getInstance("TRY");
    private static final Currency USD = Currency.getInstance("USD");
    
    @Test
    public void sameIdProductEquals() {
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY));
        Product b = new Product(1000L, "ProductB", new Money(new BigDecimal("0.75"), TRY));

        assertEquals(a, b);
    }

    @Test
    public void sameIdProductHashEquals() {
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY));
        Product b = new Product(1000L, "ProductB", new Money(new BigDecimal("0.75"), TRY));

        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    public void differentIdSameProductNotEquals() {
        Product a1 = new Product(1L, "ProductA", new Money(new BigDecimal("0.55"), TRY));
        Product a2 = new Product(2L, "ProductA", new Money(new BigDecimal("0.55"), TRY));

        assertNotEquals(a1, a2);
    }

    @Test
    public void emptyNameThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new Product(1L, "", new Money(new BigDecimal("0.55"), TRY)));
    }

    @Test
    public void changeProductCurrencyThrowsException() {
        Product a1 = new Product(1L, "ProductA", new Money(new BigDecimal("0.55"), TRY));

        assertThrows(IllegalArgumentException.class, () -> a1.changePrice(new Money(new BigDecimal("0.1"), USD)));
    }
}
