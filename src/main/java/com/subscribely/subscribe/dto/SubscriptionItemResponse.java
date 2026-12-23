package com.subscribely.subscribe.dto;

import com.subscribely.subscribe.entity.SubscriptionItem;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubscriptionItemResponse {

    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;

    public SubscriptionItemResponse(SubscriptionItem item){
        this.id = item.getId();
        this.productId = item.getProduct().getId();
        this.productName = item.getProduct().getProductName();
        this.quantity = item.getQuantity();
    }

}
