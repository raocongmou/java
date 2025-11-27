package org.dromara.system.pdftp.data;

import org.dromara.common.satoken.utils.LoginHelper;
import org.dromara.system.domain.form.ErpIePaymentFo;
import org.dromara.system.domain.vo.AcctCurrencycodeVo;
import org.dromara.system.service.*;
import org.dromara.system.tools.CommTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentsData {
    @Autowired
    private  ErpIePaymentService erpIePaymentService;


    public ErpIePaymentFo getOrderData(Map<String, String> map) {
        String PayNo = map.get("PayNo");
        Integer userId = LoginHelper.getLoginUser().getEmployeeid().intValue();
        ErpIePaymentFo detail = erpIePaymentService.detail(PayNo, userId);

        return CommTools.clearStrBlankone(detail);
    }

    /**
     * 检查当前用户是否可以获取信息
     */
    public boolean checkUser(Map<String, String> map) {
        return erpIePaymentService.checkUser(map);
    }
    @Autowired
    private  IAcctCurrencycodeService acctCurrencycodeService;
    /**
     * 根据币符获取内容
     */
    public AcctCurrencycodeVo getAcctCurrencycode(String currencyCode) {
        AcctCurrencycodeVo acctCurrencycodeVo = acctCurrencycodeService.queryById(currencyCode);
        return CommTools.clearStrBlankone(acctCurrencycodeVo);
    }
}
