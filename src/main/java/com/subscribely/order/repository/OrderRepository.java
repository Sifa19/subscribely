package com.subscribely.order.repository;

import com.subscribely.order.entity.Order;
import com.subscribely.order.entity.OrderItem;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface  OrderRepository extends JpaRepository<Order,Long>{

    List<Order> findByUserId(Long userId);

}