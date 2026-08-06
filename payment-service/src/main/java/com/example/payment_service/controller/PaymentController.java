package com.example.payment_service.controller;

import com.example.payment_service.entity.PaymentTransaction;
import com.example.payment_service.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<PaymentTransaction> getPaymentStatus(@PathVariable String transactionId) {
        return paymentService.getPaymentStatus(transactionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
