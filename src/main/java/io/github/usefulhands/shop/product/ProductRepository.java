package io.github.usefulhands.shop.product;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.Repository;

public interface ProductRepository extends Repository<Product, Long>{
    public Product save(Product product);
    public Optional<Product> findById(Long id);
    public List<Product> findAll();
    public List<Product> findByNameContainingIgnoreCase(String keyword);
}
