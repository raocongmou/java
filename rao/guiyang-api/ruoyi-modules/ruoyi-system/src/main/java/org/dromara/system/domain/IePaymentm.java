package org.dromara.system.domain;

import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.core.utils.StringUtils;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 付款单子表对象 IE_PaymentM
 *
 * @author Xsx
 * @date 2025-01-22
 */
@DS("kingbase")
@TableName("IE_PaymentM")
public class IePaymentm extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "paymentMid", type = IdType.AUTO)
    private Long paymentMid;

    /**
     * 付款单号
     */
    @TableField("payNo")
    private String payNo;

    /**
     * 付款项目（ie_table3x表的refobj = 'costfee')
     */
    @TableField("payItem")
    private String payItem;

    /**
     * 付款单据名称
     */
    @TableField("kndDoc")
    private String kndDoc;

    /**
     * 付款单据号
     */
    @TableField("docNo")
    private String docNo;

    /**
     * 应付款金额
     */
    @TableField("dueSum")
    private BigDecimal dueSum;

    /**
     * 实付款金额
     */
    @TableField("accSum")
    private BigDecimal accSum;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    @TableField("contral")
    private String contral;

    /**
     * 发票号
     */
    @TableField("invoicNo")
    private String invoicNo;

    /**
     * 部门
     */
    @TableField("deptId")
    private Long deptId;

    /**
     * 部门
     */
    @TableField(exist = false)
    private String deptName;

    /**
     * 业务员
     */
    @TableField("gruopId")
    private Long gruopId;

    /**
     * 业务员
     */
    @TableField("employeeId")
    private Long employeeId;

    /**
     * 合作方姓名
     */
    @TableField(exist = false)
    private String employeeName;
    /**
     * 货款标识（0：费用；1：货款）
     */
    @TableField("acctCode")
    private String acctCode;

    /**
     * 付款类型（1：成本支出；0：利润支出）
     */
    @TableField("payType")
    private String payType;

    /**
     * 录入人
     */
    @TableField("empId")
    private Long empId;

    @TableField("modDate")
    private Date modDate;
    @TableField("jzFlag")
    private Integer jzFlag;
    @TableField("jzAmountRmb")
    private BigDecimal jzAmountRmb;
    @TableField("jzAmountYb")
    private BigDecimal jzAmountYb;

    @TableField(exist = false)
    private String vRowKey;


    public IePaymentm() {
    }

    public Long getPaymentMid() {
        return paymentMid;
    }

    public void setPaymentMid(Long paymentMid) {
        this.paymentMid = paymentMid;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getPayItem() {
        return StringUtils.trim(payItem);
    }

    public void setPayItem(String payItem) {
        this.payItem = payItem;
    }

    public String getKndDoc() {
        return kndDoc;
    }

    public void setKndDoc(String kndDoc) {
        this.kndDoc = kndDoc;
    }

    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }

    public BigDecimal getDueSum() {
        return dueSum;
    }

    public void setDueSum(BigDecimal dueSum) {
        this.dueSum = dueSum;
    }

    public BigDecimal getAccSum() {
        return accSum;
    }

    public void setAccSum(BigDecimal accSum) {
        this.accSum = accSum;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getContral() {
        return contral;
    }

    public void setContral(String contral) {
        this.contral = contral;
    }

    public String getInvoicNo() {
        return invoicNo;
    }

    public void setInvoicNo(String invoicNo) {
        this.invoicNo = invoicNo;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getGruopId() {
        return gruopId;
    }

    public void setGruopId(Long gruopId) {
        this.gruopId = gruopId;
    }

    public Long getEmployeeId() {
        return employeeId == null ? 0L : employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getAcctCode() {
        return StringUtils.trimToEmpty(acctCode);
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public Long getEmpId() {
        return empId == null ? 0L : empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    public Date getModDate() {
        return modDate;
    }

    public void setModDate(Date modDate) {
        this.modDate = modDate;
    }

    public Integer getJzFlag() {
        return jzFlag;
    }

    public void setJzFlag(Integer jzFlag) {
        this.jzFlag = jzFlag;
    }

    public BigDecimal getJzAmountRmb() {
        return jzAmountRmb;
    }

    public void setJzAmountRmb(BigDecimal jzAmountRmb) {
        this.jzAmountRmb = jzAmountRmb;
    }

    public BigDecimal getJzAmountYb() {
        return jzAmountYb;
    }

    public void setJzAmountYb(BigDecimal jzAmountYb) {
        this.jzAmountYb = jzAmountYb;
    }

    public String getvRowKey() {
        return vRowKey;
    }

    public void setvRowKey(String vRowKey) {
        this.vRowKey = vRowKey;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }



}
