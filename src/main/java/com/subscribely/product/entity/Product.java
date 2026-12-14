package com.subscribely.product.entity;

import java.math.BigDecimal;

import org.hibernate.annotations.SQLRestriction;

import com.subscribely.category.entity.Category;
import com.subscribely.product.dto.ProductRequest;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Entity 
@SQLRestriction("is_active = true") //Hibernate automatically filters out inactive rows from all standard queries.
@Table(name = "products")
public class Product {

    // Product with name, description, price, stock quantity, active flag and Category association

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String productName;

    @Column (nullable = false)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @PositiveOrZero 
    @Column (nullable = false)
    private Integer stockQuantity;

    @Column (nullable = false)
    private boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "category_id",nullable = false)
    private Category category;

    public Product(ProductRequest productRequest){
        this.productName  = productRequest.getProductName();
        this.description  = productRequest.getDescription();
        this.price        = productRequest.getPrice();
        this.stockQuantity= productRequest.getStockQuantity();
    }
    
}
