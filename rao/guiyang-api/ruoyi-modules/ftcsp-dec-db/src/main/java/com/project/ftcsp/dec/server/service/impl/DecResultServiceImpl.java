package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecResultEntity;
import com.project.ftcsp.dec.server.mapper.DecResultMapper;
import com.project.ftcsp.dec.server.util.DateUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 15:54
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecResultServiceImpl extends ServiceImpl<DecResultMapper, DecResultEntity> {

    @Transactional(rollbackFor = RuntimeException.class)
    public void insert(String entryId, List<DecResultEntity> itemResults) {
        if (CollectionUtils.isEmpty(itemResults)) {
            return;
        }
        for (DecResultEntity itemDetail : itemResults) {
            itemDetail.setModifyDate(DateUtil.getCurrentDate());
            QueryWrapper<DecResultEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("entryId", entryId).eq("channel", itemDetail.getChannel());
            DecResultEntity dbEntity = getOne(queryWrapper);
            if (Objects.nonNull(dbEntity)) {
                update(itemDetail, queryWrapper);
            } else {
                itemDetail.setEntryId(entryId);
                save(itemDetail);
            }
        }
    }

    public void insertResult(DecResultEntity decResultEntity) {
        decResultEntity.setModifyDate(DateUtil.getCurrentDate());
        String entryId = decResultEntity.getEntryId();
        String seqNo = decResultEntity.getSeqNo();
        if (StringUtils.isEmpty(entryId) && StringUtils.isEmpty(seqNo)) {
            save(decResultEntity);
            return;
        }
        String channel = decResultEntity.getChannel();
        QueryWrapper<DecResultEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq(!StringUtils.isEmpty(entryId), "entryId", entryId)
                .eq(!StringUtils.isEmpty(seqNo), "seqNo", seqNo)
                .eq("channel", channel);
        DecResultEntity dbEntity = getOne(queryWrapper);
        if (Objects.nonNull(dbEntity)) {
            update(decResultEntity, queryWrapper);
        } else {
            save(decResultEntity);
        }
    }
}
