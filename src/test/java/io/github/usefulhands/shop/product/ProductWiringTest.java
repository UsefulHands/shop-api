package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import io.github.usefulhands.shop.category.Category;
import io.github.usefulhands.shop.category.CategoryService;
import io.github.usefulhands.shop.common.Money;
import jakarta.transaction.Transactional;

@SpringBootTest
public class ProductWiringTest {
    private static final Currency TRY = Currency.getInstance("TRY");

    @Autowired
    private ApplicationContext context;

    @Autowired
    private ProductService service;

    @Autowired
    private CategoryService categoryService;

    @Test
    public void sameRepositoryEveryTime() {
        ProductRepository repo1 = context.getBean(ProductRepository.class);
        ProductRepository repo2 = context.getBean(ProductRepository.class);

        assertSame(repo1, repo2);
    }

    @Test
    @Transactional
    public void getProductWithId() {
        Category category = categoryService.create("WiringTestCategory");
        Product a = service.create("WiringTestProduct", new Money(new BigDecimal("0.55"), TRY), category.getId());

        assertEquals(a, service.getById(a.getId()));
    }
}
