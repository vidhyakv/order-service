package com.foodie.fixtures.entity;



import com.foodie.model.entity.Order;
import com.foodie.model.entity.OrderItem;
import com.foodie.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public class OrderFixture {

    public static Order defaultOrder() {
        Order order = new Order();
        order.setCustomerId("uuid1");
        order.setTotalAmount(new BigDecimal("499.99"));
        order.setStatus(OrderStatus.PLACED);
        order.setCreatedAt(LocalDateTime.of(2025, 1, 1, 10, 0));

        List<OrderItem> items = new ArrayList<>();
        OrderItem item = new OrderItem();
        item.setId(1L);
        item.setItemId(1L);
        item.setQuantity(2);
        item.setPrice(new BigDecimal("199.99"));
        item.setOrder(order);
        items.add(item);

        order.setItems(items);
        return order;
    }

    public static Order anOrder(UnaryOperator<Order> modifier) {
        Order order = defaultOrder();
        return modifier.apply(order);
    }

}
