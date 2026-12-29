package io.github.usefulhands.shop.product;

import io.github.usefulhands.shop.common.Money;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Embedded
    private Money price;
    private Long categoryId;

    public Product(Long id, String name, Money price, Long categoryId) {
        checkId(id);
        checkName(name);
        checkPrice(price);
        checkCategoryId(categoryId);

        this.id = id;
        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
    }

    protected Product() {}

    protected Product(String name, Money price, Long categoryId) {
        checkName(name);
        checkPrice(price);
        checkCategoryId(categoryId);

        this.name = name;
        this.price = price;
        this.categoryId = categoryId;
    }

    public void rename(String name) {
        checkName(name);
        this.name = name;
    }

    public void changePrice(Money price) {
        checkPrice(price);
        checkCurrency(price);
        this.price = price;
    }

    private void checkId(Long id) {
        if(id == null) {
            throw new IllegalArgumentException("id can't be null");
        }
    }

    private void checkPrice(Money price) {
        if(price == null) {
            throw new IllegalArgumentException("price can't be null");
        }
    }

    private void checkCurrency(Money price) {
        if(!this.price.currency().equals(price.currency())) {
            throw new IllegalArgumentException("Currency can't be changed");
        }
    }

    private void checkCategoryId(Long categoryId) {
        if(categoryId == null) {
            throw new IllegalArgumentException("categoryId can't be null");
        }
    }

    private void checkName(String name) {
        if(name == null ||name.isBlank()) {
            throw new IllegalArgumentException("name can't be blank");
        }
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Money getPrice() {
        return this.price;
    }

    public Long getCategoryId() {
        return this.categoryId;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof Product p)) return false;
        return this.id.equals(p.getId());
    }

    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}
