package com.example.order_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.order_service.dto.ProductResponse;

// FIX #9: Removed hardcoded url="http://localhost:8082" - Feign now uses Eureka service discovery
@FeignClient(name = "product-service")
public interface ProductClient {
    @GetMapping("/api/products/{slug}")
    ProductResponse getProductBySlug(@PathVariable("slug") String slug);
}
