package org.dromara.system.service.impl;


import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.dromara.system.domain.IePaymentm;
import org.dromara.system.domain.proc.OrderNoStatusVo;
import org.dromara.system.mapper.IePaymentmMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 付款单子表Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-22
 */
@RequiredArgsConstructor
@DS("sqlserverdb")
@Service
public class IePaymentmServiceImpl extends ServiceImpl<IePaymentmMapper, IePaymentm> {

    public List<IePaymentm> selectByPayNo(@NotNull(message = "付款单号不可为空!") String payNo) {
        QueryWrapper<IePaymentm> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("payNo", payNo);
        return list(queryWrapper);

    }

    public List<OrderNoStatusVo> selectItemJieSuanInvoice(@NotEmpty(message = "主键不能为空") String payNo) {
        return getBaseMapper().selectItemJieSuanInvoice(payNo);
    }

    public List<IePaymentm> selectList(String payNo, List<Long> collect) {
        QueryWrapper<IePaymentm> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("payNo", payNo).in("paymentMid", collect);
        return list(queryWrapper);
    }
}
