package com.byterun.ailangchain4jdemo.part2.legal;

import dev.langchain4j.model.input.structured.StructuredPrompt;
import lombok.Builder;
import lombok.Data;

/**
 * 定义大模型输入入参
 */
@Builder
@Data
@StructuredPrompt("根据中国{{legal}}法律，解答以下问题，{{question}}。" +
        "如果问题与法律无关，请回答：抱歉，我只能回答中国法律相关的问题！") // 通过注解 @StructuredPrompt限定提示词规范
public class LegalParam {
    private String legal;
    private String question;
}
