package org.dromara.system.controller;

import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.common.web.core.BaseController;
import org.dromara.system.domain.IaEmployeex;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.service.ErpIaEmployeeService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/iaEmployee")
public class IaEmployeeController extends BaseController {
    private final ErpIaEmployeeService erpIaEmployeeService;

    public IaEmployeeController(ErpIaEmployeeService erpIaEmployeeService) {
        this.erpIaEmployeeService = erpIaEmployeeService;
    }

    @PostMapping("/listForInvClaim")
    public R<TableDataInfo<IaEmployeex>> listForInvClaim(@RequestBody BaseValueCondition baseValueCondition) {
        baseValueCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid());
        return erpIaEmployeeService.getListForInvClaim(baseValueCondition);
    }

    @PostMapping("/listForPay")
    public R<TableDataInfo<IaEmployeex>> listForPay(@RequestBody BaseValueCondition baseValueCondition) {
        baseValueCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid());
        return erpIaEmployeeService.getListForPay(baseValueCondition);
    }
}
