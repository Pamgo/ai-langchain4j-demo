package com.byterun.ailangchain4jdemo.part2.lostsystem.config;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatMemoryConfig {

    // 基于内存回话存储
    @Bean("lostChatMemoryProvider")
    public ChatMemoryProvider lostChatMemoryProvider(ChatMemoryStore lostChatMemoryStore) {
        return (id) -> MessageWindowChatMemory.builder().maxMessages(28)
                .id(id)
                .chatMemoryStore(lostChatMemoryStore)
                .build();
    }

    @Bean("lostChatMemoryStore")
    public ChatMemoryStore lostChatMemoryStore() {
        return new InMemoryChatMemoryStore();
    }
}
