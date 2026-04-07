package com.chatbot.controller;

import com.chatbot.model.MessageRequest;
import com.chatbot.service.ChatbotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @Autowired
    private ChatbotService chatbotService;

    // browser test
    @GetMapping
    public String test() {
        return "Webhook working";
    }

    @PostMapping
    public String receiveMessage(@RequestBody MessageRequest request) {

        System.out.println("Incoming message: " + request.getMessage());

        return chatbotService.getReply(request.getMessage());
    }
}