package io.github.usefulhands.shop.category;

import org.springframework.stereotype.Service;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public Category create(String name) {
        if(repository.findByName(name).isPresent()) {
            throw new IllegalArgumentException("category name already exists: " + name);
        }
        Category c = new Category(repository.nextId(), name);
        repository.save(c);
        return c;
    }

    public Category getById(Long id) {
        return repository.findById(id)
        .orElseThrow(() -> new CategoryNotFoundException(id));
    }
}
