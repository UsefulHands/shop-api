package io.github.usefulhands.shop.category;

import io.github.usefulhands.shop.common.NotFoundException;

public class CategoryNotFoundException extends NotFoundException {

    public CategoryNotFoundException(Long id) {
        super("category with id: " + id + ", not found");
    }
}
