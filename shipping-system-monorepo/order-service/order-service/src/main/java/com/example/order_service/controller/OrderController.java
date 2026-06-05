package com.example.orderservice.controller;

import com.example.orderservice.model.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostMapping("/create")
    public Order createOrder(@RequestBody Order order) {
        String inventoryUrl = "http://localhost:8082/api/inventory/check?sku=" + order.getProductSku() + "&qty=" + order.getQuantity();

        Boolean isAvailable = restTemplate.getForObject(inventoryUrl, Boolean.class);

        if (isAvailable != null && isAvailable) {
            order.setOrderStatus("CREATED");
            order.setPaymentStatus("PAID");
            return orderRepository.save(order);
        } else {
            order.setOrderStatus("REJECTED - OUT OF STOCK");
            order.setPaymentStatus("NOT_CHARGED");
            return orderRepository.save(order);
        }
    }

    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}