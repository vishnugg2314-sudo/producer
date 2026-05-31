package com.example.artemis_producer.controller;

import com.example.artemis_producer.producer.MessageProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageProducer producer;

    public MessageController(MessageProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String send(@RequestParam String text) {
        producer.send(text);
        return "Sent: " + text;
    }
}
