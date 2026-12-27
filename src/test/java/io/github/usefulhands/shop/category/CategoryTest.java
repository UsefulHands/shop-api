package io.github.usefulhands.shop.category;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class CategoryTest {
    
    @Test
    public void throwsExceptionIfIdIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Category(null, "CategoryA"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    public void throwsExceptionIfNameIsInvalid(String name) {
        assertThrows(IllegalArgumentException.class, () -> new Category(1L, name));
    }

    @Test
    public void renameChangesTheName() {
        Category c = new Category(1L, "Category1");
        c.rename("Category2");

        assertEquals("Category2", c.getName());
    }

    @Test
    public void renameRejectsEmptyNameAndKeepsTheOldOne() {
        Category c = new Category(1L, "Category1");

        assertThrows(IllegalArgumentException.class, () -> c.rename(""));
        assertEquals("Category1", c.getName());
    }

    @Test
    public void equalsIfIdsAreSameAndNamesAreDifferent() {
        Category c = new Category(1L, "Category1");
        Category c2 = new Category(1L, "Category2");

        assertEquals(c, c2);
    }

    @Test
    public void sameHashesIfIdsAreSameAndNamesAreDifferent() {
        Category c = new Category(1L, "Category1");
        Category c2 = new Category(1L, "Category2");

        assertEquals(c.hashCode(), c2.hashCode());
    }

    @Test
    public void differentObjectsIfNamesAreSameButIdsAreDifferent() {
        Category c = new Category(1L, "Category1");
        Category c2 = new Category(2L, "Category1");

        assertNotEquals(c, c2);
    }
}
