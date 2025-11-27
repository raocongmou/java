package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:02
 * @Description:  费用报销
 * @Version 1.0
 ***/
@TableName("ep_account_s")
public class EpAccountsEntity {
    private String docNo;
    private String orgNo;
    private String empNo;
    private Date createDate;
    private String bankName;
    private String bankAccountNo;
    private String unionBankAccountNo;
    private String payType;
    private String aduitStatus;
    private BigDecimal sumAmount;
    private BigDecimal alyAmount;
    private BigDecimal amount;
    private String payStatus;
    private String remark;
    private String accFlag;

    public EpAccountsEntity() {
    }

    @Override
    public String toString() {
        return "EpAccountsEntity{" +
                "docNo='" + docNo + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", empNo='" + empNo + '\'' +
                ", createDate=" + createDate +
                ", bankName='" + bankName + '\'' +
                ", bankAccountNo='" + bankAccountNo + '\'' +
                ", unionBankAccountNo='" + unionBankAccountNo + '\'' +
                ", payType='" + payType + '\'' +
                ", aduitStatus='" + aduitStatus + '\'' +
                ", sumAmount=" + sumAmount +
                ", alyAmount=" + alyAmount +
                ", amount=" + amount +
                ", payStatus='" + payStatus + '\'' +
                ", remark='" + remark + '\'' +
                ", accFlag='" + accFlag + '\'' +
                '}';
    }

    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankAccountNo() {
        return bankAccountNo;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public String getUnionBankAccountNo() {
        return unionBankAccountNo;
    }

    public void setUnionBankAccountNo(String unionBankAccountNo) {
        this.unionBankAccountNo = unionBankAccountNo;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getAduitStatus() {
        return aduitStatus;
    }

    public void setAduitStatus(String aduitStatus) {
        this.aduitStatus = aduitStatus;
    }

    public BigDecimal getSumAmount() {
        return sumAmount;
    }

    public void setSumAmount(BigDecimal sumAmount) {
        this.sumAmount = sumAmount;
    }

    public BigDecimal getAlyAmount() {
        return alyAmount;
    }

    public void setAlyAmount(BigDecimal alyAmount) {
        this.alyAmount = alyAmount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getAccFlag() {
        return accFlag;
    }

    public void setAccFlag(String accFlag) {
        this.accFlag = accFlag;
    }
}
