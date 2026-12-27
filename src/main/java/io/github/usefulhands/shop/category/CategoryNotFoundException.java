package io.github.usefulhands.shop.category;

public class CategoryNotFoundException extends RuntimeException {

    public CategoryNotFoundException(Long id) {
        super("category with id: " + id + ", not found");
    }
}
