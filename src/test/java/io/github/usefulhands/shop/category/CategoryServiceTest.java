package io.github.usefulhands.shop.category;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CategoryServiceTest {
    private CategoryService service;

    @BeforeEach
    public void setUp() {
        service = new CategoryService(new InMemoryCategoryRepository());
    }

    @Test
    public void getCreatedCategoryById() {
        Category c = service.create("Category1");

        assertEquals(c, service.getById(c.getId()));
    }

    @Test
    public void throwsExceptionWhenCreatingCategoryWithSameName() {
        service.create("Category1");

        assertThrows(IllegalArgumentException.class, () -> service.create("Category1"));
    }

    @Test
    public void throwsExceptionWhenCreatingCategoryWithSameNameIgnoreCase() {
        service.create("Category1");

        assertThrows(IllegalArgumentException.class, () -> service.create("CATEGORY1"));
    }

    @Test
    public void throwsExceptionWhenGettingByIdWithNoId() {
    
        assertThrows(CategoryNotFoundException.class, () -> service.getById(5L));
    }

    @Test
    public void differentCategoriesHasDifferentIds() {
        Category c = service.create("Category1");
        Category c2 = service.create("Category2");

        assertNotEquals(c.getId(), c2.getId());
    }
}
