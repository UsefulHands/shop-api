package io.github.usefulhands.shop.category;

public class Category {
    private final Long id;
    private String name;

    public Category(Long id, String name) {
        checkId(id);
        nameControl(name);
        this.id = id;
        this.name = name;
    }

    public void rename(String name) {
        nameControl(name);
        this.name = name;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    private void checkId(Long id) {
        if(id == null) {
            throw new IllegalArgumentException("id can't be null");
        }
    }

    private void nameControl(String name) {
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("name can't be null or blank");
        }
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Category c)) return false;
        return this.id.equals(c.id);
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}
