package org.dromara.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.IeDocFileHttpDownEntity;
import org.dromara.system.mapper.IeDocFileHttpDownMapper;
import org.springframework.stereotype.Service;

@Service
public class IeDocFileHttpDownServiceImpl extends ServiceImpl<IeDocFileHttpDownMapper, IeDocFileHttpDownEntity> {
    public IeDocFileHttpDownEntity selectByDownUid(String downUuid) {
        QueryWrapper<IeDocFileHttpDownEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("downUid", downUuid);
        return getOne(queryWrapper);
    }
}
