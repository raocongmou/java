package com.project.etp.hongye.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.etp.hongye.entity.EpSubjectItemEntity;
import com.project.etp.hongye.exccption.BusinessException;
import com.project.etp.hongye.mapper.EpSubjectItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:56
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class EpSubjectItemServiceImpl extends ServiceImpl<EpSubjectItemMapper, EpSubjectItemEntity> {
    public EpSubjectItemEntity selectBySubjectNo(String subjectNo) {
        QueryWrapper<EpSubjectItemEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("subjectNo", subjectNo);
        List<EpSubjectItemEntity> list = list(queryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            return null;
        }
        if (list.size() > 1) {
            throw new BusinessException("科目编号[" + subjectNo + "]对应的记录有多条!");
        }
        return list.get(0);
    }
}
