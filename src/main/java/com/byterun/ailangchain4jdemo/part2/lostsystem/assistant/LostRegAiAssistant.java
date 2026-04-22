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
@SystemMessage(fromResource = "lostreg-prompt.txt")
public interface LostRegAiAssistant {

    @UserMessage("当前sessionId:{{sessionId}};用户消息:{{message}}")
    LostRegOutput lostReg(@V("sessionId") @MemoryId String sessionId, @V("message") String message);
}
