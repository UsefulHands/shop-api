package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import io.github.usefulhands.shop.common.Money;

public class ProductServiceTest {
    private static final Currency TRY = Currency.getInstance("TRY");

    @Test
    public void throwExceptionForNoRecord() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        ProductService service = new ProductService(repository);

        assertThrows(ProductNotFoundException.class, () -> service.getById(1L));
    }

    @Test
    public void searchForKeywordUpperCase() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        ProductService service = new ProductService(repository);

        assertEquals(List.of(a), service.search("Producta"));
    }

    @Test
    public void returnEmptyListIfNoMatch() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        ProductService service = new ProductService(repository);

        assertEquals(List.of(), service.search("ProductB"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    public void emptyAndNullBehavesTheSameWhenSearch(String s) {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        ProductService service = new ProductService(repository);

        assertEquals(List.of(), service.search(s));
    }
}
