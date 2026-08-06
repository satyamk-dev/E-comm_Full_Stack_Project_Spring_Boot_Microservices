package com.example.product_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "products")
public class Product {
    
    @Id
    private String id;
    private String name;
    private String slug;
    private double price;
    private String image;
    private String category;
    
    @Column(length = 1000)
    private String description;
    
    private double rating;
    private boolean inStock;
    private String brand;

    public Product() {}

    public Product(String id, String name, String slug, double price, String image, String category, String description, double rating, boolean inStock, String brand) {
        this.id = id;
        this.name = name;
        this.slug = slug;
        this.price = price;
        this.image = image;
        this.category = category;
        this.description = description;
        this.rating = rating;
        this.inStock = inStock;
        this.brand = brand;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public boolean isInStock() { return inStock; }
    public void setInStock(boolean inStock) { this.inStock = inStock; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
}
