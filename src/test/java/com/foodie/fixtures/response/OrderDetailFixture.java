package com.foodie.fixtures.response;

import com.foodie.model.enums.OrderStatus;
import com.foodie.model.response.OrderDetail;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderDetailFixture {

    public static OrderDetail defaultOrderDetail() {
        return new OrderDetail(
                123L,
                "1",
                "resto_123",
                OrderStatus.PLACED,
                new BigDecimal("499.99"),
                LocalDateTime.of(2025, 1, 1, 10, 0),
                LocalDateTime.of(2025, 1, 1, 11, 0),
                List.of(new OrderDetail.OrderItemDetail(1L, 2, new BigDecimal("199.99")))
        );
    }
}


