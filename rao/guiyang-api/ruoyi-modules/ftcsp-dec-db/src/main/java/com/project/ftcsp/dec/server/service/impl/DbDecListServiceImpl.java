package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecJsonFtTxrnDecEntity;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecListEntity;
import com.project.ftcsp.dec.server.entity.DecListEntity;
import com.project.ftcsp.dec.server.mapper.DbDecListMapper;
import org.springframework.stereotype.Service;

import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 15:44
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DbDecListServiceImpl extends ServiceImpl<DbDecListMapper, DecListEntity> {

    public void insert(DecListEntity itemDetail) {
        QueryWrapper<DecListEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("entryId", itemDetail.getEntryId())
                .eq("gNo", itemDetail.getgNo());
        DecListEntity one = getOne(queryWrapper);
        if (Objects.isNull(one)) {
            save(itemDetail);
            return;
        }
        update(itemDetail, queryWrapper);
    }

    public void updateUsdPrice(DecJsonFtTxrnDecEntity entity) {
        UpdateWrapper<DecListEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("entryId", entity.getEntryId())
                .eq("gNo", entity.getgNo())
                .set("usdPrice", entity.getUsdPrice());
        update(updateWrapper);
    }
    public void updateUsdPrice(DecJsonTxrnDecListEntity entity) {
        UpdateWrapper<DecListEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("entryId", entity.getEntryId())
                .eq("gNo", entity.getGno())
                .set("usdPrice", entity.getUsdPrice());
        update(updateWrapper);
    }


}
