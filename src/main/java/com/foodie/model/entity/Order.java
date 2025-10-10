package com.foodie.model.entity;

import com.foodie.model.enums.OrderStatus;
import com.foodie.model.request.CreateOrderRequest;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String restaurantId;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

    public Order(String customerId, String restaurantId, OrderStatus status, BigDecimal totalAmount) {
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.status = status;
        this.totalAmount = totalAmount;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public static Order from(CreateOrderRequest request) {
        Order order = new Order(
                request.customerId(),
                request.restaurantId(),
                request.status(),
                request.totalAmount()
        );

        request.items().forEach(itemReq -> {
            OrderItem item = OrderItem.from(itemReq, order);
            order.items.add(item);
        });

        return order;
    }
}
