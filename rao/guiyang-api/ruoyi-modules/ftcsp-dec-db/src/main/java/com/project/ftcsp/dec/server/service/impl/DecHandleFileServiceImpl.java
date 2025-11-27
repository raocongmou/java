package com.project.ftcsp.dec.server.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.ftcsp.dec.server.entity.DecHandleFileLogEntity;
import com.project.ftcsp.dec.server.mapper.DecHandleFileLogMapper;
import com.project.ftcsp.dec.server.service.BaseDecFileHandleService;
import org.springframework.stereotype.Service;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 10:26
 * @Description: TODO
 * @Version 1.0
 ***/
@Service
public class DecHandleFileServiceImpl extends ServiceImpl<DecHandleFileLogMapper, DecHandleFileLogEntity> implements BaseDecFileHandleService {

    @Override
    public void saveEntity(DecHandleFileLogEntity entity) {
        this.baseMapper.insert( entity );
    }
}
