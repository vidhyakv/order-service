package com.foodie.model.request;

import com.foodie.model.enums.OrderStatus;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(
        @NotBlank String customerId,
        @NotBlank String restaurantId,
        @NotNull @Positive BigDecimal totalAmount,
        OrderStatus status,
        @NotEmpty List<@Valid OrderItemRequest> items
) {
    public CreateOrderRequest {
        if (status == null) {
            status = OrderStatus.PLACED;
        }
    }
}