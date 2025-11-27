package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecHeadEntity;
import com.project.ftcsp.dec.server.mapper.DbDecHeadMapper;
import org.springframework.stereotype.Service;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 15:42
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DbDecHeadServiceImpl extends ServiceImpl<DbDecHeadMapper, DecHeadEntity> {



    public void updateIeDate(String entryId, Date ieDate) {
        UpdateWrapper<DecHeadEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("ieDate", ieDate)
                .eq("entryId", entryId)
                .isNotNull("ieDate");
        update(updateWrapper);
    }

    public void updateExpDate(String entryId, Date ieDate) {
        UpdateWrapper<DecHeadEntity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("expdate", ieDate)
                .eq("entryId", entryId);
        update(updateWrapper);
    }

}
