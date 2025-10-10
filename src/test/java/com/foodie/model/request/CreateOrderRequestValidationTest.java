package com.foodie.model.request;

import com.foodie.model.enums.OrderStatus;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static jakarta.validation.Validation.buildDefaultValidatorFactory;
import static org.assertj.core.api.Assertions.assertThat;

public class CreateOrderRequestValidationTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        validator = buildDefaultValidatorFactory().getValidator();
    }

    @Test
    void shouldFailWhenCustomerIdBlank() {
        CreateOrderRequest req = new CreateOrderRequest(
                " ",
                "resto_1",
                new BigDecimal("10.00"),
                OrderStatus.PLACED,
                List.of(new OrderItemRequest(1L, 1, new BigDecimal("10.00")))
        );
        assertThat(validator.validate(req))
                .anyMatch(v -> v.getPropertyPath().toString().equals("customerId"));
    }

    @Test
    void shouldFailWhenRestaurantIdBlank() {
        CreateOrderRequest req = new CreateOrderRequest(
                "cust_1",
                " ",
                new BigDecimal("10.00"),
                OrderStatus.PLACED,
                List.of(new OrderItemRequest(1L, 1, new BigDecimal("10.00")))
        );
        assertThat(validator.validate(req))
                .anyMatch(v -> v.getPropertyPath().toString().equals("restaurantId"));
    }

    @Test
    void shouldFailWhenItemsEmpty() {
        CreateOrderRequest req = new CreateOrderRequest(
                "cust_1",
                "resto_1",
                new BigDecimal("10.00"),
                OrderStatus.PLACED,
                List.of()
        );
        assertThat(validator.validate(req))
                .anyMatch(v -> v.getPropertyPath().toString().equals("items"));
    }

    @Test
    void shouldFailWhenItemIdNull() {
        CreateOrderRequest req = new CreateOrderRequest(
                "cust_1",
                "resto_1",
                new BigDecimal("10.00"),
                OrderStatus.PLACED,
                List.of(new OrderItemRequest(null, 1, new BigDecimal("10.00")))
        );
        assertThat(validator.validate(req))
                .anyMatch(v -> v.getPropertyPath().toString().contains("items"));
    }

    @Test
    void shouldDefaultStatusToPlacedWhenNull() {
        CreateOrderRequest req = new CreateOrderRequest(
                "cust_1",
                "resto_1",
                new BigDecimal("10.00"),
                null,
                List.of(new OrderItemRequest(1L, 1, new BigDecimal("10.00")))
        );
        assertThat(req.status()).isEqualTo(OrderStatus.PLACED);
    }
}


