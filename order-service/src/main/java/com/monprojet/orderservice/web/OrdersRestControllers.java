package com.monprojet.orderservice.web;

import com.monprojet.orderservice.entities.Order;
import com.monprojet.orderservice.repository.OrderRepository;
import com.monprojet.orderservice.restclients.InventoryRestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class OrdersRestControllers {
    private OrderRepository orderRepository;
    private InventoryRestClient inventoryRestClient;

    public OrdersRestControllers(OrderRepository orderRepository, InventoryRestClient inventoryRestClient) {
        this.orderRepository = orderRepository;
        this.inventoryRestClient = inventoryRestClient;
    }

    @GetMapping("/orders")
    public List<Order> findAllOrders(){
        return orderRepository.findAll();
    }
    @GetMapping("/orders/{id}")
    public Order findOrderById(@PathVariable String id){
       return orderRepository.findById(id).get();
    }
}