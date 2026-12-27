package io.github.usefulhands.shop.category;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCategoryRepository implements CategoryRepository{
    private final Map<Long, Category> categories;
    private final AtomicLong lastId;

    public InMemoryCategoryRepository() {
        this.categories = new ConcurrentHashMap<>();
        lastId = new AtomicLong();
    }

    @Override
    public Long nextId() {
        return lastId.incrementAndGet();
    }

    @Override
    public void save(Category category) {
        categories.put(category.getId(), category);
    }

    @Override
    public Optional<Category> findById(Long id) {
        if(id == null) {
            throw new IllegalArgumentException("id can't be null");
        }
        return Optional.ofNullable(categories.get(id));
    }

    @Override
    public Optional<Category> findByName(String name) {
        return categories.values().stream()
        .filter(c -> c.getName().equalsIgnoreCase(name))
        .findFirst();
    }
}
