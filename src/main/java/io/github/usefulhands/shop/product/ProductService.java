package io.github.usefulhands.shop.product;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

import org.springframework.stereotype.Service;

import io.github.usefulhands.shop.category.CategoryService;
import io.github.usefulhands.shop.common.Money;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;

    public ProductService(ProductRepository productRepository, CategoryService categoryService) {
        Objects.requireNonNull(productRepository, "productRepository can't be null");
        Objects.requireNonNull(categoryService, "categoryService can't be null");
        
        this.productRepository = productRepository;
        this.categoryService = categoryService;
    }

    public Product create(String name, Money price, Long categoryId) {
        categoryService.getById(categoryId);

        Product p = new Product(productRepository.nextId(), name, price, categoryId);
        productRepository.save(p);
        return p;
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
