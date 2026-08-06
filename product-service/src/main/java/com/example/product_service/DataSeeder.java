package com.example.product_service;

import com.example.product_service.entity.Category;
import com.example.product_service.entity.Product;
import com.example.product_service.repository.CategoryRepository;
import com.example.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() == 0) {
            System.out.println("Seeding categories...");
            categoryRepository.saveAll(Arrays.asList(
                new Category("c1", "Electronics", "electronics", "https://images.unsplash.com/photo-1498049794561-7780e7231661?w=800&q=80"),
                new Category("c2", "Fashion", "fashion", "https://images.unsplash.com/photo-1445205170230-053b83016050?w=800&q=80"),
                new Category("c3", "Home & Garden", "home-garden", "https://images.unsplash.com/photo-1484154218962-a197022b5858?w=800&q=80"),
                new Category("c4", "Sports", "sports", "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=800&q=80"),
                new Category("c5", "Beauty", "beauty", "https://images.unsplash.com/photo-1596462502278-27bf85033e5a?w=800&q=80")
            ));
        }

        if (productRepository.count() == 0) {
            System.out.println("Seeding products...");
            productRepository.saveAll(Arrays.asList(
                new Product("p1", "Premium Wireless Headphones", "premium-wireless-headphones", 299.99, "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=800&q=80", "electronics", "High-fidelity audio with active noise cancellation and 30-hour battery life.", 4.8, true, "SoundMax"),
                new Product("p2", "Minimalist Chronograph Watch", "minimalist-watch", 199.50, "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=800&q=80", "fashion", "Elegant timepiece featuring a matte black dial and premium leather strap.", 4.6, true, "ChronoStyle"),
                new Product("p3", "Smart Home Hub", "smart-home-hub", 149.00, "https://images.unsplash.com/photo-1558089687-f282ffcbc126?w=800&q=80", "electronics", "Control all your smart devices from one central command center with voice integration.", 4.5, true, "TechNest"),
                new Product("p4", "Ergonomic Office Chair", "ergonomic-office-chair", 349.99, "https://images.unsplash.com/photo-1505843490538-5133c6c7d0e1?w=800&q=80", "home-garden", "Fully adjustable lumbar support and breathable mesh design for all-day comfort.", 4.7, false, "ErgoFit"),
           ));
        }
    }
}
