package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;

import io.github.usefulhands.shop.category.Category;
import io.github.usefulhands.shop.category.CategoryService;

@SpringBootTest
@ActiveProfiles("dev")
public class SampleProductLoaderTest {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Test
    public void searchGivesOneResultAndCorrectName() {
        List<Product> result = productService.search("ProductA", PageRequest.of(0, 20)).getContent();

        assertEquals(1, result.size());
        assertEquals("ProductA", result.get(0).getName());
    }

    @Test
    public void sampleProductBelongsToExistingCategory() {
        Product product = productService.search("ProductA", PageRequest.of(0, 20)).getContent().get(0);

        Category category = categoryService.getById(product.getCategoryId());

        assertEquals("CategoryA", category.getName());
    }
}
