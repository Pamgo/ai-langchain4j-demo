package com.alison.ailangchain4jdemo;

import com.alison.ailangchain4jdemo.part1.prompt.MemoryPromptAssistant;
import com.alison.ailangchain4jdemo.part1.prompt.MySqlAssistantPromptProvider;
import com.alison.ailangchain4jdemo.part3.legal.LegalAssistant;
import com.alison.ailangchain4jdemo.part3.legal.LegalParam;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LegalPromptTests {
    @Autowired
    private LegalAssistant legalAssistant;

    @Test
    void contextLoads() {
    }
 
    @Test
    void testChatMemory() {
        /*String result = legalAssistant.askLegalQuestion(LegalParam.builder()
                .legal("著作权")
                .question("有哪些属于著作权相关的？")
                .build());*/
        String result = legalAssistant.askLegalQuestion("有哪些属于著作权相关的？");
        System.out.println(result);
    }

    @Test
    void testChatMemory2() {
        String result = legalAssistant.askLegalQuestion(LegalParam.builder()
                .legal("人工智能")
                .question("人工智能是什么？")
                .build());
        System.out.println(result);
    }

}
