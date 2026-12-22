package com.subscribely.subscribe.service;

import org.springframework.stereotype.Service;

import com.subscribely.subscribe.respository.SubscriptionRepository;

@Service
public class SubscriptionService {
    
    private final SubscriptionRepository subscribeRepository;

    public SubscriptionService(SubscriptionRepository subscribeRepository){
        this.subscribeRepository = subscribeRepository;
    }

}
