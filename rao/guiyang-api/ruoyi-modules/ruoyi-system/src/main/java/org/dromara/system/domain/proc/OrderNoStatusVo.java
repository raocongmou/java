package org.dromara.system.domain.proc;

public class OrderNoStatusVo {
    private String orderNo;
    private String auditStatus;

    public OrderNoStatusVo() {
    }

    @Override
    public String toString() {
        return "OrderNoStatusVo{" +
            "orderNo='" + orderNo + '\'' +
            ", auditStatus='" + auditStatus + '\'' +
            '}';
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }
}
