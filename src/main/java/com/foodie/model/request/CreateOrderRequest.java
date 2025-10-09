package com.foodie.model.request;

import com.foodie.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(
        Long customerId,
        String restaurantId,
        BigDecimal totalAmount,
        OrderStatus status,
        List<OrderItemRequest> items
) {}
