package com.example.chatbot.controller;

import com.example.chatbot.dto.MessageRequest;
import com.example.chatbot.dto.MessageResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    @PostMapping("/webhook")
    public MessageResponse receiveMessage(@RequestBody MessageRequest request) {

        logger.info("Incoming message from {}: {}", request.getSender(), request.getMessage());

        String msg = request.getMessage().toLowerCase();
        String reply;

        if (msg.equals("hi")) {
            reply = "Hello";
        } else if (msg.equals("bye")) {
            reply = "Goodbye";
        } else {
            reply = "Sorry, I did not understand";
        }

        return new MessageResponse(reply);
    }
}