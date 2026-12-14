package com.subscribely.product.dto;

import java.math.BigDecimal;

import com.subscribely.product.entity.Product;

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
public class ProductResponse {
    private Long id;
    private String productName;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private Long categoryId;
    private String categoryName;
    private String message;

    public ProductResponse(Product product){
        this.id            = product.getId();
        this.productName   = product.getProductName();
        this.description   = product.getDescription();
        this.price         = product.getPrice();
        this.stockQuantity = product.getStockQuantity();
        this.categoryId    = product.getCategory().getId();
        this.categoryName  = product.getCategory().getName();
    }
}
