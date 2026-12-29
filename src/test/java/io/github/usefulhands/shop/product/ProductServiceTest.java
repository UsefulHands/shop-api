package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.springframework.data.domain.PageRequest;

import io.github.usefulhands.shop.category.Category;
import io.github.usefulhands.shop.category.CategoryNotFoundException;
import io.github.usefulhands.shop.category.CategoryService;
import io.github.usefulhands.shop.category.InMemoryCategoryRepository;
import io.github.usefulhands.shop.common.Money;

public class ProductServiceTest {
    private static final Currency TRY = Currency.getInstance("TRY");

    @Test
    public void throwExceptionForNoRecord() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        CategoryService categoryService = new CategoryService(new InMemoryCategoryRepository());
        ProductService service = new ProductService(repository, categoryService);

        assertThrows(ProductNotFoundException.class, () -> service.getById(1L));
    }

    @Test
    public void searchForKeywordUpperCase() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        CategoryService categoryService = new CategoryService(new InMemoryCategoryRepository());
        ProductService service = new ProductService(repository, categoryService);

        assertEquals(List.of(a), service.search("Producta", PageRequest.of(0, 20)).getContent());
    }

    @Test
    public void returnEmptyListIfNoMatch() {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        CategoryService categoryService = new CategoryService(new InMemoryCategoryRepository());
        ProductService service = new ProductService(repository, categoryService);

        assertEquals(List.of(), service.search("ProductB", PageRequest.of(0, 20)).getContent());
    }

    @ParameterizedTest
    @NullAndEmptySource
    public void emptyAndNullBehavesTheSameWhenSearch(String s) {
        InMemoryProductRepository repository = new InMemoryProductRepository();
        Product a = new Product(1000L, "ProductA", new Money(new BigDecimal("0.55"), TRY), 1L);
        repository.save(a);
        CategoryService categoryService = new CategoryService(new InMemoryCategoryRepository());
        ProductService service = new ProductService(repository, categoryService);

        assertEquals(List.of(), service.search(s, PageRequest.of(0, 20)).getContent());
    }

    @Test 
    public void productWithExistingCategoryGettingByIdAndCAtegoryIdIsCorrect() {
        InMemoryProductRepository productRepository = new InMemoryProductRepository();
        InMemoryCategoryRepository categoryRepository = new InMemoryCategoryRepository();
        CategoryService categoryService = new CategoryService(categoryRepository);
        ProductService productservice = new ProductService(productRepository, categoryService);

        Category category = categoryService.create("Category1");
        Product product = productservice.create("ProductA", new Money(new BigDecimal("0.55"), TRY), category.getId());
        
        assertEquals(product, productservice.getById(product.getId()));
        assertEquals(category.getId(), product.getCategoryId());
    }

    @Test 
    public void productWithNoCategoryGettingByIdAndCAtegoryIdIsCorrect() {
        InMemoryProductRepository productRepository = new InMemoryProductRepository();
        InMemoryCategoryRepository categoryRepository = new InMemoryCategoryRepository();
        CategoryService categoryService = new CategoryService(categoryRepository);
        ProductService productservice = new ProductService(productRepository, categoryService);

        assertThrows(CategoryNotFoundException.class, () -> productservice.create("ProductA", new Money(new BigDecimal("0.55"), TRY), 1000L));
        assertEquals(List.of(), productRepository.findAll());
    }
}
