package com.subscribely.order.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.subscribely.order.dto.OrderRequest;
import com.subscribely.order.dto.OrderResponse;
import com.subscribely.order.service.OrderService;

import jakarta.validation.Valid;

@RequestMapping("/api/v1/orders")
@RestController 
public class OrderController {

    private final OrderService orderService;
    
    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @PostMapping("")
    public OrderResponse createOrder(@RequestBody @Valid OrderRequest orderRequest){
        OrderResponse response = orderService.createOrder(orderRequest);
        return response;
    }
    
}
