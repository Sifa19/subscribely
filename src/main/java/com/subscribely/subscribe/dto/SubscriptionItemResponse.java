package com.subscribely.subscribe.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class SubscriptionItemResponse {

    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    
}
