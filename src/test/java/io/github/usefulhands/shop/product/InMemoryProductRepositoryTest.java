package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import io.github.usefulhands.shop.common.Money;

public class InMemoryProductRepositoryTest {
    private static final Currency TRY = Currency.getInstance("TRY");
    
    @Test
    public void findSavedProductWithId() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);

        assertEquals(repository.findById(a.getId()), Optional.of(a));
    }

    @Test
    public void returnEmptyOptionalForNoRecord() {
        InMemoryProductRepository repository = new InMemoryProductRepository();

        assertEquals(Optional.empty(), repository.findById(1L));
    }

    @Test
    public void throwsExceptionForNullId() {
        InMemoryProductRepository repository = new InMemoryProductRepository();

        assertThrows(IllegalArgumentException.class, () -> repository.findById(null));
    }

    @Test
    public void consequtivelyNextIdGivesDifferentResults() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        
        assertNotEquals(repository.nextId(), repository.nextId());     
    }
}
