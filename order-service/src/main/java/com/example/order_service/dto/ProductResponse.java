package com.example.order_service.dto;

public class ProductResponse {
    private String id;
    private String slug;
    private Double price;
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}
