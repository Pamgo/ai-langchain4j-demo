package com.byterun.ailangchain4jdemo.part1.memory;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MemoryChatConfig {
    private final ChatMemoryStore mySqlChatMemoryStore;
    public MemoryChatConfig(ChatMemoryStore mySqlChatMemoryStore) {
        this.mySqlChatMemoryStore = mySqlChatMemoryStore;
    }

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder().maxMessages(10)
                .build();
    }

    // 内存存储
    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return (memoryId) -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .chatMemoryStore(new InMemoryChatMemoryStore()) // 设置消息存储
                .chatMemoryStore(mySqlChatMemoryStore)
                .maxMessages(10)
                .build();
    }

    // mysql持久化存储
    @Bean
    public ChatMemoryProvider mysqlChatMemoryProvider() {
        return (memoryId) -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .chatMemoryStore(mySqlChatMemoryStore)
                .maxMessages(10)
                .build();
    }

}
