package org.dromara.system.domain.condition;

import org.dromara.common.mybatis.core.page.PageQuery;

public class IePoInvDecCondition extends PageQuery {
    private String dataShareStr;
    private String entryId;
    private String invoiceNo;
    private Long userId;

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getDataShareStr() {
        return dataShareStr;
    }

    public void setDataShareStr(String dataShareStr) {
        this.dataShareStr = dataShareStr;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
