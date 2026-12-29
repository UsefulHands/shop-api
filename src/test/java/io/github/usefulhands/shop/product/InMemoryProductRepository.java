package io.github.usefulhands.shop.product;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products;
    private final AtomicLong lastId;

    public InMemoryProductRepository() {
        products = new ConcurrentSkipListMap<>();
        lastId = new AtomicLong();
    }

    @Override
    public Product save(Product product) {
        Product saved = product;
        if (product.getId() == null) {
            saved = new Product(lastId.incrementAndGet(), product.getName(), product.getPrice(),
                    product.getCategoryId());
        }
        products.put(saved.getId(), saved);
        return saved;
    }

    @Override
    public Optional<Product> findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id can't be null");
        }
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }

    @Override
    public Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable) {
        List<Product> matches = products.values().stream()
                .filter(p -> p.getName().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT)))
                .toList();
        List<Product> content = matches.stream()
                .skip(pageable.getOffset())
                .limit(pageable.getPageSize())
                .toList();
        return new PageImpl<>(content, pageable, matches.size());
    }
}
