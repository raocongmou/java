package org.dromara.system.exceltp.invoices.data;

import org.dromara.system.domain.vo.IeCmpytinfotVo;
import org.dromara.system.domain.vo.IeInvoices1Vo;
import org.dromara.system.domain.vo.VIeInvoicesVo;
import org.dromara.system.pdftp.data.InvoicesData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class InvoicesDataExcel {

    @Autowired
    private InvoicesData invoicesData;

    public void checkUser(Map<String, String> map) {
        invoicesData.checkUser(map);
    }

    public HashMap<String, Object> getInvcontactinfo(Map<String, String> map) {
        return invoicesData.getInvcontactinfo(map);
    }

    public HashMap<String, Object> getInvoiceMData(Map<String, String> map) {
        return invoicesData.getInvoiceMData(map);
    }

    public VIeInvoicesVo getInvoiceData(Map<String, String> map) {
        return invoicesData.getInvoiceData(map);
    }

    public IeCmpytinfotVo getCmpytinfot(Integer anInt) {
        return invoicesData.getCmpytinfot(anInt);
    }

    public IeInvoices1Vo getIeInvoices1(Map<String, String> map) {
        return invoicesData.getIeInvoices1(map);
    }
}
