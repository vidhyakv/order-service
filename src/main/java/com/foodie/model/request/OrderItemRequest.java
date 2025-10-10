package com.foodie.model.request;

import java.math.BigDecimal;

public record OrderItemRequest(
        Long itemId,
        Integer quantity,
        BigDecimal price
) {}
