package com.byterun.ailangchain4jdemo.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("my_memory_message")
public class MemoryMessage {
    @TableId(type = IdType.AUTO, value = "id")
    private String id;
    @TableField("uid")
    private String uid;
    @TableField("message")
    private String message;
    @TableField("create_time")
    private Date createTime;
    @TableField("update_time")
    private Date updateTime;
}
