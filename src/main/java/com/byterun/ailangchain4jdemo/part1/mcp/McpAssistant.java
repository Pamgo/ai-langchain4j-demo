package com.byterun.ailangchain4jdemo.part1.mcp;


import com.byterun.ailangchain4jdemo.part2.lostsystem.config.ChatConfig;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        streamingChatModel = ChatConfig.QWEN_STREAM_BEAN,
        chatMemory = "chatMemory",
        toolProvider = "mcpToolProvider")
public interface McpAssistant {

    String chat(@UserMessage String message);

    Flux<String> chatStream(@UserMessage String message);
}
