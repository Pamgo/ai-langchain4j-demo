package com.byterun.ailangchain4jdemo.part2.lostsystem.output;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Data
public class IntentionOutput {
    @Description("意图分析，1-代表丢失信息登记，2-找到失物登记，3-失物查询，4-其他")
    private Integer intention;

    @Description("大模型输出结果")
    private String output;
}
