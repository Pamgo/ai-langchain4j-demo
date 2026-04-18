package com.byterun.ailangchain4jdemo.part2.lostsystem.config;

import dev.langchain4j.community.model.dashscope.QwenStreamingChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Data
@ConfigurationProperties(prefix = "langchain4j.community.dashscope.streaming-chat-model")
@Configuration
public class ChatConfig {
    private String modelName;
    private String apiKey;

    public static final String QWEN_STREAM_BEAN = "qwenQaQStreamingChatModel";

    @Bean(QWEN_STREAM_BEAN)
    public StreamingChatModel qwenQaQStreamingChatModel() {
        return QwenStreamingChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .build();
    }
}
