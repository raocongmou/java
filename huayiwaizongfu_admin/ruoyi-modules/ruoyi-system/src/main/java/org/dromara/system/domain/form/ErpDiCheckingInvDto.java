package org.dromara.system.domain.form;

import java.math.BigDecimal;

/**
 * 关单核销 提供的页面  出口信息
 */
public class ErpDiCheckingInvDto {

    private Long pkId;
    private Long mPkId;
    private String poInvoiceNo;
    private String poInvoiceCode;
    private String orgCoNo;
    private String orgNo;
    private String erpInvType;
    private String deptName;
    private String employeeNo;
    private String employeeName;
    private String empNo;
    private String empName;
    private Integer detailNo;
    private String poInvoiceDate;
    private String salerName1;
    private String salerVendorNo;
    private String pdtName;
    private String hxPdtName;
    private BigDecimal detailAmount;
    private BigDecimal taxAmount;
    private BigDecimal unitPrice;
    private String spec;
    private String unit;
    private BigDecimal qty;
    private BigDecimal taxRate;
    private String buyerName;
    private String poInvType;
    private String rlType;
    private String etpInvType;
    private BigDecimal qtyGx;
    private BigDecimal sumHxQty;

    public ErpDiCheckingInvDto() {
    }

    @Override
    public String toString() {
        return "ErpDiCheckingInvDto{" +
            "pkId=" + pkId +
            ", mPkId=" + mPkId +
            ", poInvoiceNo='" + poInvoiceNo + '\'' +
            ", poInvoiceCode='" + poInvoiceCode + '\'' +
            ", orgCoNo='" + orgCoNo + '\'' +
            ", orgNo='" + orgNo + '\'' +
            ", employeeNo='" + employeeNo + '\'' +
            ", empNo='" + empNo + '\'' +
            ", detailNo=" + detailNo +
            ", poInvoiceDate='" + poInvoiceDate + '\'' +
            ", salerName1='" + salerName1 + '\'' +
            ", salerVendorNo='" + salerVendorNo + '\'' +
            ", pdtName='" + pdtName + '\'' +
            ", detailAmount=" + detailAmount +
            ", taxAmount=" + taxAmount +
            ", spec='" + spec + '\'' +
            ", unit='" + unit + '\'' +
            ", qty=" + qty +
            ", taxRate=" + taxRate +
            ", buyerName='" + buyerName + '\'' +
            ", poInvType='" + poInvType + '\'' +
            ", rlType='" + rlType + '\'' +
            ", etpInvType='" + etpInvType + '\'' +
            ", qtyGx=" + qtyGx +
            '}';
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public Long getmPkId() {
        return mPkId;
    }

    public void setmPkId(Long mPkId) {
        this.mPkId = mPkId;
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

    public Integer getDetailNo() {
        return detailNo;
    }

    public void setDetailNo(Integer detailNo) {
        this.detailNo = detailNo;
    }

    public String getPoInvoiceDate() {
        return poInvoiceDate;
    }

    public void setPoInvoiceDate(String poInvoiceDate) {
        this.poInvoiceDate = poInvoiceDate;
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

    public String getPdtName() {
        return pdtName;
    }

    public void setPdtName(String pdtName) {
        this.pdtName = pdtName;
    }

    public BigDecimal getDetailAmount() {
        return detailAmount;
    }

    public void setDetailAmount(BigDecimal detailAmount) {
        this.detailAmount = detailAmount;
    }

    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public BigDecimal getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(BigDecimal taxRate) {
        this.taxRate = taxRate;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getPoInvType() {
        return poInvType;
    }

    public void setPoInvType(String poInvType) {
        this.poInvType = poInvType;
    }

    public String getRlType() {
        return rlType;
    }

    public void setRlType(String rlType) {
        this.rlType = rlType;
    }

    public String getEtpInvType() {
        return etpInvType;
    }

    public void setEtpInvType(String etpInvType) {
        this.etpInvType = etpInvType;
    }

    public BigDecimal getQtyGx() {
        return qtyGx == null ? BigDecimal.ZERO : qtyGx;
    }

    public void setQtyGx(BigDecimal qtyGx) {
        this.qtyGx = qtyGx;
    }

    public String getHxPdtName() {
        return hxPdtName;
    }

    public void setHxPdtName(String hxPdtName) {
        this.hxPdtName = hxPdtName;
    }

    public BigDecimal getSumHxQty() {
        return sumHxQty == null ? BigDecimal.ZERO : sumHxQty;
    }

    public void setSumHxQty(BigDecimal sumHxQty) {
        this.sumHxQty = sumHxQty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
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

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getErpInvType() {
        return erpInvType;
    }

    public void setErpInvType(String erpInvType) {
        this.erpInvType = erpInvType;
    }
}

