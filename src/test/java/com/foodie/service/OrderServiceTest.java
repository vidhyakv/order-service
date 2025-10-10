package com.foodie.service;

import com.foodie.fixtures.request.CreateOrderRequestFixture;
import com.foodie.model.entity.Order;
import com.foodie.model.enums.OrderStatus;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.request.OrderItemRequest;
import com.foodie.model.response.OrderResponse;
import com.foodie.repository.OrderRepository;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;

    private Validator validator;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
        orderService = new OrderService(orderRepository, validator);
    }

    @Test
    void shouldCreateOrderSuccessfully() {
        long orderId = 5L;

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> {
                    Order o = invocation.getArgument(0);
                    o.setId(orderId);
                    return o;
                });

        OrderResponse orderResponse = orderService.createOrder(CreateOrderRequestFixture.defaultRequest());

        assertNotNull(orderResponse);
        assertThat(orderResponse.orderId()).isEqualTo(orderId);

        ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(captor.capture());

        Order captured = captor.getValue();
        assertThat(captured.getStatus()).isEqualTo(OrderStatus.PLACED);
        assertThat(captured.getCreatedAt()).isNotNull();
        assertThat(captured.getUpdatedAt()).isNotNull();
        assertThat(captured.getItems()).isNotEmpty();
        assertThat(captured.getItems())
                .allMatch(item -> item.getOrder() == captured);
    }

    @Test
    void shouldThrowWhenRequestIsNull() {
        assertThatThrownBy(() -> orderService.createOrder(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not be null");
    }

    @Test
    void shouldThrowWhenCustomerIdMissing() {
        assertThatThrownBy(() -> orderService.createOrder(
                CreateOrderRequestFixture.aCreateOrderRequest(r -> new CreateOrderRequest(
                        null,
                        r.restaurantId(),
                        r.totalAmount(),
                        r.status(),
                        r.items()
                ))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("customerId");
    }

    @Test
    void shouldThrowWhenRestaurantIdMissing() {
        assertThatThrownBy(() -> orderService.createOrder(
                CreateOrderRequestFixture.aCreateOrderRequest(r -> new CreateOrderRequest(
                        r.customerId(),
                        " ",
                        r.totalAmount(),
                        r.status(),
                        r.items()
                ))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("restaurantId");
    }

    @Test
    void shouldDefaultStatusWhenNull() {
        long orderId = 10L;
        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> {
                    Order o = invocation.getArgument(0);
                    o.setId(orderId);
                    return o;
                });

        OrderResponse orderResponse = orderService.createOrder(
                CreateOrderRequestFixture.aCreateOrderRequest(r -> new CreateOrderRequest(
                        r.customerId(),
                        r.restaurantId(),
                        r.totalAmount(),
                        null,
                        r.items()
                ))
        );

        assertNotNull(orderResponse);

        ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(captor.capture());
        Order captured = captor.getValue();
        assertThat(captured.getStatus()).isEqualTo(OrderStatus.PLACED);
    }

    @Test
    void shouldThrowWhenItemsEmpty() {
        assertThatThrownBy(() -> orderService.createOrder(
                CreateOrderRequestFixture.aCreateOrderRequest(r -> new CreateOrderRequest(
                        r.customerId(),
                        r.restaurantId(),
                        r.totalAmount(),
                        r.status(),
                        java.util.List.of()
                ))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("items");
    }

    @Test
    void shouldThrowWhenItemInvalid() {
        assertThatThrownBy(() -> orderService.createOrder(
                CreateOrderRequestFixture.aCreateOrderRequest(r -> new CreateOrderRequest(
                        r.customerId(),
                        r.restaurantId(),
                        r.totalAmount(),
                        r.status(),
                        java.util.List.of(
                                new OrderItemRequest(null, 1, new java.math.BigDecimal("1.00"))
                        )
                ))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("itemId");
    }
}
