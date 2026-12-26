package io.github.usefulhands.shop.product;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products;
    
    public InMemoryProductRepository() {
        products = new LinkedHashMap<>();
    }

    @Override
    public void save(Product product) {
        if(product == null) {
            throw new IllegalArgumentException("product can't be null");
        }
        products.put(product.getId(), product);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }
}
