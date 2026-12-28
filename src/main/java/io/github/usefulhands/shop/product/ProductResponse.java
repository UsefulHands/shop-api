package io.github.usefulhands.shop.product;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, BigDecimal amount, String currency, Long categoryId) {
    
    public static ProductResponse from(Product p) {
        return new ProductResponse(
            p.getId(), 
            p.getName(), 
            p.getPrice().amount(), 
            p.getPrice().currency().getCurrencyCode(), 
            p.getCategoryId()
        );
    }
}
