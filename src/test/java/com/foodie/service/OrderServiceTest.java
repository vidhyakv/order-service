package com.foodie.service;

import com.foodie.fixtures.request.CreateOrderRequestFixture;
import com.foodie.model.entity.Order;
import com.foodie.model.enums.OrderStatus;
import com.foodie.model.response.OrderResponse;
import com.foodie.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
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
        assertThat(captured.getItems().size()).isEqualTo(2);
        assertThat(captured.getItems())
                .isNotEmpty()
                .allMatch(item -> item.getOrder() == captured);
    }
}
