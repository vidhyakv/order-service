package com.foodie.service;

import com.foodie.exception.ServerErrorException;
import com.foodie.model.entity.Order;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.response.OrderResponse;
import com.foodie.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Service
@AllArgsConstructor
@Validated
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderResponse createOrder(CreateOrderRequest request) {
        return Optional.of(request)
                .map(Order::from)
                .map(this::saveOrThrow) // cleaner: delegate exception handling
                .map(savedOrder -> new OrderResponse(savedOrder.getId(), "ExternalOrderId"))
                .orElseThrow(() -> new ServerErrorException("Failed to create order"));
    }

    private Order saveOrThrow(Order order) {
        try {
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new ServerErrorException("Failed to save order: " + e.getMessage(), e);
        }
    }

}