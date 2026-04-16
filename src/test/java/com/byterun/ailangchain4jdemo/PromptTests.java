package com.byterun.ailangchain4jdemo;

import com.byterun.ailangchain4jdemo.part1.prompt.MemoryPromptAssistant;
import com.byterun.ailangchain4jdemo.part1.prompt.MySqlAssistantPromptProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class PromptTests {
    @Autowired
    private MySqlAssistantPromptProvider mySqlAssistantPromptProvider;
    @Autowired
    private MemoryPromptAssistant memoryPromptAssistant;

    @Test
    void contextLoads() {
    }

    @Test
    void testChatMemory() {
        //String chat = mySqlAssistantPromptProvider.chat("1", "我是谁？");
        //String chat = mySqlAssistantPromptProvider.chat("1", "今天是几号？");
        String chat = mySqlAssistantPromptProvider.chat("3", "你多大了",
                "张三","18");
        System.out.println( chat);
    }

    @Test
    void testChatMemory2() {
        String chat = memoryPromptAssistant.chat( "我是谁？");
        System.out.println( chat);
    }

}
