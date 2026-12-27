package io.github.usefulhands.shop.category;

import java.util.Optional;

public interface CategoryRepository {
    public Long nextId();
    public void save(Category category);
    public Optional<Category> findById(Long id);
    public Optional<Category> findByName(String name);
}
