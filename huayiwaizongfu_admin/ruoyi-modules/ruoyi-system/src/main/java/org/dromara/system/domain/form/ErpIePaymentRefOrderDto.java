package org.dromara.system.domain.form;

import java.util.Date;

public class ErpIePaymentRefOrderDto {
    private String invoiceNo;
    private Date invoiceDate;
    private String orderNo;
    private String coNameE;
    private String status;
    private String auditStatus;
    private String customerName;
    private Long employeeId;
    private String orderTypNo;
    private String orderType;
    private Long deptId;


    public ErpIePaymentRefOrderDto() {
    }

    @Override
    public String toString() {
        return "ErpIePaymentRefOrderDto{" +
            "invoiceNo='" + invoiceNo + '\'' +
            ", invoiceDate=" + invoiceDate +
            ", orderNo='" + orderNo + '\'' +
            ", coNameE='" + coNameE + '\'' +
            ", status='" + status + '\'' +
            ", auditStatus='" + auditStatus + '\'' +
            ", customerName='" + customerName + '\'' +
            ", employeeId=" + employeeId +
            ", orderTypNo='" + orderTypNo + '\'' +
            ", orderType='" + orderType + '\'' +
            '}';
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Date getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Date invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public String getCoNameE() {
        return coNameE;
    }

    public void setCoNameE(String coNameE) {
        this.coNameE = coNameE;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getOrderTypNo() {
        return orderTypNo;
    }

    public void setOrderTypNo(String orderTypNo) {
        this.orderTypNo = orderTypNo;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }
}
