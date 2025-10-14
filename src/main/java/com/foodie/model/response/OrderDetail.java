package com.foodie.model.response;

import com.foodie.model.entity.Order;
import com.foodie.model.entity.OrderItem;
import com.foodie.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderDetail(
        Long orderId,
        String customerId,
        String restaurantId,
        OrderStatus status,
        BigDecimal totalAmount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<OrderItemDetail> items
) {

    public static OrderDetail from(Order order) {
        List<OrderItemDetail> itemDetails = order.getItems().stream()
                .map(OrderItemDetail::from)
                .toList();

        return new OrderDetail(
                order.getId(),
                order.getCustomerId(),
                order.getRestaurantId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getUpdatedAt(),
                itemDetails
        );
    }

    public record OrderItemDetail(
            Long itemId,
            Integer quantity,
            BigDecimal price
    ) {
        public static OrderItemDetail from(OrderItem item) {
            return new OrderItemDetail(
                    item.getItemId(),
                    item.getQuantity(),
                    item.getPrice()
            );
        }
    }
}
