package com.byterun.ailangchain4jdemo.part1.memory;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemoryProvider = "mysqlChatMemoryProvider")
public interface MySqlMemoryAssistantProvider {

    String chat(@MemoryId String memoryId, @UserMessage String userMessage);
}
