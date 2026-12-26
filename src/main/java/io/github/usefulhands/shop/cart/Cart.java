package io.github.usefulhands.shop.cart;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import io.github.usefulhands.shop.common.Money;
import io.github.usefulhands.shop.product.Product;

public class Cart {
    private final Map<Product, Integer> items;
    private final Currency currency;

    public Cart(Currency currency) {
        Objects.requireNonNull(currency, "currency can't be null");

        this.items = new LinkedHashMap<>();
        this.currency = currency;
    }

    public void add(Product p, int quantity) {
        quantityCheck(quantity);
        currencyCheck(p.getPrice().currency());
        items.put(p, items.getOrDefault(p, 0) + quantity);
    }

    public void remove(Product p) {
        items.remove(p);
    }

    public Money total() {
        return items.entrySet().stream()
        .map(i -> i.getKey().getPrice().multiply(i.getValue()))
        .reduce(new Money(BigDecimal.ZERO, currency), Money::add);
    }

    public int quantityOf(Product p) {
        return items.getOrDefault(p, 0);
    }

    private void quantityCheck(int quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("quantity has to be positive number");
        }
    }

    private void currencyCheck(Currency currency) {
        if(!this.currency.equals(currency)) {
            throw new IllegalArgumentException("currencies must be the same");
        }
    }
}
