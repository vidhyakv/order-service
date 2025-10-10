package com.foodie.service;

import com.foodie.model.entity.Order;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.response.OrderResponse;
import com.foodie.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderResponse createOrder(CreateOrderRequest createOrderRequest) {
        Order savedOrder = orderRepository.save(createOrderRequest.toDomain());
        return new OrderResponse(savedOrder.getId(),"ExternalOrderId");
    }
}
