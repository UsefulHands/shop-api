package io.github.usefulhands.shop.product;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        Objects.requireNonNull(productRepository, "productRepository can't be null");

        this.productRepository = productRepository;
    }

    public Product getById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> search(String keyword) {
        if(keyword == null || keyword.isBlank()) return List.of();
        return productRepository.findAll()
        .stream()
        .filter(p -> p.getName().toLowerCase(Locale.ROOT).contains(keyword.toLowerCase(Locale.ROOT)))
        .toList();
    }
}
