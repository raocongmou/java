package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.IePoInvNetHx;
import org.dromara.system.mapper.IePoInvNetHxMapper;
import org.springframework.stereotype.Service;

@DS("sqlserverdb")
@Service
public class IePoInvNetHxServiceImpl extends ServiceImpl<IePoInvNetHxMapper, IePoInvNetHx> {
}
