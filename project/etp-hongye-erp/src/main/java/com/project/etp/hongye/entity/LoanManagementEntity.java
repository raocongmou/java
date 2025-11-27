package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.math.BigDecimal;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 10:52
 * @Description: TODO
 * @Version 1.0
 ***/
@SuppressWarnings("all")
@TableName("LoanManagement")
public class LoanManagementEntity {

//    @TableId(type = IdType.AUTO)
    private String loanSlipNum;
    private String orgName;
    private String orgNo;
    private String deptName;
    private String deptNo;
    private String usageOfLoan;
    private String empName;
    private String empNo;
    private String auditStatus;
    private BigDecimal loanAmount;
    private String paymentMethod;
    private String businessTripNum;
    private String remark;

    @Override
    public String toString() {
        return "LoanManagementEntity{" +
                "loadnSlipNum='" + loanSlipNum + '\'' +
                ", orgName='" + orgName + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", deptName='" + deptName + '\'' +
                ", deptNo=" + deptNo +
                ", usageOfLoan='" + usageOfLoan + '\'' +
                ", empName='" + empName + '\'' +
                ", empNo='" + empNo + '\'' +
                ", auditStatus='" + auditStatus + '\'' +
                ", loanAmount=" + loanAmount +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", businessTripNum='" + businessTripNum + '\'' +
                ", remark='" + remark + '\'' +
                '}';
    }

    public LoanManagementEntity() {
    }


    public String getLoanSlipNum() {
        return loanSlipNum;
    }

    public void setLoanSlipNum(String loanSlipNum) {
        this.loanSlipNum = loanSlipNum;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(String deptNo) {
        this.deptNo = deptNo;
    }

    public String getUsageOfLoan() {
        return usageOfLoan;
    }

    public void setUsageOfLoan(String usageOfLoan) {
        this.usageOfLoan = usageOfLoan;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(BigDecimal loanAmount) {
        this.loanAmount = loanAmount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getBusinessTripNum() {
        return businessTripNum;
    }

    public void setBusinessTripNum(String businessTripNum) {
        this.businessTripNum = businessTripNum;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}

