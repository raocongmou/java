package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 付款单对象 IE_PaymentS
 *
 * @author Xsx
 * @date 2025-01-21
 */
@DS("kingbase")
@TableName("IE_PaymentS")
public class IePayments extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 付款单号
     */
    @TableId(value = "payNo", type = IdType.INPUT)
    private String payNo;

    /**
     * 制单日期
     */
    @TableField("billDate")
    private Date billDate;

    /**
     * 应付日期
     */
    @TableField("duePayDate")
    private Date duePayDate;


    /***
     * 实付日期
     */
    @TableField("accPayDate")
    private Date accPayDate;


    /**
     * 单据类型
     */
    @TableField("objectNo")
    private String objectNo;

    /**
     * 付款类型
     */
    @TableField("payType")
    private String payType;

    /**
     * 付款方式
     */
    @TableField("payMode")
    private String payMode;

    /**
     * 付款状态
     */
    @TableField("payStatus")
    private String payStatus;


    /**
     * 币种
     */
    @TableField("currencyCode")
    private String currencyCode;


    /**
     * 审批状态
     */
    @TableField("auditStatus")
    private String auditStatus;
    /**
     * 委托方级别
     */
    @TableField("bankListNo")
    private String bankListNo;

    /**
     * 公司类型
     */
    @TableField("orderType")
    private String orderType;


    /**
     * RMB汇率
     */
    @TableField("exchRate")
    private BigDecimal exchRate;
    /**
     * 公司类型
     */
    @TableField("coType")
    private String coType;

    /**
     * 部门
     */
    @TableField("deptId")
    private Long deptId;

    /**
     * 业务员
     */
    @TableField("employeeId")
    private Long employeeId;


    /**
     * 业务员
     */
    @TableField("employeeNo")
    private String employeeNo;

    /**
     * 付款帐号
     */
    @TableField("accountNo1")
    private String accountNo1;

    /**
     * 付款银行
     */
    @TableField("bankName1")
    private String bankName1;


    /**
     * 往来公司号
     */
    @TableField("companyNo")
    private String companyNo;


    /**
     * 收款单位
     */
    @TableField("rcvCoName")
    private String rcvCoName;

    /**
     * 开户行
     */
    @TableField("bankName")
    private String bankName;

    /**
     * 税号
     */
    @TableField("taxNo")
    private String taxNo;

    /**
     * 帐号
     */
    @TableField("accountNo")
    private String accountNo;


    /**
     * 联行号
     */
    @TableField("bankNum")
    private String bankNum;

    /**
     * 所属银行
     */
    @TableField("ownBank")
    private String ownBank;

    /**
     * 公司简称
     */
    @TableField("coNameJc")
    private String coNameJc;


    /**
     * 州/省
     */
    @TableField("state")
    private String state;


    /**
     * 城市
     */
    @TableField("city")
    private String city;


    /**
     * 应付金额
     */
    @TableField("dueAmount")
    private BigDecimal dueAmount;


    /**
     * 应付本位币金额
     */
    @TableField("dueAmountS")
    private BigDecimal dueAmountS;


    /**
     * 实付金额
     */
    @TableField("amounts")
    private BigDecimal amounts;


    /**
     * 所属团队
     */
    @TableField("teamId")
    private Long teamId;

    /**
     * 经手人
     */
    @TableField("personId")
    private Long personId;

    /**
     * 付款人
     */
    @TableField("accMen1")
    private Integer accMen1;

    /**
     * 付款单后补
     */
    @TableField("flag1")
    private Integer flag1;

    /**
     * 付款单后补日期
     */
    @TableField("payDate1")
    private Date payDate1;


    /**
     * 发票后补
     */
    @TableField("flag2")
    private Integer flag2;

    /**
     * 发票后补日期
     */
    @TableField("payDate2")
    private Date payDate2;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @TableField("accStaut")
    private String accStaut;
    @TableField("accountant")
    private Integer accountant;
    @TableField("accMen")
    private Integer accMen;


    /**
     * 远期结汇编码
     */
    @TableField("webNo")
    private String webNo;

    @TableField("empid1")
    private Long empid1;

    @TableField("docNo")
    private String docNo;

    @TableField("docId")
    private Long docId;

    @TableField("auditDate")
    private Date auditDate;

    @TableField("payfrom")
    private String payFrom;

    @TableField("docmid")
    private Long docmid;

    @TableField("paymentsid")
    private Long paymentsid;

    /**
     *
     */
    @TableField("paymentType")
    private Integer paymentType;

    /**
     *  申请单的  状态
     */
    @TableField("applyStatus")
    private Integer applyStatus;

    /**
     *  申请单的  状态
     */
    @TableField("applyRemark")
    private String applyRemark;



    public IePayments() {
    }

    @Override
    public String toString() {
        return "IePayments{" + "payNo='" + payNo + '\'' + ", billDate=" + billDate + ", duePayDate=" + duePayDate + ", accPayDate=" + accPayDate + ", objectNo='" + objectNo + '\'' + ", payType='" + payType + '\'' + ", payMode='" + payMode + '\'' + ", payStatus='" + payStatus + '\'' + ", currencyCode='" + currencyCode + '\'' + ", auditStatus='" + auditStatus + '\'' + ", bankListNo='" + bankListNo + '\'' + ", orderType='" + orderType + '\'' + ", exchRate=" + exchRate + ", coType='" + coType + '\'' + ", deptId=" + deptId + ", employeeId=" + employeeId + ", employeeNo='" + employeeNo + '\'' + ", accountNo1='" + accountNo1 + '\'' + ", bankName1='" + bankName1 + '\'' + ", companyNo='" + companyNo + '\'' + ", rcvCoName='" + rcvCoName + '\'' + ", bankName='" + bankName + '\'' + ", taxNo='" + taxNo + '\'' + ", accountNo='" + accountNo + '\'' + ", bankNum='" + bankNum + '\'' + ", ownBank='" + ownBank + '\'' + ", coNameJc='" + coNameJc + '\'' + ", state='" + state + '\'' + ", city='" + city + '\'' + ", dueAmount=" + dueAmount + ", dueAmountS=" + dueAmountS + ", teamId=" + teamId + ", personId=" + personId + ", accMen1=" + accMen1 + ", flag1=" + flag1 + ", payDate1=" + payDate1 + ", flag2=" + flag2 + ", payDate2=" + payDate2 + ", remark='" + remark + '\'' + ", accStaut='" + accStaut + '\'' + ", accountant=" + accountant + ", accMen=" + accMen + ", webNo='" + webNo + '\'' + ", empid1=" + empid1 + ", docNo='" + docNo + '\'' + ", docId=" + docId + ", auditDate=" + auditDate + '}';
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getDuePayDate() {
        return duePayDate;
    }

    public void setDuePayDate(Date duePayDate) {
        this.duePayDate = duePayDate;
    }

    public Date getAccPayDate() {
        return accPayDate;
    }

    public void setAccPayDate(Date accPayDate) {
        this.accPayDate = accPayDate;
    }

    public String getObjectNo() {
        return objectNo;
    }

    public void setObjectNo(String objectNo) {
        this.objectNo = objectNo;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getPayMode() {
        return payMode;
    }

    public void setPayMode(String payMode) {
        this.payMode = payMode;
    }

    public String getPayStatus() {
        return payStatus;
    }

    public void setPayStatus(String payStatus) {
        this.payStatus = payStatus;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getAuditStatus() {
        return StringUtils.trimToEmpty(auditStatus);
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getBankListNo() {
        return bankListNo;
    }

    public void setBankListNo(String bankListNo) {
        this.bankListNo = bankListNo;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public BigDecimal getExchRate() {
        return exchRate;
    }

    public void setExchRate(BigDecimal exchRate) {
        this.exchRate = exchRate;
    }

    public String getCoType() {
        return StringUtils.trimToEmpty(coType);
    }

    public void setCoType(String coType) {
        this.coType = coType;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getAccountNo1() {
        return accountNo1;
    }

    public void setAccountNo1(String accountNo1) {
        this.accountNo1 = accountNo1;
    }

    public String getCompanyNo() {
        return StringUtils.trimToEmpty(companyNo);
    }

    public void setCompanyNo(String companyNo) {
        this.companyNo = companyNo;
    }

    public String getBankName1() {
        return bankName1;
    }

    public void setBankName1(String bankName1) {
        this.bankName1 = bankName1;
    }


    public String getRcvCoName() {
        return rcvCoName;
    }

    public void setRcvCoName(String rcvCoName) {
        this.rcvCoName = rcvCoName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getTaxNo() {
        return taxNo;
    }

    public void setTaxNo(String taxNo) {
        this.taxNo = taxNo;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBankNum() {
        return bankNum;
    }

    public void setBankNum(String bankNum) {
        this.bankNum = bankNum;
    }

    public String getOwnBank() {
        return ownBank;
    }

    public void setOwnBank(String ownBank) {
        this.ownBank = ownBank;
    }

    public String getCoNameJc() {
        return coNameJc;
    }

    public void setCoNameJc(String coNameJc) {
        this.coNameJc = coNameJc;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public BigDecimal getDueAmount() {
        return dueAmount == null ? BigDecimal.ZERO : dueAmount;
    }

    public void setDueAmount(BigDecimal dueAmount) {
        this.dueAmount = dueAmount;
    }

    public BigDecimal getDueAmountS() {
        return dueAmountS == null ? BigDecimal.ZERO : dueAmountS;
    }

    public void setDueAmountS(BigDecimal dueAmountS) {
        this.dueAmountS = dueAmountS;
    }

    public Long getTeamId() {
        return teamId;
    }

    public void setTeamId(Long teamId) {
        this.teamId = teamId;
    }

    public Long getPersonId() {
        return personId;
    }

    public void setPersonId(Long personId) {
        this.personId = personId;
    }

    public Integer getAccMen1() {
        return accMen1;
    }

    public void setAccMen1(Integer accMen1) {
        this.accMen1 = accMen1;
    }

    public Integer getFlag1() {
        return flag1;
    }

    public void setFlag1(Integer flag1) {
        this.flag1 = flag1;
    }

    public Date getPayDate1() {
        return payDate1;
    }

    public void setPayDate1(Date payDate1) {
        this.payDate1 = payDate1;
    }

    public Integer getFlag2() {
        return flag2;
    }

    public void setFlag2(Integer flag2) {
        this.flag2 = flag2;
    }

    public Date getPayDate2() {
        return payDate2;
    }

    public void setPayDate2(Date payDate2) {
        this.payDate2 = payDate2;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getAccStaut() {
        return StringUtils.trim(accStaut);
    }

    public void setAccStaut(String accStaut) {
        this.accStaut = accStaut;
    }

    public Integer getAccountant() {
        return accountant == null ? 0 : accountant;
    }

    public void setAccountant(Integer accountant) {
        this.accountant = accountant;
    }

    public Integer getAccMen() {
        return accMen == null ? 0 : accMen;
    }

    public void setAccMen(Integer accMen) {
        this.accMen = accMen;
    }

    public String getWebNo() {
        return webNo;
    }

    public void setWebNo(String webNo) {
        this.webNo = webNo;
    }

    public Long getEmpid1() {
        return empid1;
    }

    public void setEmpid1(Long empid1) {
        this.empid1 = empid1;
    }

    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }

    public Long getDocId() {
        return docId;
    }

    public void setDocId(Long docId) {
        this.docId = docId;
    }

    public Date getAuditDate() {
        return auditDate;
    }

    public void setAuditDate(Date auditDate) {
        this.auditDate = auditDate;
    }

    public String getPayFrom() {
        return payFrom;
    }

    public void setPayFrom(String payFrom) {
        this.payFrom = payFrom;
    }

    public Long getDocmid() {
        return docmid;
    }

    public void setDocmid(Long docmid) {
        this.docmid = docmid;
    }

    public BigDecimal getAmounts() {
        return amounts;
    }

    public void setAmounts(BigDecimal amounts) {
        this.amounts = amounts;
    }

    public Long getPaymentsid() {
        return paymentsid;
    }

    public void setPaymentsid(Long paymentsid) {
        this.paymentsid = paymentsid;
    }

    public Integer getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(Integer paymentType) {
        this.paymentType = paymentType;
    }

    public Integer getApplyStatus() {
        return applyStatus;
    }

    public void setApplyStatus(Integer applyStatus) {
        this.applyStatus = applyStatus;
    }

    public String getApplyRemark() {
        return applyRemark;
    }

    public void setApplyRemark(String applyRemark) {
        this.applyRemark = applyRemark;
    }
}
