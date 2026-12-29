package io.github.usefulhands.shop.category;

import java.util.Optional;

import org.springframework.data.repository.Repository;

public interface CategoryRepository extends Repository<Category, Long>{
    public Category save(Category category);
    public Optional<Category> findById(Long id);
    public Optional<Category> findByNameIgnoreCase(String name);
}
