package io.github.usefulhands.shop.product;

import java.math.BigDecimal;
import java.util.Currency;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import io.github.usefulhands.shop.common.Money;

@Component
@Profile("dev")
public class SampleProductLoader implements CommandLineRunner {
    private static final Currency TRY = Currency.getInstance("TRY");
    private final ProductRepository repository;

    public SampleProductLoader(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        Product b = new Product(1001L, "ProductB", new Money(new BigDecimal("0.65"), TRY), 2L);
        Product c = new Product(1002L, "ProductC", new Money(new BigDecimal("0.75"), TRY), 3L);
        repository.save(a);
        repository.save(b);
        repository.save(c);
        for(Product p : repository.findAll()) {
            System.out.println(p.getName());
        }
    }
}
