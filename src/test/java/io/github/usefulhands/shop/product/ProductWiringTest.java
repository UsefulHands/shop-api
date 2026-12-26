package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import io.github.usefulhands.shop.common.Money;

@SpringBootTest
public class ProductWiringTest {
    private static final Currency TRY = Currency.getInstance("TRY");

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repository;

    @Test
    public void getProductWithId() {
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY));
        repository.save(a);

        assertEquals(a, service.getById(1000L));
    }
}
