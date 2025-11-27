package org.dromara.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.dromara.common.core.domain.R;
import org.dromara.common.mybatis.core.page.TableDataInfo;
import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.IeInsurCoT;
import org.dromara.system.domain.IeTransportcot;
import org.dromara.system.domain.condition.BaseValueCondition;
import org.dromara.system.domain.form.BaseDataEnum;
import org.dromara.system.service.ErpEnumDataService;
import org.dromara.system.service.impl.IeInsurCoTServiceImpl;
import org.dromara.system.service.impl.IeTransportcotServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/paySelect")
public class IePaymentSelectController extends BaseDataEnum {

    private final ErpEnumDataService erpEnumDataService;
    private final IeInsurCoTServiceImpl ieInsurCoTServiceImpl;
    private final IeTransportcotServiceImpl ieTransportcotServiceImpl;

    public IePaymentSelectController(ErpEnumDataService erpEnumDataService, IeInsurCoTServiceImpl ieInsurCoTServiceImpl, IeTransportcotServiceImpl ieTransportcotServiceImpl) {
        this.erpEnumDataService = erpEnumDataService;
        this.ieInsurCoTServiceImpl = ieInsurCoTServiceImpl;
        this.ieTransportcotServiceImpl = ieTransportcotServiceImpl;
    }

    @GetMapping("/baseDataEnum")
    public R<Map<String, List<BaseDataEnum>>> baseDataEnum() {
        Map<String, List<BaseDataEnum>> baseMap = erpEnumDataService.selectPayBaseDataEnum();
        return R.ok(baseMap);
    }

    @PostMapping("/insurance")
    public R<TableDataInfo<IeInsurCoT>> insurance(@RequestBody BaseValueCondition baseValueCondition) {
        baseValueCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid());
        Page<IeInsurCoT> page = ieInsurCoTServiceImpl.selectPageForPay(baseValueCondition);
        TableDataInfo<IeInsurCoT> build = TableDataInfo.build(page);
        return R.ok(build);
    }

    @PostMapping("/transport")
    public R<TableDataInfo<IeTransportcot>> transport(@RequestBody BaseValueCondition baseValueCondition) {
        baseValueCondition.setUserId(LoginHelper.getLoginUser().getEmployeeid());
        Page<IeTransportcot> ieTransportcotPage = ieTransportcotServiceImpl.selectPageForPay(baseValueCondition);
        TableDataInfo<IeTransportcot> build = TableDataInfo.build(ieTransportcotPage);
        return R.ok(build);
    }


}
