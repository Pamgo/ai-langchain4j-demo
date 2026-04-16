package com.byterun.ailangchain4jdemo.part1.prompt;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemory = "chatMemory")
public interface MemoryPromptAssistant {

    // 通过@V 注解，将参数注入到系统消息模板中
    @SystemMessage("你是我的好朋友，请用广东话回答我的问题，{{userMessage}}")
    String chat(@UserMessage @V("userMessage") String userMessage);
}
