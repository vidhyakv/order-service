package com.foodie.service;

import com.foodie.exception.ServerErrorException;
import com.foodie.exception.BadRequestException;
import com.foodie.exception.ResourceNotFoundException;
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

    private final String externalOrderId = "ExternalOrderId";

    public OrderResponse createOrder(CreateOrderRequest request) {
        return Optional.of(request)
                .map(Order::from)
                .map(this::saveOrThrow)
                .map(savedOrder -> new OrderResponse(savedOrder.getId(), externalOrderId))
                .orElseThrow(() -> new ServerErrorException("Failed to create order"));
    }

    public OrderResponse getOrderById(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException("Order id must be a positive number");
        }
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
        return new OrderResponse(order.getId(), externalOrderId);
    }

    private Order saveOrThrow(Order order) {
        try {
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new ServerErrorException("Failed to save order: " + e.getMessage(), e);
        }
    }
}