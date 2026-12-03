package com.subscribely.order.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.subscribely.user.dto.AddressDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class OrderCreateRequest {
    
    @NotNull 
    private Long userId;

    @NotNull 
    @Future(message = "Scheduled delivery date must be in the future")
    private LocalDateTime scheduledDeliveryDate;

    @NotEmpty(message = "Order must contain at least one item") 
    @Valid
    List<OrderItemRequest> items;

    @NotEmpty(message = "Address should not be empty")
    @Valid 
    private AddressDto deliveryAddress;
}
