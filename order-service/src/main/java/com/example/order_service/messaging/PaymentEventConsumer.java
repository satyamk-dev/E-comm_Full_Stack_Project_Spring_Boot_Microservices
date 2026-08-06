package com.example.order_service.messaging;

import com.example.order_service.dto.PaymentEvent;
import com.example.order_service.entity.Order;
import com.example.order_service.repository.OrderRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventConsumer {

    private final OrderRepository orderRepository;

    public PaymentEventConsumer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @RabbitListener(queues = RabbitMQConfig.PAYMENT_COMPLETED_QUEUE)
    public void consumePaymentCompleted(PaymentEvent event) {
        System.out.println("Received Payment Completed for Order ID: " + event.getOrderId());
        updateOrderStatus(event, "COMPLETED");
    }

    @RabbitListener(queues = RabbitMQConfig.PAYMENT_FAILED_QUEUE)
    public void consumePaymentFailed(PaymentEvent event) {
        System.out.println("Received Payment Failed for Order ID: " + event.getOrderId());
        updateOrderStatus(event, "CANCELLED");
    }

    private void updateOrderStatus(PaymentEvent event, String status) {
        orderRepository.findById(event.getOrderId()).ifPresent(order -> {
            order.setStatus(status);
            order.setPaymentStatus(event.getStatus());
            order.setTransactionId(event.getTransactionId());
            orderRepository.save(order);
        });
    }
}
