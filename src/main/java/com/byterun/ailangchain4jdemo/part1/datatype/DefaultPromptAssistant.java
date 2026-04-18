package com.byterun.ailangchain4jdemo.part1.datatype;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * # AI Services 支持的返回类型
 * - 字符串：String
 * - 基本类型：boolean / byte / short / int / long / float / double
 * - 对象类型：Boolean / Byte / Short / Integer / Long / Float / Double / BigDecimal
 * - 时间类型：Date / LocalDate / LocalTime / LocalDateTime
 * - 集合类型：List&lt;String&gt; / Set&lt;String&gt;
 * - 枚举类型：Enum
 * - 自定义 POJO
 * - 自定义 Result<T>
 * - Flux
 * - 大模型回复消息：AiMessage
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "myQwenChatModel",
        chatMemory = "chatMemory")
public interface DefaultPromptAssistant {

    @SystemMessage("输出一个int类型数字,{{it}}")
    int extractInt(String text);

    @SystemMessage("输出一个long类型数字,{{it}}")
    Long extractLong(String text);

    @SystemMessage("输出 userDataType 信息")
    UserDataType extractUserDataType(String text);

    @SystemMessage("{{it}} 是否为好评？")
    boolean isGood(String text);

    @SystemMessage("分析{{it}}的评价类型")
    Eval extractEval(String text);

    enum Eval{
        POSITIVE, NEGATIVE
    }
}
