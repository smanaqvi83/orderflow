package com.orderflow.assistant;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

// A dummy key lets the context start in tests without calling the model.
@SpringBootTest(properties = "spring.ai.openai.api-key=test-key")
class AssistantServiceApplicationTests {

    @Test
    void contextLoads() {
    }
}
