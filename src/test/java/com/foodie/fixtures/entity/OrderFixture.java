package com.foodie.fixtures.entity;



import com.foodie.model.entity.Order;
import com.foodie.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderFixture {

    public static Order aDefaultOrder() {
        Order order = new Order();
        order.setCustomerId("uuid1");
        order.setTotalAmount(new BigDecimal("499.99"));
        order.setStatus(OrderStatus.PLACED);
        order.setCreatedAt(LocalDateTime.of(2025, 1, 1, 10, 0));
        return order;
    }

    public static Order aConfirmedOrder() {
        Order order = new Order();
        order.setCustomerId("uuid2");
        order.setTotalAmount(new BigDecimal("299.99"));
        order.setStatus(OrderStatus.CONFIRMED);
        order.setCreatedAt(LocalDateTime.of(2025, 1, 2, 15, 30));
        return order;
    }
}
