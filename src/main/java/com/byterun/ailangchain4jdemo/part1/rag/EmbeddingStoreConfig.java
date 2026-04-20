package com.byterun.ailangchain4jdemo.part1.rag;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmbeddingStoreConfig {
    @Autowired
    private PineconeProperties pineconeProperties;
    @Autowired
    private EmbeddingModel embeddingModel;

    @Bean
    public EmbeddingStore<TextSegment> embeddingStore() {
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
}
