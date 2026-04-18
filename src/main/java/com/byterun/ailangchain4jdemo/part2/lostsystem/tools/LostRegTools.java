package com.byterun.ailangchain4jdemo.part2.lostsystem.tools;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostRegMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostReg;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 用户登记物品信息
 */
@Slf4j
@Component("lostRegTools")
public class LostRegTools {
    @Autowired
    private LostRegMapper lostRegMapper;

    @Tool(value = "根据手机号获取用户登记丢失物品信息",name = "toolGetLostRegListByPhone")
    public List<LostReg> toolGetLostRegListByPhone(@P("用户手机号") String phone) {
        QueryWrapper<LostReg> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        return lostRegMapper.selectList(queryWrapper);
    }
}
