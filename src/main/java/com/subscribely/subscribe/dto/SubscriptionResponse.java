package com.subscribely.subscribe.dto;

import java.time.LocalDate;
import java.util.List;

import com.subscribely.subscribe.entity.FrequencyUnit;
import com.subscribely.subscribe.entity.Subscription;
import com.subscribely.subscribe.entity.SubscriptionStatus;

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
public class SubscriptionResponse {

    private Long id;
    private FrequencyUnit frequencyUnit;
    private Integer frequencyInterval;
    private SubscriptionStatus status;
    private LocalDate startDate;
    private LocalDate nextRunDate;
    private List<SubscriptionItemResponse> items;
    private String message;

    public SubscriptionResponse(Subscription subscription, List<SubscriptionItemResponse> items,String message){
       this.id = subscription.getId();
       this.frequencyInterval = subscription.getFrequencyInterval();
       this.frequencyUnit = subscription.getFrequencyUnit();
       this.status = subscription.getStatus();
       this.startDate = subscription.getStartDate();
       this.nextRunDate = subscription.getNextRunDate();
       this.items = items;
       this.message = message;
    }

    public SubscriptionResponse(Subscription subscription){
       this.id = subscription.getId();
       this.frequencyInterval = subscription.getFrequencyInterval();
       this.frequencyUnit = subscription.getFrequencyUnit();
       this.status = subscription.getStatus();
       this.startDate = subscription.getStartDate();
       this.nextRunDate = subscription.getNextRunDate();
    }
    
}
