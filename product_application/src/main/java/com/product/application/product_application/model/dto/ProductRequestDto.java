package com.product.application.product_application.model.dto;

import lombok.Builder;

import java.math.BigDecimal;

public record ProductRequestDto (
        String name,
        BigDecimal price,
        Integer stock
){
}
