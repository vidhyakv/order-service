package com.foodie.repository;


import com.foodie.fixtures.entity.OrderFixture;
import com.foodie.model.entity.Order;
import com.foodie.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void shouldSaveOrderUsingMock() {
        Order order = OrderFixture.defaultOrder();
        Order saved = orderRepository.save(order);
        assertEquals(1L, saved.getId());
        assertThat(saved.getCustomerId()).isEqualTo("uuid1");
        assertThat(saved.getTotalAmount()).isEqualTo(new BigDecimal("499.99"));
    }
}
