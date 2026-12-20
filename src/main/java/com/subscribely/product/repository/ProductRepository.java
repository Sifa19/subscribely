package com.subscribely.product.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.subscribely.product.entity.Product;
import com.subscribely.user.entity.User;

@Repository 
public interface ProductRepository extends JpaRepository<Product,Long>{

    @EntityGraph(attributePaths = {"category"})
    public List<Product> findAll();

    public Optional<Product> findByProductName(String productName);

    List<Product> findByIsActiveTrue();
    
    @EntityGraph(attributePaths = {"category"})
    Optional<Product> findByIdAndIsActiveTrue(Long id);

    List<Product> findAllByIdInAndIsActive(Set<Long> productIds, boolean isActive);
    
}
