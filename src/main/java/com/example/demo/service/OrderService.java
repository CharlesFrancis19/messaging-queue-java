package com.example.demo.service;

import com.example.demo.model.Order;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public void processOrder(Order order) {

        System.out.println("🔧 Processing order: " + order.getOrderId());

        // simulate logic
        if (order.getAmount() < 0) {
            throw new RuntimeException("Invalid amount");
        }

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("✅ Order processed: " + order.getOrderId());
    }
}