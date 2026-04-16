package com.alison.ailangchain4jdemo;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.alison.ailangchain4jdemo.part1.prompt.MemoryPromptAssistant;
import com.alison.ailangchain4jdemo.part1.prompt.MySqlAssistantPromptProvider;
import com.alison.ailangchain4jdemo.part2.datatype.DefaultPromptAssistant;
import com.alison.ailangchain4jdemo.part2.datatype.UserDataType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DatatypePromptTests {
    @Autowired
    private DefaultPromptAssistant defaultPromptAssistant;
    @Test
    void contextLoads() {
    }

    @Test
    void testChatMemory() {
        int extractInt = defaultPromptAssistant.extractInt("我18岁了");
        System.out.println(extractInt);
        Long extractLong = defaultPromptAssistant.extractLong("我成年了，18岁了");
        System.out.println(extractLong);
        UserDataType extractUserDataType = defaultPromptAssistant.extractUserDataType("我叫张三,今年刚好18岁，我是软件开发工程师");
        System.out.println(JSONUtil.toJsonStr(extractUserDataType));
        boolean isGood = defaultPromptAssistant.isGood("我今天很开心");
        System.out.println(isGood);
        DefaultPromptAssistant.Eval extractEval = defaultPromptAssistant.extractEval("我今天很开心");
        System.out.println(extractEval);
    }


}
