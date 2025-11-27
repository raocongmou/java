package org.dromara.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.domain.R;
import org.dromara.common.core.exception.ServiceException;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.service.impl.IaEmployeexServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ErpIaEmployeeService {

    private final IaEmployeexServiceImpl iaEmployeexServiceImpl;

    public ErpIaEmployeeService(IaEmployeexServiceImpl iaEmployeexServiceImpl) {
        this.iaEmployeexServiceImpl = iaEmployeexServiceImpl;
    }

    public R<TableDataInfo<IaEmployeex>> getListForInvClaim(BaseValueCondition baseValueCondition) {
        Long userId = baseValueCondition.getUserId();
        Integer i = iaEmployeexServiceImpl.selectDecInvCheckRight(userId);
        if (i <= -1) {
            throw new ServiceException("当前用户不可认领进项发票!");
        }
        if (i == 1) {
            /// 选择所有的业务员
            baseValueCondition.setUserId(null);
        }
        if (i == 2) {
            // 选择自己的业务员

        }
        Page<IaEmployeex> iaEmployeexPage = iaEmployeexServiceImpl.selectListForInvClaim(baseValueCondition);
        TableDataInfo<IaEmployeex> build = TableDataInfo.build(iaEmployeexPage);
        return R.ok(build);

    }

    public R<TableDataInfo<IaEmployeex>> getListForPay(BaseValueCondition baseValueCondition) {
        Page<IaEmployeex> iaEmployeexPage = iaEmployeexServiceImpl.selectListForPay(baseValueCondition);
        TableDataInfo<IaEmployeex> build = TableDataInfo.build(iaEmployeexPage);
        return R.ok(build);

    }
}
