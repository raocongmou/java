package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.GmTaskEntity;
import com.project.ftcsp.dec.server.mapper.DecGmTaskMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/8/5 15:48
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecGmTaskServiceImpl extends ServiceImpl<DecGmTaskMapper, GmTaskEntity> {

    public List<GmTaskEntity> selectStatus0() {
        QueryWrapper<GmTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("putStatus", 0);
        List<GmTaskEntity> list = list(queryWrapper);
        return list;
    }
}
