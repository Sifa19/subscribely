package com.subscribely.product.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.subscribely.product.entity.Product;

@Repository 
public interface ProductRepository extends JpaRepository<Product,Long>{

    @EntityGraph(attributePaths = {"category"})
    public List<Product> findAll();

    public Optional<Product> findByProductName(String productName);

    List<Product> findByIsActiveTrue();
    
    @EntityGraph(attributePaths = {"category"})
    Optional<Product> findByIdAndIsActiveTrue(Long id);
    
}
