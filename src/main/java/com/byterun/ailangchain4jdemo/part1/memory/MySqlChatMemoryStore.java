package com.byterun.ailangchain4jdemo.part1.memory;

import com.byterun.ailangchain4jdemo.mapper.MemoryMessageMapper;
import com.byterun.ailangchain4jdemo.model.MemoryMessage;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Component
public class MySqlChatMemoryStore implements ChatMemoryStore {
    @Resource
    private MemoryMessageMapper memoryMessageMapper;
    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        QueryWrapper<MemoryMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid", memoryId);
        MemoryMessage memoryMessage = memoryMessageMapper.selectOne(queryWrapper);
        if (memoryMessage != null) {
            return ChatMessageDeserializer.messagesFromJson(memoryMessage.getMessage());
        } else {
            return new ArrayList<>();
        }
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        MemoryMessage memoryMessage = memoryMessageMapper.selectOne(new QueryWrapper<MemoryMessage>().eq("uid", memoryId));
        if (memoryMessage != null) {
            memoryMessage.setMessage(ChatMessageSerializer.messagesToJson(messages));
            memoryMessage.setUpdateTime(new Date(System.currentTimeMillis()));
            memoryMessageMapper.updateById(memoryMessage);
        } else {
            memoryMessage = new MemoryMessage();
            memoryMessage.setUid(String.valueOf(memoryId));
            memoryMessage.setMessage(ChatMessageSerializer.messagesToJson(messages));
            memoryMessage.setCreateTime(new Date(System.currentTimeMillis()));
            memoryMessage.setUpdateTime(new Date(System.currentTimeMillis()));
            memoryMessageMapper.insert(memoryMessage);
        }
    }

    @Override
    public void deleteMessages(Object memoryId) {
        memoryMessageMapper.delete(new QueryWrapper<MemoryMessage>().eq("uid", memoryId));
    }
}
