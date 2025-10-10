package com.foodie.service;

import com.foodie.model.entity.Order;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.response.OrderResponse;
import com.foodie.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@AllArgsConstructor
@Validated
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderResponse createOrder(CreateOrderRequest request) {
        Order order = Order.from(request);
        Order savedOrder = orderRepository.save(order);
        return new OrderResponse(savedOrder.getId(), "ExternalOrderId");
    }
}
