package io.github.usefulhands.shop.product;

import java.util.Objects;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

        return productRepository.save(new Product(name, price, categoryId));
    }

    public Product getById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Page<Product> search(String keyword, Pageable pageable) {
        if(keyword == null || keyword.isBlank()) return Page.empty(pageable);
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }
}
