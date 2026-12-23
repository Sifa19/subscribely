package com.subscribely.subscribe.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.subscribely.subscribe.dto.SubscriptionRequest;
import com.subscribely.subscribe.dto.SubscriptionResponse;
import com.subscribely.subscribe.service.SubscriptionService;

import jakarta.validation.Valid;

import java.util.List;

@RequestMapping("/api/v1/users/{userId}/subscriptions")
@RestController
public class SubscriptionController {
    
    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService){
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("")
    public ResponseEntity<SubscriptionResponse> createSubscription( 
        @PathVariable Long userId,
        @Valid @RequestBody SubscriptionRequest request){
        SubscriptionResponse response = subscriptionService.createSubscription(userId,request);
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    @GetMapping("/{subscriptionId}")
    public ResponseEntity<SubscriptionResponse> getSubscriptionById(
            @PathVariable Long subscriptionId) {

        return ResponseEntity.ok(
            subscriptionService.getSubscriptionById(subscriptionId)
        );
    }

    @GetMapping("")
    public ResponseEntity<List<SubscriptionResponse>> getSubscriptions(@PathVariable Long userId){
        List<SubscriptionResponse> subscriptions = subscriptionService.getSubscriptions(userId);
        return ResponseEntity.ok(subscriptions);
    }
}
