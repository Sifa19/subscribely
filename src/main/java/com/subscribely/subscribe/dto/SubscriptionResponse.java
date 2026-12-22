package com.subscribely.subscribe.dto;

import java.time.LocalDate;
import java.util.List;

import com.subscribely.subscribe.entity.FrequencyUnit;
import com.subscribely.subscribe.entity.SubscriptionStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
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
    
}
