package com.byterun.ailangchain4jdemo.part2.lostsystem.output;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

/**
 * 用户意图分析结果：判断用户是想登记丢失的物品，还是登记捡到的物品，还是想查询
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class IntentionOutput {
    @Description("意图分析，1-代表丢失信息登记，2-找到失物登记，3-失物查询，4-其他")
    private Integer intention;

    @Description("大模型输出结果")
    private String output;

    @Description("会话ID")
    private String sessionId;
}
