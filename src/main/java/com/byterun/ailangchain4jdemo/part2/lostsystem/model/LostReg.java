package com.byterun.ailangchain4jdemo.part2.lostsystem.model;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 失物登记
 */
@EqualsAndHashCode(callSuper = true)
@TableName("ai_lost_reg")
@Data
public class LostReg extends BaseModel {
    @TableId(type = IdType.AUTO, value = "id")
    private Integer id;
    @TableField("username")
    private String username;
    @TableField("phone")
    private String phone;
    @TableField("lost_item")
    private String lostItem;
    @TableField("lost_item_feature")
    private String lostItemFeature;
}
