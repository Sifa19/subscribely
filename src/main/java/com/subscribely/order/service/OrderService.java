package com.subscribely.order.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.subscribely.exception.InsufficientStockException;
import com.subscribely.order.dto.OrderItemRequest;
import com.subscribely.order.dto.OrderItemResponse;
import com.subscribely.order.dto.OrderRequest;
import com.subscribely.order.dto.OrderResponse;
import com.subscribely.order.entity.Order;
import com.subscribely.order.entity.OrderItem;
import com.subscribely.order.entity.OrderStatus;
import com.subscribely.order.repository.OrderRepository;
import com.subscribely.product.entity.Product;
import com.subscribely.product.repository.ProductRepository;
import com.subscribely.user.entity.User;
import com.subscribely.user.repository.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service 
public class OrderService {
    
    private final OrderRepository orderRepository;
    private final UserRepository userRepository; 
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository,
        ProductRepository productRepository
    ){
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional 
    public OrderResponse createOrder(OrderRequest orderRequest){
        Long userId = orderRequest.getUserId();
        User user = userRepository.findById(userId)   
            .orElseThrow(()-> new EntityNotFoundException("User not found with id: " + userId));

        Set<Long> productIds = orderRequest.getItems().stream()
            .map(request -> request.getProductId())
            .collect(Collectors.toSet());

        if (productIds.size() < orderRequest.getItems().size()) {
            throw new IllegalArgumentException("Duplicate productId entries are not allowed in the same order");
        }

        Map<Long,Product> productsMap = productRepository.findAllByIdInAndIsActive(productIds,true)
            .stream()
            .collect(Collectors.toMap(Product::getId, Function.identity()));

        Order order = new Order(user,orderRequest);

        List<OrderItem> items = new ArrayList<>();
        List<OrderItemResponse> itemResponses  = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;

        for(OrderItemRequest orderItemRequest : orderRequest.getItems()){
            Long productId = orderItemRequest.getProductId();
            Product product = productsMap.get(productId);

            if (product == null) {
                throw new EntityNotFoundException("Product not found with id: " + productId);
            }

            if(product.getStockQuantity() < orderItemRequest.getQuantity()){
                throw new InsufficientStockException(
                    product.getProductName(),
                    orderItemRequest.getQuantity(),
                    product.getStockQuantity()
                );
            }

            product.setStockQuantity(product.getStockQuantity() - orderItemRequest.getQuantity());

            OrderItem orderItem = new OrderItem(orderItemRequest);
            orderItem.setProductName(product.getProductName());
            orderItem.setProduct(product);
            orderItem.setUnitPrice(product.getPrice());
            orderItem.setOrder(order);

            BigDecimal itemTotal = orderItem.getUnitPrice().multiply(BigDecimal.valueOf(orderItem.getQuantity()));
            totalAmount = totalAmount.add(itemTotal);
            
            itemResponses.add(new OrderItemResponse(orderItem,itemTotal));
            items.add(orderItem);
        }
        
        order.setTotalAmount(totalAmount);
        order.setItems(items);
        user.addOrder(order);

        Order savedOrder = orderRepository.save(order);

        return OrderResponse
            .builder()
            .id(savedOrder.getId())
            .userId(userId)
            .orderDate(savedOrder.getOrderDate())
            .scheduledDateTime(savedOrder.getScheduledDeliveryDate())
            .totalAmount(savedOrder.getTotalAmount())
            .orderStatus(savedOrder.getOrderStatus())
            .items(itemResponses)
            .message("Order Placed Successfully!")
            .build();
    }
 
    public OrderResponse getOrder(Long orderId){
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));

        return new OrderResponse(order,"Order Fetched Sucessfully!");
    }

    public List<OrderResponse> getUserOrders(Long userId) {
        List<OrderResponse> orders = orderRepository.findByUserId(userId).stream().map(order -> new OrderResponse(order)).toList();
        if(orders.isEmpty()) throw new EntityNotFoundException("Orders not found user with userId: " + userId);
        return orders;
    }

    @Transactional
    public OrderResponse cancelOrder(Long orderId){
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new EntityNotFoundException("Order not found with id: " + orderId));

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Order is already cancelled: " + orderId);
        }
        if (order.getOrderStatus() == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Cannot cancel a delivered order: " + orderId);
        }

        List<OrderItem> orderItems = order.getItems();

        if(orderItems == null || orderItems.isEmpty()){
            throw new EntityNotFoundException("No items found for order with id: " + orderId);
        }
        
        for(OrderItem orderItem : orderItems){
            Integer quantity = orderItem.getQuantity();
            Product product = orderItem.getProduct();
            product.setStockQuantity(product.getStockQuantity() + quantity);
        }

        order.setOrderStatus(OrderStatus.CANCELLED);
        Order updatedOrder = orderRepository.save(order);

        return new OrderResponse(updatedOrder,"Order cancelled successfully!");
    }
}