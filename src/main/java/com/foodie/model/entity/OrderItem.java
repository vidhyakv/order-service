package com.foodie.model.entity;

import com.foodie.model.request.OrderItemRequest;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long itemId;
    private int quantity;
    private BigDecimal price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    public OrderItem(Long itemId, Integer quantity, BigDecimal price) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.price = price;
    }

    public static OrderItem from(OrderItemRequest request, Order order) {
        OrderItem item = new OrderItem(
                request.itemId(),
                request.quantity(),
                request.price()
        );
        item.setOrder(order);
        return item;
    }
}
