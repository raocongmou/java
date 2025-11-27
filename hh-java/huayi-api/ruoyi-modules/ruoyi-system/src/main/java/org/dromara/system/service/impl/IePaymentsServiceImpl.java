package org.dromara.system.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.validation.constraints.NotEmpty;
import org.dromara.system.domain.IePayments;
import org.dromara.system.domain.IeProtocolloc;
import org.dromara.system.domain.condition.IePaymentCondition;
import org.dromara.system.domain.proc.OrderNoStatusVo;
import org.dromara.system.domain.vo.IePaymentsVo;
import org.dromara.system.mapper.IePaymentsMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 付款单Service业务层处理
 *
 * @author Xsx
 * @date 2025-01-21
 */
@DS("sqlserverdb")
@Service
public class IePaymentsServiceImpl extends ServiceImpl<IePaymentsMapper, IePayments> {

    private final static String OBJECT_NO = "PM09";

    private final CommFuncServiceImpl commFuncService;

    private final static Logger logger = LoggerFactory.getLogger(IePaymentsServiceImpl.class);


    public IePaymentsServiceImpl(CommFuncServiceImpl commFuncService) {
        this.commFuncService = commFuncService;
    }

    public Page<IePaymentsVo> selectPageList(IePaymentCondition iePaymentCondition) {
        Page<IePaymentsVo> page = new Page<>(iePaymentCondition.getPageNum(), iePaymentCondition.getPageSize());
        String initStr = commFuncService.getIniQuerySyntax1(OBJECT_NO, "E");
        if (iePaymentCondition.QuerySql()) {
            initStr = "";
        }
        iePaymentCondition.setSqlInitStr(initStr);
        iePaymentCondition.convertParam();
        List<String> auditStatus = iePaymentCondition.getAuditStatus();
        logger.error("auditStatus,={}", auditStatus);
        List<IePaymentsVo> voList = getBaseMapper().selectPageList(page, iePaymentCondition);
        page.setRecords(voList);
        return page;
    }

    public IePayments selectPay(String payNo, String pm07SqlStr) {
        QueryWrapper<IePayments> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("payNo", payNo);
        queryWrapper.apply(ObjectUtil.isNotEmpty(pm07SqlStr), pm07SqlStr);
        return getOne(queryWrapper);
    }

    public List<OrderNoStatusVo> selectJieSuanByPayNo(@NotEmpty(message = "主键不能为空") String payNo) {
        return getBaseMapper().selectJieSuanByPayNo(payNo);
    }

    public List<OrderNoStatusVo> selectJieSuanYByPayNo(@NotEmpty(message = "主键不能为空") String payNo) {
        return getBaseMapper().selectJieSuanYByPayNo(payNo);
    }


    public List<OrderNoStatusVo> selectBankCodeByVendorNo(@NotEmpty(message = "主键不能为空") String vendorNo) {
        return getBaseMapper().selectBankCodeByVendorNo(vendorNo);
    }


    public IePayments selectPayByPayNo(String payNo) {
        return getById(payNo);
    }

    public List<IeProtocolloc> selectCoNameJc(Long userId, Date startDate, Date endDate) {
        return getBaseMapper().selectCoNameJc(userId, startDate, endDate);
    }

    public List<OrderNoStatusVo> selectRiskManagement(String rcvCoName) {
        return getBaseMapper().selectRiskManagement(rcvCoName);
    }

    public List<OrderNoStatusVo> selectFactoryBlacklist(String rcvCoName) {
        return getBaseMapper().selectFactoryBlacklist(rcvCoName);
    }

    public List<IePayments> selectEmployeeVendorName(String companyNo, Long employeeId) {
        QueryWrapper<IePayments> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("companyno", companyNo)
            .eq("employeeId", employeeId)
            .select("payNo");
        return list(queryWrapper);
    }
}
