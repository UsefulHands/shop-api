package io.github.usefulhands.shop.product;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.usefulhands.shop.common.Money;
import io.github.usefulhands.shop.common.PageResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ProductResponse getById(@PathVariable Long id) {
        return ProductResponse.from(productService.getById(id));
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> create(@Valid @RequestBody CreateProductRequest request) {
        Product p = productService.create(
            request.name(), 
            new Money(request.amount(), request.currency()), 
            request.categoryId()
        );
        ProductResponse response = ProductResponse.from(p);
        URI location = URI.create("/api/v1/products/" + p.getId());

        return ResponseEntity.created(location).body(response);
    }

    @GetMapping
    public PageResponse<ProductResponse> search(@RequestParam String keyword, @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        Page<Product> products = productService.search(keyword, pageable);          // 1
        Page<ProductResponse> responses = products.map(ProductResponse::from);      // 2
        return PageResponse.from(responses);
    }
}
