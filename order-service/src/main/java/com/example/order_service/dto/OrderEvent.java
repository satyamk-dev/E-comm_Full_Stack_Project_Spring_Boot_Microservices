package com.example.order_service.dto;

import java.math.BigDecimal;

public class OrderEvent {
    private Long orderId;
    private BigDecimal amount;
    private String status;

    public OrderEvent() {}

    public OrderEvent(Long orderId, BigDecimal amount, String status) {
        this.orderId = orderId;
        this.amount = amount;
        this.status = status;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
