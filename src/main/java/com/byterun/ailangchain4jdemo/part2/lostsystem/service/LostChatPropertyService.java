package com.byterun.ailangchain4jdemo.part2.lostsystem.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.byterun.ailangchain4jdemo.common.PageParam;
import com.byterun.ailangchain4jdemo.part2.lostsystem.mapper.LostPropertyMapper;
import com.byterun.ailangchain4jdemo.part2.lostsystem.model.LostProperty;
import org.springframework.stereotype.Service;

@Service
public class LostChatPropertyService extends ServiceImpl<LostPropertyMapper, LostProperty> {

    public IPage<LostProperty> getLostPropertyPagelist(String sessionId, PageParam pageParam) {
        Page<LostProperty> page = new Page<>(pageParam.getPageIndex(), pageParam.getPageSize());
        LambdaQueryWrapper<LostProperty> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(LostProperty::getSessionId, sessionId);
        wrapper.orderByDesc(LostProperty::getCreateTime);
        return this.page(page, wrapper);    }
}
