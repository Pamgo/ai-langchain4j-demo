package com.byterun.ailangchain4jdemo.part2.lostsystem.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 历史会话
 */
@EqualsAndHashCode(callSuper = true)
@TableName("ai_lost_chat_history")
@Data
public class LostRegChatHistory extends BaseModel {
    @TableId(type = IdType.AUTO, value = "id")
    private Integer id;
    @TableField("session_id")
    private String sessionId;
    @TableField("role")
    private String role;
    @TableField("content")
    private String content;
}
