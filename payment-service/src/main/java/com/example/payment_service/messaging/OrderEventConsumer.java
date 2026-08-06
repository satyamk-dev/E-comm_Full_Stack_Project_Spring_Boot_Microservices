package com.example.payment_service.messaging;

import com.example.payment_service.dto.OrderEvent;
import com.example.payment_service.service.PaymentService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    private final PaymentService paymentService;

    public OrderEventConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_QUEUE)
    public void consumeOrderEvent(OrderEvent orderEvent) {
        System.out.println("Received OrderEvent for Order ID: " + orderEvent.getOrderId());
        if ("CREATED".equals(orderEvent.getStatus())) {
            paymentService.processDemoPayment(orderEvent);
        }
    }
}
