package com.foodie.service;

import com.foodie.exception.ResourceNotFoundException;
import com.foodie.exception.ServerErrorException;
import com.foodie.exception.BadRequestException;
import com.foodie.fixtures.request.CreateOrderRequestFixture;
import com.foodie.model.entity.Order;
import com.foodie.model.enums.OrderStatus;
import com.foodie.model.response.OrderResponse;
import com.foodie.model.response.OrderDetail;
import com.foodie.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    private OrderRepository orderRepository;

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(orderRepository);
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
    void shouldThrowServerErrorExceptionWhenRepositoryFails() {
        when(orderRepository.save(any(Order.class)))
                .thenThrow(new RuntimeException("DB down"));

        assertThatThrownBy(() -> orderService.createOrder(CreateOrderRequestFixture.defaultRequest()))
                .isInstanceOf(ServerErrorException.class)
                .hasMessageContaining("Failed to save order")
                .hasRootCauseInstanceOf(RuntimeException.class);

        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void shouldGetOrderByIdSuccessfully() {
        long orderId = 10L;
        Order order = new Order();
        order.setId(orderId);
        when(orderRepository.findById(orderId)).thenReturn(java.util.Optional.of(order));

        OrderDetail response = orderService.getOrderById(orderId);

        assertNotNull(response);
        assertThat(response.orderId()).isEqualTo(orderId);
        verify(orderRepository, times(1)).findById(orderId);
    }

    @Test
    void shouldThrowNotFoundWhenOrderMissing() {
        long orderId = 999L;
        when(orderRepository.findById(orderId)).thenReturn(java.util.Optional.empty());

        assertThatThrownBy(() -> orderService.getOrderById(orderId))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Order not found with id: " + orderId);
        verify(orderRepository, times(1)).findById(orderId);
    }

    @Test
    void shouldThrowBadRequestWhenIdInvalid() {
        assertThatThrownBy(() -> orderService.getOrderById(0L))
                .isInstanceOf(BadRequestException.class)
                .hasMessageContaining("positive number");
    }
}
