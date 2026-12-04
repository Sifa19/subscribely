package com.subscribely.product.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.subscribely.category.entity.Category;
import com.subscribely.category.repository.CategoryRepository;
import com.subscribely.product.dto.ProductRequest;
import com.subscribely.product.dto.ProductResponse;
import com.subscribely.product.entity.Product;
import com.subscribely.product.repository.ProductRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class ProductService {
    
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository,CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Transactional 
    public ProductResponse createProduct(ProductRequest productRequest){

        Long categoryId = productRequest.getCategoryId();
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new EntityNotFoundException("Category not found with Id: " + categoryId));

        Product product = new Product(productRequest);
        product.setCategory(category);
        product.setActive(true);
        category.addProduct(product);

        Product savedProduct = productRepository.save(product);

        return ProductResponse.builder()
        .id(savedProduct.getId())
        .categoryId(categoryId)
        .productName(savedProduct.getProductName())
        .description(savedProduct.getDescription())
        .categoryName(category.getName())
        .stockQuantity(savedProduct.getStockQuantity())
        .price(savedProduct.getPrice())
        .message("Product added successfully")
        .build();
    }

    public ProductResponse getProductById(Long productId){
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new EntityNotFoundException("Product not found with Id: " + productId));
        
        return new ProductResponse(product);
    }

    public ProductResponse getProductByName(String productName){
        Product product = productRepository.findByProductName(productName)
            .orElseThrow(() -> new EntityNotFoundException("Product not found with name: " + productName));;
        return new ProductResponse(product);
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findByIsActiveTrue()
                .stream()
                .map(product -> new ProductResponse(product))
                .toList();
    }

    @Transactional 
    public ProductResponse updateProduct(Long productId,ProductRequest request){

        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new EntityNotFoundException("Product not found with id: " + productId));

        product.setProductName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());

        if (!product.getCategory().getId().equals(request.getCategoryId())) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new EntityNotFoundException("Category not found with id: " + request.getCategoryId()));
            product.setCategory(category);
        }

        return ProductResponse.builder()
            .id(product.getId())
            .categoryId(product.getCategory().getId())
            .categoryName(product.getCategory().getName())
            .productName(product.getProductName())
            .description(product.getDescription())
            .stockQuantity(product.getStockQuantity())
            .price(product.getPrice())
            .message("Product updated successfully")
            .build();
    }

    @Transactional 
    public String deactivateProduct(Long productId){

        Product product = productRepository.findById(productId)
            .orElseThrow(()-> new EntityNotFoundException("Product not found with id: " + productId));

        product.setActive(false);

        return "Product with id: "+productId+" deactivated";

    }

}
