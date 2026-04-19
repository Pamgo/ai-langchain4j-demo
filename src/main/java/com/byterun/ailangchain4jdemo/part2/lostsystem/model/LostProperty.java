package com.byterun.ailangchain4jdemo.part2.lostsystem.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 捡到失物用户登记信息（失物表）
 */
@EqualsAndHashCode(callSuper = true)
@TableName("ai_lost_property")
@Data
public class LostProperty extends BaseModel {
    /**失物id*/
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    /**会话id*/
    @TableField("session_id")
    private String sessionId;
    /**捡到失物的用户姓名*/
    @TableField("username")
    private String username;
    /**捡到失物的用户手机号*/
    @TableField("phone")
    private String phone;
    /**~*/
    @TableField("lost_item")
    private String lostItem;
    /**失物特征*/
    @TableField("lost_item_feature")
    private String lostItemFeature;

}
