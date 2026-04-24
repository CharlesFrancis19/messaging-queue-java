package com.example.demo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue queue(org.springframework.core.env.Environment env) {
        return new Queue(env.getProperty("queue.name"), true);
    }
}