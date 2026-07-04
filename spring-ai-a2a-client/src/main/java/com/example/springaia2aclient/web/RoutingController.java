package com.example.springaia2aclient.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoutingController {
    private static final Logger logger = LoggerFactory.getLogger(RoutingController.class);

    private final ChatClient chatClient;

    public RoutingController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @PostMapping("/chat")
    public String chat(@RequestBody String userMessage) {
        logger.info("Received user message: {}", userMessage);

        String response = this.chatClient.prompt().user(userMessage).call().content();

        logger.info("Response: {}", response);
        return response;
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }

}
