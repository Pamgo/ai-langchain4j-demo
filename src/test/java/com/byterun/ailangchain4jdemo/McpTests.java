package com.byterun.ailangchain4jdemo;

import com.byterun.ailangchain4jdemo.part1.mcp.McpAssistant;
import com.byterun.ailangchain4jdemo.part1.tools.ToolsAssistant;
import com.byterun.ailangchain4jdemo.part2.product.ProductByToolsAssistant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class McpTests {
    @Autowired
    private McpAssistant mcpAssistant;
    @Test
    void contextLoads() {
    }

    @Test
    void testMcp() {
        String chat = mcpAssistant.chat("java行情如何");
        System.out.println(chat);
    }
}
