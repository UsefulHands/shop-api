package io.github.usefulhands.shop.cart;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import io.github.usefulhands.shop.common.Money;
import io.github.usefulhands.shop.product.Product;

public class CartTest {
    private static final Currency TRY = Currency.getInstance("TRY");
    private static final Currency USD = Currency.getInstance("USD");

    @Test
    public void sameProductAdd() {
        Cart c = new Cart(TRY);
        Product a = new Product(1L, "ProductA", new Money(new BigDecimal("1"), TRY), 1L);
        Product b = new Product(1L, "ProductB", new Money(new BigDecimal("1"), TRY), 2L);

        c.add(a, 2);
        c.add(b, 3);

        assertEquals(new Money(new BigDecimal("5"), TRY), c.total());
        assertEquals(5, c.quantityOf(a));
    }

    @Test
    public void differentProductAdd() {
        Cart c = new Cart(TRY);
        Product a = new Product(1L, "ProductA", new Money(new BigDecimal("10"), TRY), 1L);
        Product b = new Product(2L, "ProductB", new Money(new BigDecimal("25"), TRY), 2L);

        c.add(a, 2);
        c.add(b, 1);

        assertEquals(new Money(new BigDecimal("45"), TRY), c.total());
    }

    @Test
    public void emptyProductCartReturnsZeroAmount() {
        Cart c = new Cart(TRY);
        assertEquals(new Money(new BigDecimal("0"), TRY), c.total());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    public void addInvalidQuantityProductThrowsException(int quantity) {
        Cart c = new Cart(TRY);
        Product a = new Product(1L, "ProductA", new Money(new BigDecimal("10"), TRY), 1L);

        assertThrows(IllegalArgumentException.class, () -> c.add(a, quantity));
    }

    @Test
    public void differentCurrencyProductThrowsException() {
        Cart c = new Cart(TRY);
        Product a = new Product(1L, "ProductA", new Money(new BigDecimal("10"), USD), 1L);

        assertThrows(IllegalArgumentException.class, () -> c.add(a, 5));
    }

    @Test void quantityReturnsZeroAfterRemove() {
        Cart c = new Cart(TRY);
        Product a = new Product(1L, "ProductA", new Money(new BigDecimal("10"), TRY), 1L);
        c.add(a, 2);
        c.remove(a);

        assertEquals(c.quantityOf(a), 0);
    }
}
