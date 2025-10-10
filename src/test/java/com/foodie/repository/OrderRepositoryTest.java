package com.foodie.repository;


import com.foodie.fixtures.entity.OrderFixture;
import com.foodie.model.entity.Order;
import com.foodie.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.InvalidDataAccessApiUsageException;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void shouldThrowExceptionWhenSavingNullOrder() {
        assertThrows(InvalidDataAccessApiUsageException.class, () -> {
            orderRepository.save(null);
        });
    }

    @Test
    void shouldFailWhenSavingDetachedOrderItem() {
        Order newOrder = OrderFixture.defaultOrder();
        newOrder.getItems().forEach(item -> item.setId(1L));

        assertThrows(Exception.class, () -> {
            orderRepository.save(newOrder);
        });
    }

    @Test
    void shouldSaveOrderAndItsOrderItems() {
        Order order = OrderFixture.defaultOrder();
        Order saved = orderRepository.save(order);
        assertTrue(saved.getId() > 0);
        assertThat(saved.getCustomerId()).isEqualTo("uuid1");
        assertThat(saved.getTotalAmount()).isEqualTo(new BigDecimal("499.99"));
        assertThat(saved.getItems().size()).isEqualTo(1);
    }

    @Test
    void shouldReturnEmptyWhenOrderIdNotFound() {
        var result = orderRepository.findById(9999L);
        assertTrue(result.isEmpty());
    }
}
