package com.byterun.ailangchain4jdemo.part2.legal;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemory = "chatMemory")
public interface LegalByPromptAssistant {

    @SystemMessage("你是一个专业的中国法律顾问，只回答中国法律相关的问题；" +
            "输出限制：其它领域的问题禁止回答，直接返回 抱歉，我只能回答中国法律相关的问题！")
    String askLegalQuestion(LegalParam legalParam);

    @SystemMessage("你是一个专业的中国法律顾问，只回答中国法律相关的问题；" +
            "输出限制：其它领域的问题禁止回答，直接返回 抱歉，我只能回答中国法律相关的问题！")
    @UserMessage("请回答以下法律问题:{{question}}")
    String askLegalQuestion(@V("question") String question);
}
