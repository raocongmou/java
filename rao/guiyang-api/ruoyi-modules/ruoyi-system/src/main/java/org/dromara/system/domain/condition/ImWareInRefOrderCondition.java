package org.dromara.system.domain.condition;

import org.dromara.common.mybatis.core.page.PageQuery;

/**
 *  入库单选择 进口到单的查询条件
 */
public class ImWareInRefOrderCondition extends PageQuery {
    private Long userId;
    private String userNo;
    /**
     *  进口发票 like查询
     */
    private String impNoticNo;
    /**
     *  进口定单号
     */
    private String orderNo;

    /**
     * 供应商简称
     */
    private String coNameE;

    /**
     *  商品名称，or查询  中文名称和英文名称
     */
    private String pdtName;

    private String expNoticNo;
    private String vendorName;
    private String employeeNo;
    private String employeeName;


    public ImWareInRefOrderCondition() {
    }

    @Override
    public String toString() {
        return "ImWareInRefOrderCondition{" +
            "userId=" + userId +
            ", userNo='" + userNo + '\'' +
            ", impNoticNo='" + impNoticNo + '\'' +
            ", orderNo='" + orderNo + '\'' +
            ", coNameE='" + coNameE + '\'' +
            ", pdtName='" + pdtName + '\'' +
            ", expNoticNo='" + expNoticNo + '\'' +
            ", vendorName='" + vendorName + '\'' +
            ", employeeNo='" + employeeNo + '\'' +
            ", employeeName='" + employeeName + '\'' +
            '}';
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getImpNoticNo() {
        return impNoticNo;
    }

    public void setImpNoticNo(String impNoticNo) {
        this.impNoticNo = impNoticNo;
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

    public String getPdtName() {
        return pdtName;
    }

    public void setPdtName(String pdtName) {
        this.pdtName = pdtName;
    }

    public String getExpNoticNo() {
        return expNoticNo;
    }
    public void setExpNoticNo(String expNoticNo) {
        this.expNoticNo = expNoticNo;
    }

    public String getVendorName() {
        return vendorName;
    }
    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }
    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
}
