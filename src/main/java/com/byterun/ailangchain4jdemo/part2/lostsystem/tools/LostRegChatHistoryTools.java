package com.byterun.ailangchain4jdemo.part2.lostsystem.tools;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.bean.ChatHistory;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegChatHistoryMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostRegChatHistory;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 查询用户历史会话记录工具
 */
@Slf4j
@Component("lostRegChatHistoryTools")
public class LostRegChatHistoryTools {
    @Autowired
    private LostRegChatHistoryMapper lostRegChatHistoryMapper;

    @Tool(value = "获取用户会话历史记录",name = "toolGetRegChatHistory")
    public List<ChatHistory> toolGetRegChatHistory(@P("sessionId") String sessionId) {

        log.info("获取用户会话历史记录：{}", sessionId);
        QueryWrapper<LostRegChatHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("session_id", sessionId);
        queryWrapper.orderByDesc("create_time");
        queryWrapper.last("limit 20");
        List<LostRegChatHistory> lostRegChatHistoryList = lostRegChatHistoryMapper.selectList(queryWrapper);
        return BeanUtil.copyToList(lostRegChatHistoryList, ChatHistory.class);
    }
}
