package com.byterun.ailangchain4jdemo;

import com.byterun.ailangchain4jdemo.part1.tools.ToolsAssistant;
import com.byterun.ailangchain4jdemo.part2.product.ProductByToolsAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ToolsTests {
    @Autowired
    private ToolsAssistant toolsAssistant;
    @Autowired
    private ProductByToolsAssistant productByToolsAssistant;

    @Test
    void contextLoads() {
    }

    @Test
    void testChatMemory() {
        String result = toolsAssistant.chat("123", "1+1=?");
        System.out.println(result);
    }

    @Test
    void testChatMemory2() {
        String result = productByToolsAssistant.chat("123", "华为笔记本还有货吗？");
        System.out.println(result);
        String result2 = productByToolsAssistant.chat("123", "华为笔记本评价怎么样？");
        System.out.println(result2);
        String result3 = productByToolsAssistant.chat("123", "贵不贵？");
        System.out.println(result3);
        String result4 = productByToolsAssistant.chat("123", "大概多久可以送到？");
        System.out.println(result4);
    }

}
