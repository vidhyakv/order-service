package com.foodie.service;

import com.foodie.exception.ServerErrorException;
import com.foodie.exception.BadRequestException;
import com.foodie.exception.ResourceNotFoundException;
import com.foodie.model.response.OrderDetail;
import com.foodie.util.ErrorMessages;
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
                .orElseThrow(() -> new ServerErrorException(ErrorMessages.FAILED_TO_CREATE_ORDER));
    }

    public OrderDetail getOrderById(Long id) {
        if (id == null || id <= 0) {
            throw new BadRequestException(ErrorMessages.INVALID_ORDER_ID);
        }
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(ErrorMessages.ORDER_NOT_FOUND_WITH_ID, id)));
        return OrderDetail.from(order);
    }

    private Order saveOrThrow(Order order) {
        try {
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new ServerErrorException(String.format(ErrorMessages.FAILED_TO_SAVE_ORDER, e.getMessage()), e);
        }
    }
}