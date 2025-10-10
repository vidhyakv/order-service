package com.foodie.model.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record OrderItemRequest(
        @NotNull Long itemId,
        @Min(1) Integer quantity,
        @NotNull BigDecimal price
) {}
