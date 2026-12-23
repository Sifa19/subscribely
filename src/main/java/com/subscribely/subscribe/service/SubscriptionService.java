package com.subscribely.subscribe.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.subscribely.product.entity.Product;
import com.subscribely.product.repository.ProductRepository;
import com.subscribely.subscribe.dto.SubscriptionItemRequest;
import com.subscribely.subscribe.dto.SubscriptionItemResponse;
import com.subscribely.subscribe.dto.SubscriptionRequest;
import com.subscribely.subscribe.dto.SubscriptionResponse;
import com.subscribely.subscribe.entity.FrequencyUnit;
import com.subscribely.subscribe.entity.Subscription;
import com.subscribely.subscribe.entity.SubscriptionItem;
import com.subscribely.subscribe.entity.SubscriptionStatus;
import com.subscribely.subscribe.respository.SubscriptionRepository;
import com.subscribely.user.entity.User;
import com.subscribely.user.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class SubscriptionService {
    
    private final SubscriptionRepository subscriptionRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public SubscriptionService(
        SubscriptionRepository subscriptionRepository,
        ProductRepository productRepository,
        UserRepository userRepository){
        this.subscriptionRepository = subscriptionRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    private LocalDate calculateNextRunDate(LocalDate time,Integer frequencyInterval, FrequencyUnit unit){

        switch (unit) {
            case FrequencyUnit.DAILY:
                return time.plusDays(frequencyInterval);
            case FrequencyUnit.WEEKLY:
                return time.plusWeeks(frequencyInterval);
            case FrequencyUnit.MONTHLY:
                return time.plusMonths(frequencyInterval);
            case FrequencyUnit.YEARLY:
                return time.plusYears(frequencyInterval);
            default:
                break;
        }
        
        return null;
    }

    @Transactional
    public SubscriptionResponse createSubscription(Long userId,SubscriptionRequest request){

        User user = userRepository.findById(userId)
            .orElseThrow(()-> new EntityNotFoundException("User not found with id "+ userId));

        List<SubscriptionItemRequest> subscriptionItemRequests = request.getItems();

        Set<Long> productIds = request.getItems().stream()
            .map(req -> req.getProductId())
            .collect(Collectors.toSet());

        if(productIds.size() != subscriptionItemRequests.size()){
            throw new IllegalArgumentException("Duplicate productId entries are not allowed in the same order");
        }

        Map<Long,Product> productsMap = productRepository.findAllByIdInAndIsActive(productIds,true)
            .stream()
            .collect(Collectors.toMap(Product::getId, Function.identity()));

        Integer frequencyInteger = request.getFrequencyInterval();
        FrequencyUnit unit = request.getFrequencyUnit();
        LocalDate startDate = LocalDate.now();
        LocalDate nexDate = calculateNextRunDate(startDate,frequencyInteger,unit);

        if(nexDate == null){
            throw new IllegalArgumentException("Not able to calculate next run date");
        }

        Subscription subscription = new Subscription();
        subscription.setUser(user);
        subscription.setFrequencyInterval(frequencyInteger);
        subscription.setFrequencyUnit(unit);
        subscription.setNextRunDate(nexDate);
        subscription.setStartDate(startDate);

        List<SubscriptionItemResponse> itemResponses = new ArrayList<>();

        for(SubscriptionItemRequest subscriptionItemRequest : subscriptionItemRequests){
            Long productId = subscriptionItemRequest.getProductId();
            Product product = productsMap.get(productId);

            if (product == null) {
                throw new EntityNotFoundException("Product not found or inactive with id: " + productId);
            }

            SubscriptionItem item = new SubscriptionItem(subscriptionItemRequest);
            item.setProduct(product);

            itemResponses.add(new SubscriptionItemResponse(
                item.getId(),
                productId,
                product.getProductName(),
                item.getQuantity()
            ));
            subscription.addItem(item);
        }

        Subscription savedSubscription = subscriptionRepository.save(subscription);

        return SubscriptionResponse
            .builder()
            .id(savedSubscription.getId())
            .frequencyInterval(savedSubscription.getFrequencyInterval())
            .frequencyUnit(savedSubscription.getFrequencyUnit())
            .startDate(savedSubscription.getStartDate())
            .nextRunDate(savedSubscription.getNextRunDate())
            .status(savedSubscription.getStatus())
            .items(itemResponses)
            .message("Subscription placed sucessfully")
            .build();

    }

    @Transactional(readOnly = true)
    public SubscriptionResponse getSubscriptionById(Long subscriptionId){

         Subscription subscription = subscriptionRepository.findById(subscriptionId)
        .orElseThrow(() -> new EntityNotFoundException(
            "Subscription not found with id: " + subscriptionId
        ));

        List<SubscriptionItemResponse> itemResponses  = new ArrayList<>();

        for(SubscriptionItem item : subscription.getItems()){
            SubscriptionItemResponse itemResponse = new SubscriptionItemResponse();

            Product product = item.getProduct();

            itemResponse.setId(item.getId());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setProductId(product.getId());
            itemResponse.setProductName(product.getProductName());

            itemResponses.add(itemResponse);
        }
        
        return new SubscriptionResponse(subscription,itemResponses,"Subscription Fetched Sucessfully!");
    }

    @Transactional(readOnly = true)
    public List<SubscriptionResponse> getSubscriptions(Long userId){

        List<Subscription> subscriptions = subscriptionRepository.findByUserIdWithItemsAndProducts(userId);
        if(subscriptions.isEmpty()){
            return Collections.emptyList();
        }

        return subscriptions
            .stream()
            .map(subscription ->{
                SubscriptionResponse response = new SubscriptionResponse(subscription);
                List<SubscriptionItemResponse> itemResponses = 
                    subscription
                    .getItems()
                    .stream()
                    .map(SubscriptionItemResponse::new)
                    .toList();

                response.setItems(itemResponses);
                return response;
            })
            .toList();
    }

    @Transactional
    public void updateSubscriptionStatus(Long subscriptionId,SubscriptionStatus status){
        
        if (status == null) {
            throw new IllegalArgumentException("Subscription status cannot be null");
        }

        Subscription subscription = subscriptionRepository.findById(subscriptionId)
            .orElseThrow(() -> new EntityNotFoundException(
                "Subscription not found with id: " + subscriptionId
            ));

        if(subscription.getStatus() == SubscriptionStatus.CANCELLED){
            throw new IllegalStateException("Cannot update a cancelled subscription");
        }
        
        subscription.setStatus(status);
    }
}
