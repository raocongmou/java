package org.dromara.system.service.impl;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.dromara.system.domain.IePoInvmNet;
import org.dromara.system.domain.form.ErpIePoInvm2Vo;
import org.dromara.system.mapper.IePoInvmNetMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@DS("kingbase")
public class IePoInvmNetServiceImpl extends ServiceImpl<IePoInvmNetMapper, IePoInvmNet> {
    public List<IePoInvmNet> selectByCodeNo(String poInvoiceCode, String poInvoiceNo) {
        QueryWrapper<IePoInvmNet> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("poInvoiceCode", poInvoiceCode)
            .eq("poInvoiceNo", poInvoiceNo);
        return list(queryWrapper);
    }


}
