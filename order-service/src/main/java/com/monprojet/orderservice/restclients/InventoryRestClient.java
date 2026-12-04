package com.monprojet.orderservice.restclients;
import com.monprojet.orderservice.interceptors.FeignInterceptor;
import com.monprojet.orderservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
@FeignClient(url = "http://localhost:8087", name = "inventory-service" , configuration = FeignInterceptor.class)
public interface InventoryRestClient {
    @GetMapping("/api/products")
    List<Product> getAllProducts();
    @GetMapping("/api/products/{id}")
    Product findProductById(@PathVariable String id);
}