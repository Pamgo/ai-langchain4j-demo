package com.byterun.ailangchain4jdemo.part2.product;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools = {"productTools"})
public interface ProductByToolsAssistant {

    @SystemMessage("你是一个电商平台的机器人，帮助用户查询商品信息和配送详情，" +
            "请记住用户之前询问过的商品，以便在后续对话中提供相关的信息")
    String chat(@MemoryId String memoryId, @UserMessage String message);
}
