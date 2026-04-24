package com.example.demo.listener;

import com.example.demo.model.Order;
import com.example.demo.service.OrderService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderListener {

    private final OrderService orderService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public OrderListener(OrderService orderService) {
        this.orderService = orderService;
    }

    @RabbitListener(queues = "${queue.name}")
    public void consume(String message) {
        try {
            System.out.println("📥 Received: " + message);

            Order order = objectMapper.readValue(message, Order.class);

            orderService.processOrder(order);

        } catch (Exception e) {
            System.err.println("❌ Error processing message: " + e.getMessage());
            throw new RuntimeException(e); // important for retry handling later
        }
    }
}