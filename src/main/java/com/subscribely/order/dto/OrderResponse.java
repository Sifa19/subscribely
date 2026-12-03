package com.subscribely.order.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.subscribely.order.entity.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class OrderResponse {
    private Long id;
    private Long userId;
    private LocalDateTime orderDate;
    private LocalDateTime scheduledDateTime;
    private BigDecimal totalAmount;
    private OrderStatus orderStatus;
    private List<OrderItemResponse> items;
    private String message;

    public OrderResponse(String message){
        this.message = message;
    }
}
