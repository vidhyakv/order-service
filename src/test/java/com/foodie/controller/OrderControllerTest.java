package com.foodie.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.foodie.model.enums.OrderStatus;
import com.foodie.model.request.CreateOrderRequest;
import com.foodie.model.request.OrderItemRequest;
import com.foodie.model.response.OrderResponse;
import com.foodie.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class OrderControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private OrderService orderService;

    @InjectMocks
    private OrderController orderController;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(orderController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void shouldCreateOrderAndReturn201() throws Exception {
        CreateOrderRequest request = new CreateOrderRequest(
                "cust_1",
                "resto_1",
                new BigDecimal("100.00"),
                OrderStatus.PLACED,
                List.of(new OrderItemRequest(1L, 2, new BigDecimal("50.00")))
        );

        when(orderService.createOrder(any(CreateOrderRequest.class)))
                .thenReturn(new OrderResponse(123L, "ExternalOrderId"));

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.orderId").value(123))
                .andExpect(jsonPath("$.externalOrderId").value("ExternalOrderId"));
    }

    @Test
    void shouldReturn400WhenRequestInvalid() throws Exception {
        String invalidJson = """
                {
                  "customerId": "",
                  "restaurantId": "resto_1",
                  "totalAmount": 100.00,
                  "status": "PLACED",
                  "items": [{ "itemId": 1, "quantity": 1, "price": 100.00 }]
                }
                """;

        mockMvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }
}


