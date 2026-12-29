package io.github.usefulhands.shop.category;

import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public Category create(String name) {
        if(repository.findByNameIgnoreCase(name).isPresent()) {
            throw new IllegalArgumentException("category name already exists: " + name);
        }
        return repository.save(new Category(name));
    }

    public Category getById(Long id) {
        return repository.findById(id)
        .orElseThrow(() -> new CategoryNotFoundException(id));
    }

    public Optional<Category> findByName(String name) {
        return repository.findByNameIgnoreCase(name);
    }
}
