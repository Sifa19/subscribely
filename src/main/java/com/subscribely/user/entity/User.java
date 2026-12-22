package com.subscribely.user.entity;

import com.subscribely.order.entity.Order;
import com.subscribely.order.entity.OrderStatus;
import com.subscribely.subscribe.entity.Subscription;
import com.subscribely.subscribe.entity.SubscriptionStatus;
import com.subscribely.user.dto.UserRequest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phoneNumber;

    @Embedded 
    private Address address;

    @Column(nullable = false)
    private boolean isActive = true;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(
        mappedBy = "user",
        cascade = {CascadeType.PERSIST, CascadeType.MERGE},
        fetch = FetchType.LAZY
    )
    private List<Order> orders = new ArrayList<>();

    @OneToMany(
        mappedBy = "user",
        cascade ={CascadeType.PERSIST, CascadeType.MERGE},
        fetch = FetchType.LAZY
    )
    private List<Subscription> subscriptions = new ArrayList<>();
    
    public void addOrder(Order order){
        orders.add(order);
        order.setUser(this);
    }

    public void removeOrder(Order order){
        orders.remove(order);
        order.setOrderStatus(OrderStatus.CANCELLED);
    }

    public void addSubscription(Subscription subscription){
        subscriptions.add(subscription);
        subscription.setUser(this);
    }

    public void cancelSubscription(Subscription subscription) {
        if (subscriptions.contains(subscription)) {
            subscription.setStatus(SubscriptionStatus.CANCELLED);
        }
    }

    public User(UserRequest userRequest){
        this.username = userRequest.getUsername();
        this.email = userRequest.getEmail();
        this.phoneNumber = userRequest.getPhoneNumber();
        this.address = new Address(userRequest.getAddress());
    }

    @PrePersist //Executed automatically right before a new entity is inserted/persisted into the database
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate //Executed automatically right before an existing entity is updated or synchronized with the database
    public void preUpdate() {
        updatedAt = LocalDateTime.now();    
    }

}