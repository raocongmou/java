package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecFileEntity;
import com.project.ftcsp.dec.server.mapper.DecFileMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/***
 * @Author: ftcsp-001
 * @Date: 2023/12/4 16:21
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecFileServiceImpl
        extends ServiceImpl<DecFileMapper, DecFileEntity> {

    public List<DecFileEntity> selectTodo() {
        QueryWrapper<DecFileEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("flag", 0);
        List<DecFileEntity> list = list(queryWrapper);
        return list;
    }

    public void updateFlag(DecFileEntity decFileEntity) {
        decFileEntity.setFlag(1);
        updateById(decFileEntity);
    }
}
