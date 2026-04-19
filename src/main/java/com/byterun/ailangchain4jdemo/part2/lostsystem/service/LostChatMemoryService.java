package com.byterun.ailangchain4jdemo.part2.lostsystem.service;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.byterun.ailangchain4jdemo.common.PageParam;
import com.byterun.ailangchain4jdemo.part2.lostsystem.bean.ChatHistory;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegChatHistoryMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostProperty;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostRegChatHistory;
import org.apache.catalina.User;
import org.springframework.stereotype.Service;

@Service
public class LostChatMemoryService extends ServiceImpl<LostRegChatHistoryMapper, LostRegChatHistory> {

    public IPage<LostRegChatHistory> getChatHistoryPagelist(String sessionId, PageParam pageParam) {
        Page<LostRegChatHistory> page = new Page<>(pageParam.getPageIndex(), pageParam.getPageSize());
        LambdaQueryWrapper<LostRegChatHistory> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(LostRegChatHistory::getSessionId, sessionId);
        //wrapper.eq(LostRegChatHistory::getRole, 0);
        wrapper.orderByDesc(LostRegChatHistory::getCreateTime);
        return this.page(page, wrapper);
    }


    public void clearChatHistory(String sessionId, String historyId) {
        QueryWrapper<LostRegChatHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("session_id", sessionId);
        if (StrUtil.isNotBlank(historyId)) {
            queryWrapper.eq("id", historyId);
        }
        this.baseMapper.delete(queryWrapper);
    }

}
