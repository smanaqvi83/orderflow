package com.orderflow.assistant.web;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class AskController {

    private static final String SYSTEM_PROMPT = """
            You are the OrderFlow support assistant.
            Answer briefly. If you don't know, say so.
            """;

    private final ChatClient chatClient;

    // Build the client once; ChatClient is thread-safe and reused for every request.
    public AskController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem(SYSTEM_PROMPT)
                .build();
    }

    @GetMapping("/ask")
    public String ask(@RequestParam("q") String question) {
        // A missing q already gives 400; this also rejects "", " " and similar.
        if (question.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "q must not be blank");
        }
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
