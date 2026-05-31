package com.example.artemis_producer.producer;

import jakarta.jms.Queue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    private static final Logger log = LoggerFactory.getLogger(MessageProducer.class);

    private final JmsTemplate jmsTemplate;
    private final Queue demoQueue;

    public MessageProducer(JmsTemplate jmsTemplate, Queue demoQueue) {
        this.jmsTemplate = jmsTemplate;
        this.demoQueue = demoQueue;
    }

    public void send(String message) {
        jmsTemplate.convertAndSend(demoQueue, message);
        log.info("📤 Sent: '{}'", message);
    }
}
