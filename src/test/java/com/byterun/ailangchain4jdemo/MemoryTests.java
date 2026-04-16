package com.byterun.ailangchain4jdemo;

import com.byterun.ailangchain4jdemo.part1.memory.MemoryAssistant;
import com.byterun.ailangchain4jdemo.part1.memory.MemoryAssistant2;
import com.byterun.ailangchain4jdemo.part1.memory.MemoryAssistantProvider;
import com.byterun.ailangchain4jdemo.part1.memory.MySqlMemoryAssistantProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MemoryTests {
    @Autowired
    private ChatModel myQwenChatModel;
    @Autowired
    private MemoryAssistant2 memoryAssistant2;
    @Autowired
    private MemoryAssistantProvider memoryAssistantProvider;
    @Autowired
    private MySqlMemoryAssistantProvider mySqlMemoryAssistantProvider;

    @Test
    void contextLoads() {
    }

    @Test
    void testChatMemory() {
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.builder().maxMessages(10).build();
        MemoryAssistant memoryAssistant = AiServices.builder(MemoryAssistant.class)
                .chatModel(myQwenChatModel)
                .chatMemory(chatMemory)
                .build();
        String result = memoryAssistant.chat("你好，我的名字叫alison");
        System.out.println( result);
        String result2 = memoryAssistant.chat("我的名字叫什么");
        System.out.println( result2);
    }

    @Test
    void testChatMemory2() {
        String chat = memoryAssistant2.chat("你好，我的名字叫alison");
        System.out.println( chat);
        String chat2 = memoryAssistant2.chat("我的名字叫什么");
        System.out.println( chat2);
    }

    @Test
    void testChatMemory3() {
        String chat = memoryAssistantProvider.chat("1", "你好，我的名字叫alison");
        System.out.println( chat);
        String chat2 = memoryAssistantProvider.chat("1", "我的名字叫什么");
        System.out.println( chat2);
        String chat3 = memoryAssistantProvider.chat("2", "我的名字叫什么");
        System.out.println( chat3);
        String chat4 = memoryAssistantProvider.chat("2", "我的名字叫alison2");
        System.out.println( chat4);
        String chat5 = memoryAssistantProvider.chat("2", "我的名字叫什么");
        System.out.println( chat5);
    }

    @Test
    void testChatMemory4() {
        String chat = mySqlMemoryAssistantProvider.chat("1", "你好，我的名字叫alison");
        System.out.println( chat);
        String chat2 = mySqlMemoryAssistantProvider.chat("1", "我的名字叫什么");
        System.out.println( chat2);
        String chat3 = mySqlMemoryAssistantProvider.chat("2", "我的名字叫什么");
        System.out.println( chat3);
        String chat4 = mySqlMemoryAssistantProvider.chat("2", "我的名字叫alison2");
        System.out.println( chat4);
        String chat5 = mySqlMemoryAssistantProvider.chat("2", "我的名字叫什么");
        System.out.println( chat5);
    }
}
