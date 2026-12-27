package io.github.usefulhands.shop.product;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("dev")
public class SampleProductLoaderTest {
    
    @Autowired
    private ProductService service;

    @Test
    public void searchGivesOneResultAndCorrectName() {
        List<Product> result = service.search("ProductA");

        assertEquals(1, result.size());
        assertEquals("ProductA", result.get(0).getName());
    }
}
