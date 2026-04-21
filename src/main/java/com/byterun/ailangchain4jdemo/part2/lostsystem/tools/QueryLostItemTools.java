package com.byterun.ailangchain4jdemo.part2.lostsystem.tools;

import cn.hutool.json.JSONUtil;
import com.alibaba.dashscope.utils.JsonUtils;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.rag.content.Content;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.query.Query;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component("queryLostItemTools")
public class QueryLostItemTools {
    @Autowired
    private ContentRetriever contentRetriever;

    @Tool(value = "根据物品名称和特征查询物品登记信息", name = "queryLostItem")
    public List<String> queryLostItem(@P("物品名称和特征") String lostItemFeature) {
        log.info("根据物品名称和特征查询物品登记信息，{}", lostItemFeature);
        List<Content> retrieve = contentRetriever.retrieve(Query.from(lostItemFeature));
        List<String> list = retrieve.stream().map(r -> r.textSegment().text()).toList();
        log.info("根据物品名称和特征查询物品登记结果:{}", JSONUtil.toJsonStr(list));
        return list;
    }
}
