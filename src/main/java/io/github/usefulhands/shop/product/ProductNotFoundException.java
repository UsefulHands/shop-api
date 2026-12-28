package io.github.usefulhands.shop.product;

import io.github.usefulhands.shop.common.NotFoundException;

public class ProductNotFoundException extends NotFoundException {

    public ProductNotFoundException(Long id) {
        super("product with id: " + id + ", not found");
    }
}
