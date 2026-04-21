package com.byterun.ailangchain4jdemo.part2.taobao;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        contentRetriever = "contentRetriever",
        tools = {"emsDateCalculatorTools"})
public interface TaobaoAssistant {

    @SystemMessage("你是淘宝机器人客服助手，专门回答淘宝客服相关问题")
    @UserMessage("我是用户:{{sessionId}}，我需要了解信息{{message}}")
    String search(@MemoryId String sessionId, @V("message") String message);
}
