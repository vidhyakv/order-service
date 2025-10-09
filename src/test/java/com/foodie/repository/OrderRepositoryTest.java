package com.foodie.repository;


import com.foodie.model.entity.Order;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import com.foodie.fixtures.entity.OrderFixture;

@org.junit.jupiter.api.extension.ExtendWith(MockitoExtension.class)
public class OrderRepositoryTest {

    @Mock
    private OrderRepository orderRepository;

    @Test
    void shouldSaveOrderUsingMock() {
        Order order = OrderFixture.aDefaultOrder();


        orderRepository.save(order);

        ArgumentCaptor<Order> orderCaptor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(orderCaptor.capture());

        Order saved = orderCaptor.getValue();
        assertThat(saved.getCustomerId()).isEqualTo("uuid1");
        assertThat(saved.getTotalAmount()).isEqualTo(new BigDecimal("499.99"));
    }
}
