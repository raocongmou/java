package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecListEntity;
import com.project.ftcsp.dec.server.mapper.DecJsonTxrnDecListMapper;
import com.project.ftcsp.dec.server.service.BaseDecJsonTxrnDecListService;
import org.springframework.stereotype.Service;

import java.util.Objects;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 13:24
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecJsonTxrnDecListServiceImpl extends ServiceImpl<DecJsonTxrnDecListMapper, DecJsonTxrnDecListEntity> implements BaseDecJsonTxrnDecListService {

    private final DbDecListServiceImpl dbDecListServiceImpl;

    public DecJsonTxrnDecListServiceImpl(DbDecListServiceImpl dbDecListServiceImpl) {
        this.dbDecListServiceImpl = dbDecListServiceImpl;
    }

    @Override
    public void updateOrInsert(DecJsonTxrnDecListEntity itemEntity) {

        String entryId = itemEntity.getEntryId();
        Integer gno = itemEntity.getGno();
        QueryWrapper<DecJsonTxrnDecListEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("seqNo", itemEntity.getSeqNo())
                .eq("gNo", gno);
        DecJsonTxrnDecListEntity one = getOne(queryWrapper);
        dbDecListServiceImpl.updateUsdPrice(itemEntity);
        if (Objects.isNull(one)) {
            save(itemEntity);
            return;
        }
        UpdateWrapper<DecJsonTxrnDecListEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("entryId", entryId).eq("gNo", gno);
        update(itemEntity, queryWrapper);

    }


}
