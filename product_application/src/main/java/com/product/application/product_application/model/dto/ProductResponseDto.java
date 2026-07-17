package com.product.application.product_application.model.dto;
import lombok.Builder;

import java.math.BigDecimal;
@Builder
public record ProductResponseDto (
        Long id,
        String name,
        BigDecimal price,
        Integer stock
        ){}
