package com.orderflow.assistant.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RestController
@Slf4j
public class AskController {

    private static final String SYSTEM_PROMPT = """
            You are the OrderFlow support assistant.
            Answer briefly. If you don't know, say so.
            """;

    private final ChatClient chatClient;
    private final BigDecimal inputPerMillion;
    private final BigDecimal outputPerMillion;

    // Build the client once; ChatClient is thread-safe and reused for every request.
    public AskController(ChatClient.Builder builder,
                         @Value("${ai.pricing.input-per-million}") BigDecimal inputPerMillion,
                         @Value("${ai.pricing.output-per-million}") BigDecimal outputPerMillion) {
        this.chatClient = builder
                .defaultSystem(SYSTEM_PROMPT)
                .build();
        this.inputPerMillion = inputPerMillion;
        this.outputPerMillion = outputPerMillion;
    }

    @GetMapping("/ask")
    public String ask(@RequestParam("q") String question) {
        // A missing q already gives 400; this also rejects "", " " and similar.
        if (question.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "q must not be blank");
        }
        ChatResponse response = chatClient.prompt()
                .user(question)
                .call()
                .chatResponse();

        Usage usage = response.getMetadata().getUsage();
        long in = usage.getPromptTokens();
        long out = usage.getCompletionTokens();

        BigDecimal cost = inputPerMillion.multiply(BigDecimal.valueOf(in))
                .add(outputPerMillion.multiply(BigDecimal.valueOf(out)))
                .divide(BigDecimal.valueOf(1_000_000), 8, RoundingMode.HALF_UP);
        log.info("ask: inputTokens={} outputTokens={} total={} estCostUsd={}", in, out, in + out, cost);

        log.info("Total Tokens used: {}", response.getMetadata().getUsage().getTotalTokens());

        return response.getResult().getOutput().getText();
    }
}
