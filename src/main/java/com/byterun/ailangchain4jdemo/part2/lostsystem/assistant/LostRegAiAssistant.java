package com.byterun.ailangchain4jdemo.part2.lostsystem.assistant;

import com.byterun.ailangchain4jdemo.part2.lostsystem.output.IntentionOutput;
import com.byterun.ailangchain4jdemo.part2.lostsystem.output.LostRegOutput;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        streamingChatModel = "qwenStreamingChatModel",
        chatMemoryProvider = "lostChatMemoryProvider",
        tools = {"lostRegChatHistoryTools","lostRegTools"})
public interface LostRegAiAssistant {

    @SystemMessage(fromResource = "intention-prompt.txt")
    @UserMessage("当前sessionId:{{sessionId}};用户消息:{{message}}")
    IntentionOutput intention(@V("sessionId") String sessionId, @V("message") String message);

    @SystemMessage(fromResource = "lostreg-prompt.txt")
    @UserMessage("当前sessionId:{{sessionId}};用户消息:{{message}}")
    LostRegOutput lostReg(@V("sessionId") String sessionId, @V("message") String message);
}
