package io.github.usefulhands.shop.product;

import java.math.BigDecimal;
import java.util.Currency;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateProductRequest(
    @NotBlank String name,

    @NotNull 
    @Positive 
    @Digits(integer = 10, fraction = 2) 
    BigDecimal amount, 

    @NotNull 
    Currency currency, 
    
    @NotNull 
    Long categoryId
) {  
}
