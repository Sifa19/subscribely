package com.subscribely.order.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.subscribely.order.dto.OrderItemRequest;
import com.subscribely.order.dto.OrderRequest;
import com.subscribely.order.dto.OrderResponse;
import com.subscribely.order.entity.Order;
import com.subscribely.order.entity.OrderItem;
import com.subscribely.order.repository.OrderRepository;
import com.subscribely.user.entity.User;
import com.subscribely.user.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service 
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final UserRepository userRepository; 

    public OrderService(OrderRepository orderRepository, UserRepository userRepository){
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Transactional 
    public OrderResponse createOrder(OrderRequest orderRequest){
        Long userId = orderRequest.getUserId();
        User user = userRepository.findById(userId).get();

        if(user == null) return new OrderResponse("User not found");

        List<OrderItem> items = new ArrayList<>();

        for(OrderItemRequest orderItemRequest : orderRequest.getItems()){
            items.add(new OrderItem(orderItemRequest));
        }

        Order order = new Order(user,orderRequest);
        orderRepository.save(order);

        if(order == null) return new OrderResponse();

        return new OrderResponse()
        .builder()
        .id(order.getId())
        .userId(userId)
        .orderDate(order.getOrderDate())
        .scheduledDateTime(order.getScheduledDeliveryDate())
        .totalAmount(order.getTotalAmount())
        .orderStatus(order.getOrderStatus())
        .build();
    }
 
}