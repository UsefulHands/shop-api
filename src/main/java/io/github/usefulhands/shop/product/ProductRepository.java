package io.github.usefulhands.shop.product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    public void save(Product product);
    public Long nextId();
    public Optional<Product> findById(Long id);
    public List<Product> findAll();
    public List<Product> findByNameContaining(String keyword);
}
