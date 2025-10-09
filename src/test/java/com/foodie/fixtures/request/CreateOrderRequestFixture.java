package com.foodie.fixtures.request;

import com.foodie.model.enums.OrderStatus;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.request.OrderItemRequest;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.UnaryOperator;

public class CreateOrderRequestFixture {

    public static CreateOrderRequest defaultRequest() {
        return new CreateOrderRequest(
                1L,
                "resto_123",
                new BigDecimal("499.99"),
                OrderStatus.PLACED,
                List.of(
                        new OrderItemRequest(1L, "Burger", 2, new BigDecimal("199.99")),
                        new OrderItemRequest(2L, "Fries", 1, new BigDecimal("99.99"))
                )
        );
    }

    public static CreateOrderRequest aCreateOrderRequest(UnaryOperator<CreateOrderRequest> modifier) {
        return modifier.apply(defaultRequest());
    }
}
