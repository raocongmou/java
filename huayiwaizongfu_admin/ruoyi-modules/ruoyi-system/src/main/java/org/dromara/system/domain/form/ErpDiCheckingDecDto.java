package org.dromara.system.domain.form;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 关单核销 提供的页面  出口信息
 */
public class ErpDiCheckingDecDto {
    private String invoiceNo;
    private String currencyCode;
    private String customerNo;
    private String coNameE;
    private Integer employeeId;
    private String employeeName;
    private Integer deptId;
    private String deptName;
    private Integer empId;
    private String empName;
    private String expNoticNo;
    private String coNameJc;
    private String invoiceNo1;
    private Long invoiceMid;
    private Long pdtId;
    private String pdtNo1;
    private String pdtName;
    private String hxPdtName;
    private String pdtNameE;
    private String pdtCodeC;
    private String specificatione;
    private BigDecimal unitPrice;
    private BigDecimal gQty;
    private BigDecimal nowQty;
    private String gUnit;
    private BigDecimal qty1;
    private String uom1;
    private BigDecimal qty2;
    private String uom2;
    private BigDecimal hxQty;
    private String hxUnit;
    private String sumQty;
    private String entryId;
    private Date exportDate;
    private String coNameC;
    private String gNo;
    private Long jobDutyId;
    private String jobDutyName;

    private BigDecimal sumHxQty;

    public ErpDiCheckingDecDto() {
    }

    @Override
    public String toString() {
        return "ErpDiCheckingDecDto{" +
            "invoiceNo='" + invoiceNo + '\'' +
            ", currencyCode='" + currencyCode + '\'' +
            ", customerNo='" + customerNo + '\'' +
            ", coNameE='" + coNameE + '\'' +
            ", employeeId=" + employeeId +
            ", deptId=" + deptId +
            ", empId=" + empId +
            ", expNoticNo='" + expNoticNo + '\'' +
            ", coNameJc='" + coNameJc + '\'' +
            ", invoiceNo1='" + invoiceNo1 + '\'' +
            ", invoiceMid=" + invoiceMid +
            ", pdtId=" + pdtId +
            ", pdtNo1='" + pdtNo1 + '\'' +
            ", pdtName='" + pdtName + '\'' +
            ", pdtNameE='" + pdtNameE + '\'' +
            ", pdtCodeC='" + pdtCodeC + '\'' +
            ", specificatione='" + specificatione + '\'' +
            ", unitPrice=" + unitPrice +
            ", gQty=" + gQty +
            ", gUnit='" + gUnit + '\'' +
            ", qty1=" + qty1 +
            ", uom1='" + uom1 + '\'' +
            ", qty2=" + qty2 +
            ", uom2='" + uom2 + '\'' +
            ", hxQty=" + hxQty +
            ", hxUnit='" + hxUnit + '\'' +
            ", sumQty='" + sumQty + '\'' +
            ", entryId='" + entryId + '\'' +
            ", exportDate=" + exportDate +
            ", coNameC='" + coNameC + '\'' +
            ", gNo='" + gNo + '\'' +
            ", jobDutyId=" + jobDutyId +
            ", jobDutyName='" + jobDutyName + '\'' +
            '}';
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCustomerNo() {
        return customerNo;
    }

    public void setCustomerNo(String customerNo) {
        this.customerNo = customerNo;
    }

    public String getCoNameE() {
        return coNameE;
    }

    public void setCoNameE(String coNameE) {
        this.coNameE = coNameE;
    }

    public Integer getEmployeeId() {
        return employeeId == null ? 0 : employeeId;
    }

    public void setEmployeeId(Integer employeeId) {
        this.employeeId = employeeId;
    }

    public Integer getDeptId() {
        return deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getExpNoticNo() {
        return expNoticNo;
    }

    public void setExpNoticNo(String expNoticNo) {
        this.expNoticNo = expNoticNo;
    }

    public String getCoNameJc() {
        return coNameJc;
    }

    public void setCoNameJc(String coNameJc) {
        this.coNameJc = coNameJc;
    }

    public String getInvoiceNo1() {
        return invoiceNo1;
    }

    public void setInvoiceNo1(String invoiceNo1) {
        this.invoiceNo1 = invoiceNo1;
    }

    public Long getInvoiceMid() {
        return invoiceMid;
    }

    public void setInvoiceMid(Long invoiceMid) {
        this.invoiceMid = invoiceMid;
    }

    public Long getPdtId() {
        return pdtId;
    }

    public void setPdtId(Long pdtId) {
        this.pdtId = pdtId;
    }

    public String getPdtNo1() {
        return pdtNo1;
    }

    public void setPdtNo1(String pdtNo1) {
        this.pdtNo1 = pdtNo1;
    }

    public String getPdtName() {
        return pdtName;
    }

    public void setPdtName(String pdtName) {
        this.pdtName = pdtName;
    }

    public String getPdtNameE() {
        return pdtNameE;
    }

    public void setPdtNameE(String pdtNameE) {
        this.pdtNameE = pdtNameE;
    }

    public String getPdtCodeC() {
        return pdtCodeC;
    }

    public void setPdtCodeC(String pdtCodeC) {
        this.pdtCodeC = pdtCodeC;
    }

    public String getSpecificatione() {
        return specificatione;
    }

    public void setSpecificatione(String specificatione) {
        this.specificatione = specificatione;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getgQty() {
        return gQty;
    }

    public void setgQty(BigDecimal gQty) {
        this.gQty = gQty;
    }

    public String getgUnit() {
        return gUnit;
    }

    public void setgUnit(String gUnit) {
        this.gUnit = gUnit;
    }

    public BigDecimal getQty1() {
        return qty1;
    }

    public void setQty1(BigDecimal qty1) {
        this.qty1 = qty1;
    }

    public String getUom1() {
        return uom1;
    }

    public void setUom1(String uom1) {
        this.uom1 = uom1;
    }

    public BigDecimal getQty2() {
        return qty2;
    }

    public void setQty2(BigDecimal qty2) {
        this.qty2 = qty2;
    }

    public String getUom2() {
        return uom2;
    }

    public void setUom2(String uom2) {
        this.uom2 = uom2;
    }

    public BigDecimal getHxQty() {
        return hxQty == null ? BigDecimal.ZERO : hxQty;
    }

    public void setHxQty(BigDecimal hxQty) {
        this.hxQty = hxQty;
    }

    public String getHxUnit() {
        return hxUnit;
    }

    public void setHxUnit(String hxUnit) {
        this.hxUnit = hxUnit;
    }

    public String getSumQty() {
        return sumQty;
    }

    public void setSumQty(String sumQty) {
        this.sumQty = sumQty;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Date getExportDate() {
        return exportDate;
    }

    public void setExportDate(Date exportDate) {
        this.exportDate = exportDate;
    }

    public String getCoNameC() {
        return coNameC;
    }

    public void setCoNameC(String coNameC) {
        this.coNameC = coNameC;
    }

    public String getgNo() {
        return gNo;
    }

    public void setgNo(String gNo) {
        this.gNo = gNo;
    }

    public Long getJobDutyId() {
        return jobDutyId;
    }

    public void setJobDutyId(Long jobDutyId) {
        this.jobDutyId = jobDutyId;
    }

    public String getJobDutyName() {
        return jobDutyName;
    }

    public void setJobDutyName(String jobDutyName) {
        this.jobDutyName = jobDutyName;
    }

    public BigDecimal getNowQty() {
        return nowQty == null ? BigDecimal.ZERO : nowQty;
    }

    public void setNowQty(BigDecimal nowQty) {
        this.nowQty = nowQty;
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

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    /**
     * @param pdtName
     * @param qty
     * @param unit
     * @return
     */
    public boolean match(String pdtName, BigDecimal qty, String unit) {

        // 名称不一致 返回false
        if (!this.hxPdtName.equals(pdtName)) {
            return false;
        }
        BigDecimal toHxQty = getToHxQtyByUnit(unit);
        // 核销单位不一致 返回false
        if (StringUtils.isNotEmpty(this.hxUnit) && !this.hxUnit.equals(unit)) {
            return false;
        }
        //单位无法匹配
        if (!unit.equals(getgUnit()) && !unit.equals(getUom1()) && !unit.equals(getUom2())) {
            return false;
        }
        BigDecimal toHxQtyByUnit = getToHxQtyByUnit(unit);
        // 如果发票的数量指定为进项的数量
        return qty.compareTo(toHxQtyByUnit) == 0;
    }

    /**
     * 根据单位获取当前行的可以核销的数量
     *
     * @param unit
     * @return
     */
    public BigDecimal getToHxQtyByUnit(String unit) {
        //  与已有的核销单位不一致， 则直接错误
        if (StringUtils.isNotEmpty(getHxUnit()) && !unit.equals(getHxUnit())) {
            return BigDecimal.ZERO;
        }
        //与其他的三个单位不一致， 返回
        if (!unit.equals(getgUnit()) && !unit.equals(getUom1()) && !unit.equals(getUom2())) {
            return BigDecimal.ZERO;
        }

        // 本次的数量用户指定的核销数量
        BigDecimal userQty = getNowQty();
        // 已经核销的数量 -数据库中
        BigDecimal hasHxQty = getHxQty();
        // 累计核销数量
        BigDecimal sumHxQtyLj = getSumHxQty();
        /// 商品的有效数量
        BigDecimal pdtQty = BigDecimal.ZERO;
        // 有效数量
        if (StringUtils.isEmpty(getHxUnit())) {
            if (unit.equals(getgUnit())) {
                pdtQty = getgQty();
            } else if (unit.equals(getUom1())) {
                pdtQty = getQty1();
            } else if (unit.equals(getUom2())) {
                pdtQty = getQty2();
            }
        } else {
            if (getHxUnit().equals(getgUnit())) {
                pdtQty = getgQty();
            } else if (getHxUnit().equals(getUom1())) {
                pdtQty = getQty1();
            } else if (getHxUnit().equals(getUom2())) {
                pdtQty = getQty2();
            }
        }

        /// 最大可核销数量  商品 - 数据库核销数量
        BigDecimal maxCanHxQty = pdtQty.subtract(hasHxQty);
        // 用户  指定了 核销数量
        if (userQty.compareTo(BigDecimal.ZERO) > 0) {
            if (userQty.compareTo(maxCanHxQty) < 0) {
                maxCanHxQty = userQty;
            }
        }
        return maxCanHxQty.subtract(sumHxQtyLj);
    }
}
