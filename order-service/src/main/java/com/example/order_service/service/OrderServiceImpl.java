package com.example.order_service.service;

import com.example.order_service.client.ProductClient;
import com.example.order_service.client.UserClient;
import com.example.order_service.dto.*;
import com.example.order_service.entity.Order;
import com.example.order_service.entity.OrderItem;
import com.example.order_service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserClient userClient;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate;

    @Override
    public OrderResponse placeOrder(OrderRequest request) {
        // 1. Verify user exists
        try {
            userClient.getUserById(request.getUserId());
        } catch (Exception e) {
            throw new RuntimeException("User not found or invalid: " + e.getMessage());
        }

        // 2. Create Order
        Order order = new Order();
        order.setUserId(request.getUserId());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus("CREATED");
        
        double totalAmount = 0.0;
        List<OrderItem> orderItems = new ArrayList<>();

        // 3. Verify each product and calculate total price
        for (OrderItemRequest itemReq : request.getItems()) {
            ProductResponse product;
            try {
                product = productClient.getProductBySlug(itemReq.getProductId());
            } catch (Exception e) {
                throw new RuntimeException("Product not found: " + itemReq.getProductId());
            }
            
            OrderItem orderItem = new OrderItem();
            orderItem.setProductId(product.getSlug()); // or product.getId() depending on how frontend sends it
            orderItem.setQuantity(itemReq.getQuantity());
            orderItem.setPrice(product.getPrice());
            orderItem.setOrder(order);
            
            totalAmount += product.getPrice() * itemReq.getQuantity();
            orderItems.add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        order.setItems(orderItems);
        order.setPaymentStatus("PENDING");

        Order savedOrder = orderRepository.save(order);
        
        // Publish order created event for payment-service
        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrderId(savedOrder.getId());
        orderEvent.setAmount(new java.math.BigDecimal(totalAmount));
        orderEvent.setStatus(savedOrder.getStatus());
        
        rabbitTemplate.convertAndSend(
                com.example.order_service.messaging.RabbitMQConfig.ORDER_EXCHANGE,
                com.example.order_service.messaging.RabbitMQConfig.ORDER_ROUTING_KEY,
                orderEvent
        );
        System.out.println("Published Order Created Event for Order ID: " + savedOrder.getId());

        return mapToResponse(savedOrder);
    }

    @Override
    public List<OrderResponse> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setUserId(order.getUserId());
        response.setTotalAmount(order.getTotalAmount());
        response.setStatus(order.getStatus());
        response.setOrderDate(order.getOrderDate());

        List<OrderItemResponse> itemResponses = order.getItems().stream().map(item -> {
            OrderItemResponse itemResponse = new OrderItemResponse();
            itemResponse.setId(item.getId());
            itemResponse.setProductId(item.getProductId());
            itemResponse.setQuantity(item.getQuantity());
            itemResponse.setPrice(item.getPrice());
            return itemResponse;
        }).collect(Collectors.toList());

        response.setItems(itemResponses);
        return response;
    }
}
