package com.byterun.ailangchain4jdemo.part2.lostsystem.output;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

/**
 * 捡到物品登记信息
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class LostPropertyOutput {
    @Description("大模型对用户的输出")
    private String output;
    @Description("会话id")
    private String sessionId;
    @Description("用户姓名")
    private String username;
    @Description("用户手机号")
    private String phone;
    @Description("失物名称")
    private String lostItem;
    @Description("失物特征")
    private String lostItemFeature;
    @Description("是否完成登记")
    private boolean completed;
    @Description("数据库记录id")
    private Integer id;
}
