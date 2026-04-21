package com.byterun.ailangchain4jdemo.config;

import com.byterun.ailangchain4jdemo.part1.rag.PineconeProperties;
import dev.langchain4j.community.model.dashscope.QwenEmbeddingModel;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "langchain4j.community.dashscope.embedding-model")
@Data
@Configuration
public class RagConfig {
    private String modelName;
    private String apiKey;

    @Autowired
    private PineconeProperties pineconeProperties;

    @Bean
    public EmbeddingModel embeddingModel() {
        return QwenEmbeddingModel.builder()
                .modelName(modelName)
                .apiKey(apiKey)
                .build();
    }

    @Bean
    public EmbeddingStore<TextSegment> embeddingStore(EmbeddingModel embeddingModel) {
        EmbeddingStore<TextSegment> store = PineconeEmbeddingStore.builder()
                .apiKey(pineconeProperties.getApiKey())
                .index(pineconeProperties.getIndex())
                .nameSpace(pineconeProperties.getNameSpace())
                .createIndex(
                        PineconeServerlessIndexConfig.builder()
                                .cloud(pineconeProperties.getCloud())
                                .region(pineconeProperties.getRegion())
                                // 指定索引向量维度，该维度与embeddingModel生成的向量维度一致
                                .dimension(embeddingModel.dimension())
                                .build()
                )
                .build();
        return store;
    }

    @Bean
    public ContentRetriever contentRetriever(EmbeddingModel embeddingModel,
                                             EmbeddingStore<TextSegment> embeddingStore) {
        return EmbeddingStoreContentRetriever.builder()
                .embeddingModel(embeddingModel)
                .embeddingStore(embeddingStore)
                .minScore(0.5)
                .maxResults(1)
                .build();
    }

}
