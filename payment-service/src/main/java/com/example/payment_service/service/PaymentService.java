package com.example.payment_service.service;

import com.example.payment_service.dto.OrderEvent;
import com.example.payment_service.dto.PaymentEvent;
import com.example.payment_service.entity.PaymentTransaction;
import com.example.payment_service.messaging.RabbitMQConfig;
import com.example.payment_service.repository.PaymentRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RabbitTemplate rabbitTemplate;
    private final Random random = new Random();

    public PaymentService(PaymentRepository paymentRepository, RabbitTemplate rabbitTemplate) {
        this.paymentRepository = paymentRepository;
        this.rabbitTemplate = rabbitTemplate;
    }

    public void processDemoPayment(OrderEvent orderEvent) {
        PaymentTransaction transaction = new PaymentTransaction();
        transaction.setOrderId(orderEvent.getOrderId());
        transaction.setAmount(orderEvent.getAmount());
        transaction.setCurrency("INR");
        transaction.setPaymentMethod("DEMO");
        transaction.setTransactionId(UUID.randomUUID().toString());
        
        // Randomly succeed or fail (80% success rate)
        boolean isSuccess = random.nextInt(10) < 8;
        
        if (isSuccess) {
            transaction.setStatus("SUCCESS");
        } else {
            transaction.setStatus("FAILED");
        }

        paymentRepository.save(transaction);

        // Publish event
        PaymentEvent paymentEvent = new PaymentEvent(
                transaction.getOrderId(),
                transaction.getStatus(),
                transaction.getTransactionId()
        );

        if (isSuccess) {
            rabbitTemplate.convertAndSend(RabbitMQConfig.PAYMENT_EXCHANGE, RabbitMQConfig.PAYMENT_COMPLETED_ROUTING_KEY, paymentEvent);
            System.out.println("Published Payment Completed Event for Order ID: " + orderEvent.getOrderId());
        } else {
            rabbitTemplate.convertAndSend(RabbitMQConfig.PAYMENT_EXCHANGE, RabbitMQConfig.PAYMENT_FAILED_ROUTING_KEY, paymentEvent);
            System.out.println("Published Payment Failed Event for Order ID: " + orderEvent.getOrderId());
        }
    }
    
    public Optional<PaymentTransaction> getPaymentStatus(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId);
    }
}
