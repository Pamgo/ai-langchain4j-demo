package com.byterun.ailangchain4jdemo.part1.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import org.springframework.stereotype.Component;

@Component("calculatorTools")
public class CalculatorTools {

    /**
     * 计算两个数字的和
     * @param memoryId 通过@ToolMemoryId可以接收大模型传过来的id
     * @return
     */
    @Tool(name = "sum", value = "计算两个数字的和")
    double sum(@ToolMemoryId String memoryId,
            @P(value = "加数1", required = true) double a,
               @P(value = "加数2", required = true) double b) {
        System.out.println(memoryId +",加法运算：" + a + " + " + b +"=" + (a + b));
        return a + b;
    }
}
