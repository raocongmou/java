package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecJsonTxrnDecHeadEntity;
import com.project.ftcsp.dec.server.mapper.DecJsonTxrnDecHeadMapper;
import com.project.ftcsp.dec.server.service.BaseDecJsonTxrnDecHeadService;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 13:00
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecJsonTxrnDecHeadServiceImpl extends ServiceImpl<DecJsonTxrnDecHeadMapper, DecJsonTxrnDecHeadEntity> implements BaseDecJsonTxrnDecHeadService {


    @Override
   public void saveOrUpdateHeadEntity(DecJsonTxrnDecHeadEntity entity){
        super.saveOrUpdate(entity);
    }

}
