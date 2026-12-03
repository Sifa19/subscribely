package com.subscribely.product.dto;

import java.math.BigDecimal;

import com.subscribely.category.dto.CategoryRequest;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class ProductRequest {

    @NotBlank(message = "Product name must not be blank")
    private String productName;

    @NotBlank(message = "Description must not be blank")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @PositiveOrZero(message = "Stock quantity cannot be negative")
    private Integer stockQuantity;

    private boolean isActive = true;

    @NotNull (message = "Category ID is required")
    private Long categoryId;
    
}
