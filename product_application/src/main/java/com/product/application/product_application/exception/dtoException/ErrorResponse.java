package com.product.application.product_application.exception.dtoException;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String message,
        String details
) {
}
