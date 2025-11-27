package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecContainerEntity;
import com.project.ftcsp.dec.server.mapper.DecContainerMapper;
import com.project.ftcsp.dec.server.util.DateUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:57
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecContainerServiceImpl extends ServiceImpl<DecContainerMapper, DecContainerEntity> {

    @Transactional(rollbackFor = RuntimeException.class)
    public void insert(String entryId, List<DecContainerEntity> itemDetails) {
        if (CollectionUtils.isEmpty(itemDetails)) {
            return;
        }

        for (DecContainerEntity itemDetail : itemDetails) {
            itemDetail.setModifyDate(DateUtil.getCurrentDate());
            QueryWrapper<DecContainerEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("entryId", entryId).
                    eq("containerId", itemDetail.getContainerId())
                    .eq("goodsNo", itemDetail.getGoodsNo())
                    .eq("containerMd", itemDetail.getContainerMd());
            DecContainerEntity dbEntity = getOne(queryWrapper);
            if (Objects.nonNull(dbEntity)) {
                update(itemDetail, queryWrapper);
            } else {
                itemDetail.setEntryId(entryId);
                save(itemDetail);
            }
        }
    }

}
