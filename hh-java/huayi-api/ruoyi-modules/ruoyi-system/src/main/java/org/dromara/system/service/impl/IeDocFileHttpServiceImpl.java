package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.IeDocFileHttpEntity;
import org.dromara.system.mapper.IeDocFileHttpMapper;
import org.springframework.stereotype.Service;

@Service
@DS("sqlserverdb")
public class IeDocFileHttpServiceImpl extends ServiceImpl<IeDocFileHttpMapper, IeDocFileHttpEntity> {
    public IeDocFileHttpEntity selectByUid(String fileUid) {
        QueryWrapper<IeDocFileHttpEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uuid", fileUid);
        return getOne(queryWrapper);
    }

    public IeDocFileHttpEntity select(String pm09REC, String payNo) {
        QueryWrapper<IeDocFileHttpEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("objNo", payNo).eq("objectNo", pm09REC);
        return getOne(queryWrapper);
    }
}
