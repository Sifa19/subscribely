package com.subscribely.subscribe.dto;

import java.util.List;

import com.subscribely.subscribe.entity.FrequencyUnit;

import jakarta.persistence.Enumerated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class SubscriptionRequest {
    
    @NotNull(message = "Frequency unit is required")
    private FrequencyUnit frequencyUnit;

    @Positive(message = "Frequency interval must be greater than zero")
    @NotNull(message = "Frequency interval is required")
    private Integer frequencyInterval;

    @Valid
    @NotEmpty(message = "Subscription must contain at least one item")
    private List<SubscriptionItemRequest> items;
}
