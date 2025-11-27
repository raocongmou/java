package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 进项发票对象 ie_po_inv_net
 *
 * @author Xsx
 * @date 2025-02-25
 */

@DS("sqlserverdb")
@TableName("ie_po_inv_net")
public class IePoInvNet extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 1
     */
    @TableId("pkId")
    private Long pkId;

    /**
     * 1
     */
    @TableField("poInvoiceNo")
    private String poInvoiceNo;

    /**
     * 1
     */
    @TableField("poInvoiceCode")
    private String poInvoiceCode;

    /**
     * 1
     */
    @TableField("poInvoiceDate")
    private Date poInvoiceDate;

    /**
     * 1
     */
    @TableField("buyerName")
    private String buyerName;

    /**
     * 1
     */
    @TableField("buyerTaxNo")
    private String buyerTaxNo;

    /**
     * 1
     */
    @TableField("buyerAddress")
    private String buyerAddress;

    /**
     * 1
     */
    @TableField("buyerBank")
    private String buyerBank;

    /**
     * 1
     */
    @TableField("salerName")
    private String salerName;

    /**
     * 1
     */
    @TableField("salerTaxNo")
    private String salerTaxNo;

    /**
     * 1
     */
    @TableField("salerAddress")
    private String salerAddress;

    /**
     * 1
     */
    @TableField("salerBank")
    private String salerBank;

    /**
     * 1
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 1
     */
    @TableField("amountTax")
    private BigDecimal amountTax;

    /**
     * 1
     */
    @TableField("amountDx")
    private String amountDx;

    /**
     * 1
     */
    @TableField("remark")
    private String remark;

    /**
     * 1
     */
    @TableField("orgCoNo")
    private String orgCoNo;

    /**
     * 1
     */
    @TableField("orgNo")
    private String orgNo;

    /**
     * 1
     */
    @TableField("employeeNo")
    private String employeeNo;

    /**
     * 1
     */
    @TableField("empNo")
    private String empNo;

    /**
     * 1
     */
    @TableField("rl_datetime")
    private Date rlDatetime;

    /**
     * 1
     */
    @TableField("rl_type")
    private String rlType;

    /**
     * 1
     */
    @TableField("salerName1")
    private String salerName1;

    /**
     * 1
     */
    @TableField("saler_vendorNo")
    private String salerVendorNo;

    /**
     * 1
     */
    @TableField("rz_flag")
    private Long rzFlag;

    /**
     * 1
     */
    @TableField("rz_user")
    private String rzUser;

    /**
     * 1
     */
    @TableField("rz_time")
    private Date rzTime;

    /**
     * 1
     */
    @TableField("rz_remark")
    private String rzRemark;

    /**
     * 1
     */
    @TableField("rz_type")
    private String rzType;

    /**
     * 1
     */
    @TableField("rz_belongTime")
    private String rzBelongTime;

    /**
     * 1
     */
    @TableField("failureCode")
    private String failureCode;

    /**
     * 1
     */
    @TableField("failureReason")
    private String failureReason;

    /**
     * 1
     */
    @TableField("flag_used")
    private String flagUsed;

    /**
     * 1
     */
    @TableField("flag_convert")
    private String flagConvert;

    /**
     * 1
     */
    @TableField("flag_ly")
    private String flagLy;

    /**
     * 1
     */
    @TableField("flag_zeroRate")
    private String flagZeroRate;

    /**
     * 1
     */
    @TableField("flag_check")
    private String flagCheck;

    /**
     * 1
     */
    @TableField("flag_hl")
    private String flagHl;

    /**
     * 1
     */
    @TableField("flag_receive")
    private String flagReceive;

    /**
     * 1
     */
    @TableField("amt_ws_gx")
    private BigDecimal amtWsGx;

    /**
     * 1
     */
    @TableField("amt_se_gx")
    private BigDecimal amtSeGx;

    /**
     * 1
     */
    @TableField("qty_sum")
    private Long qtySum;

    /**
     * 1
     */
    @TableField("qty_sum_gx")
    private Long qtySumGx;

    /**
     * 1
     */
    @TableField("distributeNo")
    private String distributeNo;

    /**
     * 1
     */
    @TableField("refNo")
    private String refNo;

    /**
     * 1
     */
    @TableField("poInvType")
    private String poInvType;

    /**
     * 1
     */
    @TableField("refNo1")
    private String refNo1;

    /**
     * 1
     */
    @TableField("batchNo")
    private String batchNo;

    /**
     * 1
     */
    @TableField("voucherNo")
    private String voucherNo;

    /**
     * 1
     */
    @TableField("flag_voucher")
    private String flagVoucher;

    /**
     * 1
     */
    @TableField("refNo2")
    private String refNo2;

    /**
     * 1
     */
    @TableField("rlType_flag")
    private Long rlTypeFlag;

    /**
     * 1
     */
    @TableField("pdtName_all")
    private String pdtNameAll;

    /**
     * 1
     */
    @TableField("commonType")
    private String commonType;

    /**
     * 1
     */
    @TableField("flag_hc")
    private Long flagHc;

    /**
     * 1
     */
    @TableField("erpInvClass")
    private String erpInvClass;

    /**
     * 1
     */
    @TableField("erpInvType")
    private String erpInvType;

    /**
     * 1
     */
    @TableField("erpInvPay")
    private Long erpInvPay;

    /**
     * 1
     */
    @TableField("salerTaxNo1")
    private String salerTaxNo1;

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public String getPoInvoiceNo() {
        return poInvoiceNo;
    }

    public void setPoInvoiceNo(String poInvoiceNo) {
        this.poInvoiceNo = poInvoiceNo;
    }

    public String getPoInvoiceCode() {
        return poInvoiceCode;
    }

    public void setPoInvoiceCode(String poInvoiceCode) {
        this.poInvoiceCode = poInvoiceCode;
    }

    public Date getPoInvoiceDate() {
        return poInvoiceDate;
    }

    public void setPoInvoiceDate(Date poInvoiceDate) {
        this.poInvoiceDate = poInvoiceDate;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getBuyerTaxNo() {
        return buyerTaxNo;
    }

    public void setBuyerTaxNo(String buyerTaxNo) {
        this.buyerTaxNo = buyerTaxNo;
    }

    public String getBuyerAddress() {
        return buyerAddress;
    }

    public void setBuyerAddress(String buyerAddress) {
        this.buyerAddress = buyerAddress;
    }

    public String getBuyerBank() {
        return buyerBank;
    }

    public void setBuyerBank(String buyerBank) {
        this.buyerBank = buyerBank;
    }

    public String getSalerName() {
        return salerName;
    }

    public void setSalerName(String salerName) {
        this.salerName = salerName;
    }

    public String getSalerTaxNo() {
        return salerTaxNo;
    }

    public void setSalerTaxNo(String salerTaxNo) {
        this.salerTaxNo = salerTaxNo;
    }

    public String getSalerAddress() {
        return salerAddress;
    }

    public void setSalerAddress(String salerAddress) {
        this.salerAddress = salerAddress;
    }

    public String getSalerBank() {
        return salerBank;
    }

    public void setSalerBank(String salerBank) {
        this.salerBank = salerBank;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmountTax() {
        return amountTax;
    }

    public void setAmountTax(BigDecimal amountTax) {
        this.amountTax = amountTax;
    }

    public String getAmountDx() {
        return amountDx;
    }

    public void setAmountDx(String amountDx) {
        this.amountDx = amountDx;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getOrgCoNo() {
        return orgCoNo;
    }

    public void setOrgCoNo(String orgCoNo) {
        this.orgCoNo = orgCoNo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmpNo() {
        return empNo;
    }

    public void setEmpNo(String empNo) {
        this.empNo = empNo;
    }

    public Date getRlDatetime() {
        return rlDatetime;
    }

    public void setRlDatetime(Date rlDatetime) {
        this.rlDatetime = rlDatetime;
    }

    public String getRlType() {
        return rlType;
    }

    public void setRlType(String rlType) {
        this.rlType = rlType;
    }

    public String getSalerName1() {
        return salerName1;
    }

    public void setSalerName1(String salerName1) {
        this.salerName1 = salerName1;
    }

    public String getSalerVendorNo() {
        return salerVendorNo;
    }

    public void setSalerVendorNo(String salerVendorNo) {
        this.salerVendorNo = salerVendorNo;
    }

    public Long getRzFlag() {
        return rzFlag;
    }

    public void setRzFlag(Long rzFlag) {
        this.rzFlag = rzFlag;
    }

    public String getRzUser() {
        return rzUser;
    }

    public void setRzUser(String rzUser) {
        this.rzUser = rzUser;
    }

    public Date getRzTime() {
        return rzTime;
    }

    public void setRzTime(Date rzTime) {
        this.rzTime = rzTime;
    }

    public String getRzRemark() {
        return rzRemark;
    }

    public void setRzRemark(String rzRemark) {
        this.rzRemark = rzRemark;
    }

    public String getRzType() {
        return rzType;
    }

    public void setRzType(String rzType) {
        this.rzType = rzType;
    }

    public String getRzBelongTime() {
        return rzBelongTime;
    }

    public void setRzBelongTime(String rzBelongTime) {
        this.rzBelongTime = rzBelongTime;
    }

    public String getFailureCode() {
        return failureCode;
    }

    public void setFailureCode(String failureCode) {
        this.failureCode = failureCode;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }

    public String getFlagUsed() {
        return flagUsed;
    }

    public void setFlagUsed(String flagUsed) {
        this.flagUsed = flagUsed;
    }

    public String getFlagConvert() {
        return flagConvert;
    }

    public void setFlagConvert(String flagConvert) {
        this.flagConvert = flagConvert;
    }

    public String getFlagLy() {
        return flagLy;
    }

    public void setFlagLy(String flagLy) {
        this.flagLy = flagLy;
    }

    public String getFlagZeroRate() {
        return flagZeroRate;
    }

    public void setFlagZeroRate(String flagZeroRate) {
        this.flagZeroRate = flagZeroRate;
    }

    public String getFlagCheck() {
        return flagCheck;
    }

    public void setFlagCheck(String flagCheck) {
        this.flagCheck = flagCheck;
    }

    public String getFlagHl() {
        return flagHl;
    }

    public void setFlagHl(String flagHl) {
        this.flagHl = flagHl;
    }

    public String getFlagReceive() {
        return flagReceive;
    }

    public void setFlagReceive(String flagReceive) {
        this.flagReceive = flagReceive;
    }

    public BigDecimal getAmtWsGx() {
        return amtWsGx == null ? BigDecimal.ONE : amtWsGx;
    }

    public void setAmtWsGx(BigDecimal amtWsGx) {
        this.amtWsGx = amtWsGx;
    }

    public BigDecimal getAmtSeGx() {
        return amtSeGx == null ? BigDecimal.ZERO : amtSeGx;
    }

    public void setAmtSeGx(BigDecimal amtSeGx) {
        this.amtSeGx = amtSeGx;
    }

    public Long getQtySum() {
        return qtySum;
    }

    public void setQtySum(Long qtySum) {
        this.qtySum = qtySum;
    }

    public Long getQtySumGx() {
        return qtySumGx;
    }

    public void setQtySumGx(Long qtySumGx) {
        this.qtySumGx = qtySumGx;
    }

    public String getDistributeNo() {
        return distributeNo;
    }

    public void setDistributeNo(String distributeNo) {
        this.distributeNo = distributeNo;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public String getPoInvType() {
        return poInvType;
    }

    public void setPoInvType(String poInvType) {
        this.poInvType = poInvType;
    }

    public String getRefNo1() {
        return refNo1;
    }

    public void setRefNo1(String refNo1) {
        this.refNo1 = refNo1;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getVoucherNo() {
        return voucherNo;
    }

    public void setVoucherNo(String voucherNo) {
        this.voucherNo = voucherNo;
    }

    public String getFlagVoucher() {
        return flagVoucher;
    }

    public void setFlagVoucher(String flagVoucher) {
        this.flagVoucher = flagVoucher;
    }

    public String getRefNo2() {
        return refNo2;
    }

    public void setRefNo2(String refNo2) {
        this.refNo2 = refNo2;
    }

    public Long getRlTypeFlag() {
        return rlTypeFlag;
    }

    public void setRlTypeFlag(Long rlTypeFlag) {
        this.rlTypeFlag = rlTypeFlag;
    }

    public String getPdtNameAll() {
        return pdtNameAll;
    }

    public void setPdtNameAll(String pdtNameAll) {
        this.pdtNameAll = pdtNameAll;
    }

    public String getCommonType() {
        return commonType;
    }

    public void setCommonType(String commonType) {
        this.commonType = commonType;
    }

    public Long getFlagHc() {
        return flagHc;
    }

    public void setFlagHc(Long flagHc) {
        this.flagHc = flagHc;
    }

    public String getErpInvClass() {
        return erpInvClass;
    }

    public void setErpInvClass(String erpInvClass) {
        this.erpInvClass = erpInvClass;
    }

    public String getErpInvType() {
        return erpInvType;
    }

    public void setErpInvType(String erpInvType) {
        this.erpInvType = erpInvType;
    }

    public Long getErpInvPay() {
        return erpInvPay;
    }

    public void setErpInvPay(Long erpInvPay) {
        this.erpInvPay = erpInvPay;
    }

    public String getSalerTaxNo1() {
        return salerTaxNo1;
    }

    public void setSalerTaxNo1(String salerTaxNo1) {
        this.salerTaxNo1 = salerTaxNo1;
    }
}
