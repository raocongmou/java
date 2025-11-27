package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecJsonFtTxrnDecEntity;
import com.project.ftcsp.dec.server.mapper.DecJsonFtTxrnDecMapper;
import com.project.ftcsp.dec.server.service.BaseDecJsonFtTxrnDecService;
import org.springframework.stereotype.Service;

import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:47
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecJsonFtTxrnDecServiceImpl extends ServiceImpl<DecJsonFtTxrnDecMapper, DecJsonFtTxrnDecEntity> implements BaseDecJsonFtTxrnDecService {

    private final DbDecListServiceImpl dbDecListServiceImpl;

    public DecJsonFtTxrnDecServiceImpl(DbDecListServiceImpl dbDecListServiceImpl) {
        this.dbDecListServiceImpl = dbDecListServiceImpl;
    }

    @Override
    public void insert(DecJsonFtTxrnDecEntity entity) {
        QueryWrapper<DecJsonFtTxrnDecEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("entryId", entity.getEntryId())
            .eq("gNo", entity.getgNo());
        DecJsonFtTxrnDecEntity one = getOne(queryWrapper);
        if (Objects.isNull(one)) {
            save(entity);
        } else {
            doUpdate(entity);
        }
        updateDecList(entity);
    }

    private void updateDecList(DecJsonFtTxrnDecEntity entity) {
        dbDecListServiceImpl.updateUsdPrice(entity);
    }

    private void doUpdate(DecJsonFtTxrnDecEntity entity) {
        UpdateWrapper<DecJsonFtTxrnDecEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("seqNo", entity.getSeqNo())
            .set("ieDate", entity.getIeDate())
            .set("usdPrice", entity.getUsdPrice())
            .set("modifyDate", entity.getModifyDate())
            .eq("entryId", entity.getEntryId())
            .eq("gNo", entity.getgNo());
        update(updateWrapper);
    }
}
