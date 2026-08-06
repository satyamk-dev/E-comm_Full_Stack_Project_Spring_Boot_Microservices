package com.example.payment_service.dto;

public class PaymentEvent {
    private Long orderId;
    private String status;
    private String transactionId;

    public PaymentEvent() {}

    public PaymentEvent(Long orderId, String status, String transactionId) {
        this.orderId = orderId;
        this.status = status;
        this.transactionId = transactionId;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
}
