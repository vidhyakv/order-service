package com.foodie.service;

import com.foodie.model.entity.Order;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.response.OrderResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import com.foodie.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final Validator validator;

    public OrderResponse createOrder(CreateOrderRequest request) {
        validateRequest(request);
        Order order = Order.from(request);
        Order savedOrder = orderRepository.save(order);
        return new OrderResponse(savedOrder.getId(), "ExternalOrderId");
    }

    private void validateRequest(CreateOrderRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("createOrderRequest must not be null");
        }
        Set<ConstraintViolation<CreateOrderRequest>> violations = validator.validate(request);
        if (!violations.isEmpty()) {
            String fields = violations.stream()
                    .map(v -> v.getPropertyPath().toString())
                    .distinct()
                    .sorted()
                    .collect(Collectors.joining(", "));
            throw new IllegalArgumentException("Validation failed for: " + fields);
        }
    }
}
