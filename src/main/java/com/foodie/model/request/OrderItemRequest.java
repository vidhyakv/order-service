package com.foodie.model.request;

import java.math.BigDecimal;

public record OrderItemRequest(
        Long id,
        String itemName,
        Integer quantity,
        BigDecimal price
) {}
