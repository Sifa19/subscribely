package com.subscribely.order.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

import com.subscribely.order.dto.OrderItemRequest;
import com.subscribely.product.entity.Product;

@Entity
@Table(name="order_items")
@Getter
@Setter
@NoArgsConstructor
public class OrderItem{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id",nullable = false)
    private Product product;
    
    @Column(nullable = false)
    private String productName;
    
    @NotNull 
    @Positive
    @Column(nullable = false)
    private Integer quantity;
    
    @NotNull
    @DecimalMin(value = "0.01")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;
    
    //Each OrderItem belongs to a single Order
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="order_id",nullable=false)
    private Order order;

    public OrderItem(OrderItemRequest orderItemRequest){
        this.quantity = orderItemRequest.getQuantity();
    }
}