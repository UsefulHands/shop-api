package io.github.usefulhands.shop.product;

import java.math.BigDecimal;
import java.util.Currency;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import io.github.usefulhands.shop.category.Category;
import io.github.usefulhands.shop.category.CategoryService;
import io.github.usefulhands.shop.common.Money;

@Component
@Profile("dev")
public class SampleProductLoader implements CommandLineRunner {
    private static final Currency TRY = Currency.getInstance("TRY");
    private final CategoryService categoryService;
    private final ProductService productService;

    public SampleProductLoader(CategoryService categoryService, ProductService productService) {
        this.categoryService = categoryService;
        this.productService = productService;
    }

    @Override
    public void run(String... args) {
        Category categoryA = categoryService.findByName("CategoryA")
            .orElseGet(() -> categoryService.create("CategoryA"));
        Category categoryB = categoryService.findByName("CategoryB")
            .orElseGet(() -> categoryService.create("CategoryB"));

        if (productService.search("ProductA", PageRequest.of(0, 20)).isEmpty()) {
            productService.create("ProductA", price("0.55"), categoryA.getId());
            productService.create("ProductB", price("0.65"), categoryA.getId());
            productService.create("ProductC", price("0.75"), categoryB.getId());
        }
    }

    private Money price(String amount) {
        return new Money(new BigDecimal(amount), TRY);
    }
}
