package com.byterun.ailangchain4jdemo.part2.lostsystem.tools;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostPropertyMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostProperty;
import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 捡到物品登记查询
 */
@Slf4j
@Component("lostPropertyTools")
public class LostPropertyTools {
    @Autowired
    private LostPropertyMapper lostPropertyMapper;

    @Tool(value = "根据手机号查询物品登记信息", name = "toolGetLostPropertyListByPhone")
    public List<LostProperty> toolGetLostPropertyListByPhone(@P("用户手机号") String phone) {
        log.info("根据手机号查询物品登记信息，手机号：{}", phone);
        QueryWrapper<LostProperty> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        return lostPropertyMapper.selectList(queryWrapper);
    }
}
