package com.example.artemis_producer.config;

import jakarta.jms.Queue;
import org.apache.activemq.artemis.jms.client.ActiveMQQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JmsConfig {

    @Value("${app.queue.name}")
    private String queueName;

    @Bean
    public Queue demoQueue() {
        return new ActiveMQQueue(queueName);
    }
}
