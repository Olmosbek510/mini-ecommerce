package com.ventionteams.miniecommerce.dto;

import java.math.BigDecimal;

public record CartItemResponse(
        Long productId,
        String name,
        int quantity,
        BigDecimal price,
        BigDecimal lineTotal
) {
}