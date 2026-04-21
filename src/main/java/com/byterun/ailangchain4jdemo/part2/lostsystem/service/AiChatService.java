package com.byterun.ailangchain4jdemo.part2.lostsystem.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.dashscope.utils.JsonUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.aop.ChatFlow;
import com.byterun.ailangchain4jdemo.part2.lostsystem.assistant.LostIntentionAiAssistant;
import com.byterun.ailangchain4jdemo.part2.lostsystem.assistant.LostPropertyAssistant;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostPropertyMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegChatHistoryMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostProperty;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostReg;
import com.byterun.ailangchain4jdemo.part2.lostsystem.assistant.LostRegAiAssistant;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostRegChatHistory;
import com.byterun.ailangchain4jdemo.part2.lostsystem.output.IntentionOutput;
import com.byterun.ailangchain4jdemo.part2.lostsystem.output.LostPropertyOutput;
import com.byterun.ailangchain4jdemo.part2.lostsystem.output.LostRegOutput;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingSearchResult;
import dev.langchain4j.store.embedding.EmbeddingStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class AiChatService {
    private final LostIntentionAiAssistant lostIntentionAiAssistant;
    private final LostRegAiAssistant lostRegAiAssistant;
    private final LostRegMapper lostRegMapper;
    private final LostPropertyAssistant lostPropertyAssistant;
    private final LostPropertyMapper lostPropertyMapper;

    @ChatFlow
    public String chatSse(String userId, String message) {
        // 用户意图
        IntentionOutput intentionOutput = lostIntentionAiAssistant.intention(userId, message);
        log.info("用户意图：{}", JSONUtil.toJsonStr(intentionOutput));
        Integer intention = intentionOutput.getIntention();
        return switch (intention) {
            case 1 ->  // 失物登记
                    this.regLost(userId, message, intention);
            case 2 -> // 拾取失物登记
                    this.findRegLostProperty(userId, message);
            case 3 -> // 失物查询
                    this.findLostProperty(userId, message);
            case 4 -> // 其他
                    intentionOutput.getOutput();
            default -> intentionOutput.getOutput();
        };
    }

    private String findLostProperty(String userId, String message) {
        StringBuilder sb = new StringBuilder();
        lostPropertyAssistant.queryLostProperty(userId, message).doOnNext(sb::append).blockLast();
        log.info("失物查询结果：{}", sb.toString());
        return sb.toString();
    }

    private String findRegLostProperty(String userId, String message) {
        StringBuilder sb = new StringBuilder();
        LostPropertyOutput lostPropertyOutput = lostPropertyAssistant.regProperty(userId, message);
        log.info("失物查询结果：{}", JSONUtil.toJsonStr(lostPropertyOutput));
        //LostPropertyOutput lostPropertyOutput = JsonUtils.fromJson(sb.toString(), LostPropertyOutput.class);
        if (lostPropertyOutput.isCompleted()) {
            LostProperty lostProperty = new LostProperty();
            BeanUtil.copyProperties(lostPropertyOutput, lostProperty);
            lostPropertyMapper.insertOrUpdate(lostProperty);
        }
        return lostPropertyOutput.getOutput();
    }

    private String regLost(String userId, String message, int intention) {
        LostRegOutput lostRegOutput = lostRegAiAssistant.lostReg(userId, message);
        log.info("失物登记结果：{}", JSONUtil.toJsonStr(lostRegOutput));
        if (1 == intention && lostRegOutput.getIsCompleted()) {
            LostReg lostReg = new LostReg();
            BeanUtil.copyProperties(lostRegOutput, lostReg);
            lostRegMapper.insertOrUpdate(lostReg);
        }
        return lostRegOutput.getOutput();
    }

    @Autowired
    private EmbeddingModel embeddingModel;
    @Autowired
    private EmbeddingStore<TextSegment> embeddingStore;
    public String embeddingIndex() {
        List<LostProperty> lostProperties = lostPropertyMapper.selectList(null);
        List<String> propertyList = lostProperties.stream()
                .map(JSONUtil::toJsonStr).toList();
        List<TextSegment> textSegments = propertyList.stream().map(TextSegment::from).toList();
        Response<List<Embedding>> embeddedAll = embeddingModel.embedAll(textSegments);
        embeddingStore.addAll(embeddedAll.content(), textSegments);
        return "ok";
    }

    public List<String> embeddingQuery(String message) {
        EmbeddingSearchRequest request = EmbeddingSearchRequest.builder()
                .queryEmbedding(embeddingModel.embed(message).content())
                .minScore(0.7).maxResults(2).build();
        EmbeddingSearchResult<TextSegment> search = embeddingStore.search(request);
        return search.matches().stream().map(match -> match.embedded().text()).toList();
    }
}
