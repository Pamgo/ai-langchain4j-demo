package com.byterun.ailangchain4jdemo.part2.lostsystem.assistant;

import com.byterun.ailangchain4jdemo.part2.lostsystem.config.ChatConfig;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        streamingChatModel = ChatConfig.QWEN_STREAM_BEAN,
        chatMemoryProvider = "lostChatMemoryProvider",
        tools = {"lostRegChatHistoryTools","lostPropertyTools"})
public interface LostPropertyAssistant {

    @SystemMessage(fromResource = "lostproperty-prompt.txt")
    @UserMessage("当前sessionId:{{sessionId}};用户消息:{{message}}")
    Flux<String> regProperty(@V("sessionId") String sessionId, @V("message") String message);
}
