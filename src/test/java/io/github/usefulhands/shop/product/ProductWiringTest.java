package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import io.github.usefulhands.shop.common.Money;

@SpringBootTest
public class ProductWiringTest {
    private static final Currency TRY = Currency.getInstance("TRY");

    @Autowired
    private ApplicationContext context;

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repository;

    @Test
    public void getProductWithId() {
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);

        assertEquals(a, service.getById(1000L));
    }

    @Test
    public void sameRepositoryEveryTime() {
        ProductRepository repo1 = context.getBean(ProductRepository.class);
        ProductRepository repo2 = context.getBean(ProductRepository.class);

        assertSame(repo1, repo2);
    }


}
