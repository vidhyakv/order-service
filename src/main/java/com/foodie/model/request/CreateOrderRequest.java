package com.foodie.model.request;

import com.foodie.model.entity.Order;
import com.foodie.model.entity.OrderItem;
import com.foodie.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;

public record CreateOrderRequest(
        String customerId,
        String restaurantId,
        BigDecimal totalAmount,
        OrderStatus status,
        List<OrderItemRequest> items
) {

    public Order toDomain() {
        Order order = new Order(
                this.customerId,
                this.restaurantId,
                this.status,
                this.totalAmount
        );

        List<OrderItem> orderItems = this.items.stream()
                .map(item -> new OrderItem(
                        item.itemId(),
                        item.quantity(),
                        item.price()
                ))
                .peek(orderItem -> orderItem.setOrder(order)) // 👈 important!
                .toList();

        order.setItems(orderItems);
        return order;
    }
}