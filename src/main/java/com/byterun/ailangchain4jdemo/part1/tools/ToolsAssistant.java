package com.byterun.ailangchain4jdemo.part1.tools;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * 用户 → 应用程序 → LLM大模型 → Function/Tool → 应用程序 → LLM大模型 → 用户
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools = {"calculatorTools"})
public interface ToolsAssistant {

    String chat(@MemoryId String memoryId, @UserMessage String message);
}
