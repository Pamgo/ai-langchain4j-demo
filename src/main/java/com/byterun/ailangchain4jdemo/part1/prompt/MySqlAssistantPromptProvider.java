package com.byterun.ailangchain4jdemo.part1.prompt;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemoryProvider = "mysqlChatMemoryProvider")
public interface MySqlAssistantPromptProvider {
    //@SystemMessage("请用广东话回复我的内容")
    // current_date 为内置占位符，表示当前日期
    @SystemMessage(fromResource = "part1-prompt.txt")
    String chat(@MemoryId String memoryId, @UserMessage String userMessage);

    @SystemMessage(fromResource = "part1-prompt2.txt")
    String chat(@MemoryId String memoryId, @UserMessage String userMessage,
                @V("name") String name, @V("job") String job);
}
