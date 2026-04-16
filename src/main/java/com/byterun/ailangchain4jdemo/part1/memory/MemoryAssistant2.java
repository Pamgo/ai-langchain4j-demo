package com.byterun.ailangchain4jdemo.part1.memory;

import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemory = "chatMemory")
public interface MemoryAssistant2 {

    String chat(String userMessage);
}
