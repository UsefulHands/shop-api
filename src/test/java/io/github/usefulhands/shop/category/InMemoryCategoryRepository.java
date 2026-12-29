package io.github.usefulhands.shop.category;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<Long, Category> categories = new ConcurrentHashMap<>();
    private final AtomicLong lastId = new AtomicLong();

    @Override
    public Category save(Category category) {
        Category saved = category;
        if (category.getId() == null) {
            saved = new Category(lastId.incrementAndGet(), category.getName());
        }
        categories.put(saved.getId(), saved);
        return saved;
    }

    @Override
    public Optional<Category> findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("id can't be null");
        }
        return Optional.ofNullable(categories.get(id));
    }

    @Override
    public Optional<Category> findByNameIgnoreCase(String name) {
        return categories.values().stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}
