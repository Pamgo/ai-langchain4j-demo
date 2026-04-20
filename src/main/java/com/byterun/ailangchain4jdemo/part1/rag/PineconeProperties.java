package com.byterun.ailangchain4jdemo.part1.rag;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "pinecone")
@Data
public class PineconeProperties {
    private String apiKey;
    private String index;
    private String nameSpace;
    private String cloud;
    private String region;
}
