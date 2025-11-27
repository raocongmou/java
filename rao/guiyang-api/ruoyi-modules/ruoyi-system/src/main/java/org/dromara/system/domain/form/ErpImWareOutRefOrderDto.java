package org.dromara.system.domain.form;

import java.math.BigDecimal;
import java.util.Date;

public class ErpImWareOutRefOrderDto {
    private Long expNoticsId;
    private String expNoticNo;
    private String vendorNo;
    private String vendorName;
    private Long deptId;
    private String deptName;
    private String employeeNo;
    private String salePersonName;
    private String salePerson;
    private Long employeeId;
    private String employeeName;
    private String coNameJc;
    private String refNo;
    private String refNo1;
    private String wareLoc;
    private String wareLocNo;
    private Long pdtId;
    private String pdtNo1;
    private String pdtNameC;
    private String pdtNameE;
    private String spec;
    private String uom;
    private String uom1;
    private BigDecimal amountPs;
    private BigDecimal recQnttyItem;
    private BigDecimal recQnttyPiece;
    private Long impOrderSid;
    private String orderNo;
    private Long impNoticSid;
    private String invoiceNo;
    private Long orderMid;
    private Long impNoticMid;
    private Long originalSid;
    private Long originalId;
    private String lotNo;
    private BigDecimal atr;
    private String currencyCode;
    private BigDecimal unitCost;
    private BigDecimal unitCostNt;
    private BigDecimal amntRmb;
    private BigDecimal amntRmbNt;
    private BigDecimal amntRmbIn;
    private BigDecimal amntRmbNtIn;
    private BigDecimal hsdj;
    private BigDecimal bhsdj;
    private BigDecimal transferAmountOut;
    private BigDecimal unitCostF1;
    private BigDecimal amountFIn1;
    private String empName;
    private BigDecimal srkSl;
    private BigDecimal ckysSl;
    private BigDecimal ckysSl1;
    private BigDecimal kckSl;
    private String tradetype;
    private Date WareDate;
    private Long stockEmpid;
    private BigDecimal kckJs;

    public ErpImWareOutRefOrderDto() {
    }

    @Override
    public String toString() {
        return "ErpImWareOutRefOrderDto{" +
            "expNoticsId=" + expNoticsId +
            ", expNoticNo='" + expNoticNo + '\'' +
            ", vendorNo='" + vendorNo + '\'' +
            ", vendorName='" + vendorName + '\'' +
            ", deptId=" + deptId +
            ", deptName='" + deptName + '\'' +
            ", employeeNo=" + employeeNo +
            ", salePersonName='" + salePersonName + '\'' +
            ", salePerson='" + salePerson + '\'' +
            ", employeeId=" + employeeId +
            ", employeeName='" + employeeName + '\'' +
            ", coNameJc='" + coNameJc + '\'' +
            ", refNo='" + refNo + '\'' +
            ", refNo1='" + refNo1 + '\'' +
            ", wareLoc='" + wareLoc + '\'' +
            ", wareLocNo='" + wareLocNo + '\'' +
            ", pdtId=" + pdtId +
            ", pdtNo1='" + pdtNo1 + '\'' +
            ", pdtNameC='" + pdtNameC + '\'' +
            ", pdtNameE='" + pdtNameE + '\'' +
            ", spec='" + spec + '\'' +
            ", uom='" + uom + '\'' +
            ", uom1='" + uom1 + '\'' +
            ", amountPs=" + amountPs +
            ", recQnttyItem=" + recQnttyItem +
            ", recQnttyPiece=" + recQnttyPiece +
            ", impOrderSid=" + impOrderSid +
            ", orderNo='" + orderNo + '\'' +
            ", impNoticSid=" + impNoticSid +
            ", invoiceNo='" + invoiceNo + '\'' +
            ", orderMid=" + orderMid +
            ", impNoticMid=" + impNoticMid +
            ", originalSid=" + originalSid +
            ", originalId=" + originalId +
            ", lotNo='" + lotNo + '\'' +
            ", atr=" + atr +
            ", currencyCode='" + currencyCode + '\'' +
            ", unitCost=" + unitCost +
            ", unitCostNt=" + unitCostNt +
            ", amntRmb=" + amntRmb +
            ", amntRmbNt=" + amntRmbNt +
            ", amntRmbIn=" + amntRmbIn +
            ", amntRmbNtIn=" + amntRmbNtIn +
            ", hsdj=" + hsdj +
            ", bhsdj=" + bhsdj +
            ", transferAmountOut=" + transferAmountOut +
            ", unitCostF1=" + unitCostF1 +
            ", amountFIn1=" + amountFIn1 +
            ", empName='" + empName + '\'' +
            ", srkSl=" + srkSl +
            ", ckysSl=" + ckysSl +
            ", ckysSl1=" + ckysSl1 +
            ", tradetype='" + tradetype + '\'' +
            ", WareDate=" + WareDate +
            ", stockEmpid=" + stockEmpid +
            ", kckSl=" + kckSl +
            ", kckJs=" + kckJs +
            '}';
    }

    public Long getExpNoticsId() {
        return expNoticsId;
    }

    public void setExpNoticsId(Long expNoticsId) {
        this.expNoticsId = expNoticsId;
    }

    public String getExpNoticNo() {
        return expNoticNo;
    }

    public void setExpNoticNo(String expNoticNo) {
        this.expNoticNo = expNoticNo;
    }

    public String getVendorNo() {
        return vendorNo;
    }

    public void setVendorNo(String vendorNo) {
        this.vendorNo = vendorNo;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public BigDecimal getKckJs() {
        return kckJs;
    }

    public void setKckJs(BigDecimal kckJs) {
        this.kckJs = kckJs;
    }


    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getSalePersonName() {
        return salePersonName;
    }

    public void setSalePersonName(String salePersonName) {
        this.salePersonName = salePersonName;
    }

    public String getSalePerson() {
        return salePerson;
    }

    public void setSalePerson(String salePerson) {
        this.salePerson = salePerson;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getCoNameJc() {
        return coNameJc;
    }

    public void setCoNameJc(String coNameJc) {
        this.coNameJc = coNameJc;
    }

    public String getRefNo() {
        return refNo;
    }

    public void setRefNo(String refNo) {
        this.refNo = refNo;
    }

    public String getRefNo1() {
        return refNo1;
    }

    public void setRefNo1(String refNo1) {
        this.refNo1 = refNo1;
    }

    public String getWareLoc() {
        return wareLoc;
    }

    public void setWareLoc(String wareLoc) {
        this.wareLoc = wareLoc;
    }

    public String getWareLocNo() {
        return wareLocNo;
    }

    public void setWareLocNo(String wareLocNo) {
        this.wareLocNo = wareLocNo;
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

    public void setPdtNo1(String pdtNo) {
        this.pdtNo1 = pdtNo;
    }

    public String getPdtNameC() {
        return pdtNameC;
    }

    public void setPdtNameC(String pdtNameC) {
        this.pdtNameC = pdtNameC;
    }

    public String getPdtNameE() {
        return pdtNameE;
    }

    public void setPdtNameE(String pdtNameE) {
        this.pdtNameE = pdtNameE;
    }

    public String getSpec() {
        return spec;
    }

    public void setSpec(String spec) {
        this.spec = spec;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getUom1() {
        return uom1;
    }

    public void setUom1(String uom1) {
        this.uom1 = uom1;
    }

    public BigDecimal getAmountPs() {
        return amountPs;
    }

    public void setAmountPs(BigDecimal amountPs) {
        this.amountPs = amountPs;
    }

    public BigDecimal getRecQnttyItem() {
        return recQnttyItem;
    }

    public void setRecQnttyItem(BigDecimal recQnttyItem) {
        this.recQnttyItem = recQnttyItem;
    }

    public BigDecimal getRecQnttyPiece() {
        return recQnttyPiece;
    }

    public void setRecQnttyPiece(BigDecimal recQnttyPiece) {
        this.recQnttyPiece = recQnttyPiece;
    }

    public Long getImpOrderSid() {
        return impOrderSid;
    }

    public void setImpOrderSid(Long impOrderSid) {
        this.impOrderSid = impOrderSid;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(String orderNo) {
        this.orderNo = orderNo;
    }

    public Long getImpNoticSid() {
        return impNoticSid;
    }

    public void setImpNoticSid(Long impNoticSid) {
        this.impNoticSid = impNoticSid;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Long getOrderMid() {
        return orderMid;
    }

    public void setOrderMid(Long orderMid) {
        this.orderMid = orderMid;
    }

    public Long getImpNoticMid() {
        return impNoticMid;
    }

    public void setImpNoticMid(Long impNoticMid) {
        this.impNoticMid = impNoticMid;
    }

    public Long getOriginalSid() {
        return originalSid;
    }

    public void setOriginalSid(Long originalSid) {
        this.originalSid = originalSid;
    }

    public Long getOriginalId() {
        return originalId;
    }

    public void setOriginalId(Long originalId) {
        this.originalId = originalId;
    }

    public String getLotNo() {
        return lotNo;
    }

    public void setLotNo(String lotNo) {
        this.lotNo = lotNo;
    }

    public BigDecimal getAtr() {
        return atr;
    }

    public void setAtr(BigDecimal atr) {
        this.atr = atr;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    public BigDecimal getUnitCostNt() {
        return unitCostNt;
    }

    public void setUnitCostNt(BigDecimal unitCostNt) {
        this.unitCostNt = unitCostNt;
    }

    public BigDecimal getAmntRmb() {
        return amntRmb;
    }

    public void setAmntRmb(BigDecimal amntRmb) {
        this.amntRmb = amntRmb;
    }

    public BigDecimal getAmntRmbNt() {
        return amntRmbNt;
    }

    public void setAmntRmbNt(BigDecimal amntRmbNt) {
        this.amntRmbNt = amntRmbNt;
    }

    public BigDecimal getAmntRmbIn() {
        return amntRmbIn;
    }

    public void setAmntRmbIn(BigDecimal amntRmbIn) {
        this.amntRmbIn = amntRmbIn;
    }

    public BigDecimal getAmntRmbNtIn() {
        return amntRmbNtIn;
    }

    public void setAmntRmbNtIn(BigDecimal amntRmbNtIn) {
        this.amntRmbNtIn = amntRmbNtIn;
    }

    public BigDecimal getHsdj() {
        return hsdj;
    }

    public void setHsdj(BigDecimal hsdj) {
        this.hsdj = hsdj;
    }

    public BigDecimal getBhsdj() {
        return bhsdj;
    }

    public void setBhsdj(BigDecimal bhsdj) {
        this.bhsdj = bhsdj;
    }

    public BigDecimal getTransferAmountOut() {
        return transferAmountOut;
    }

    public void setTransferAmountOut(BigDecimal transferAmountOut) {
        this.transferAmountOut = transferAmountOut;
    }
    public BigDecimal getUnitCostF1() {
        return unitCostF1;
    }

    public void setUnitCostF1(BigDecimal unitCostF1) {
        this.unitCostF1 = unitCostF1;
    }

    public BigDecimal getAmountFIn1() {
        return amountFIn1;
    }

    public void setAmountFIn1(BigDecimal amountFIn1) {
        this.amountFIn1 = amountFIn1;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public BigDecimal getSrkSl() {
        return srkSl;
    }

    public void setSrkSl(BigDecimal srkSl) {
        this.srkSl = srkSl;
    }

    public BigDecimal getCkysSl() {
        return ckysSl;
    }

    public void setCkysSl(BigDecimal ckysSl) {
        this.ckysSl = ckysSl;
    }

    public BigDecimal getCkysSl1() {
        return ckysSl1;
    }

    public void setCkysSl1(BigDecimal ckysSl1) {
        this.ckysSl1 = ckysSl1;
    }

    public void setKckSl(BigDecimal kckSl) {
        this.kckSl = kckSl;
    }
    public BigDecimal getKckSl() {
        return kckSl;
    }

    public String getTradetype() {
        return tradetype;
    }

    public void setTradetype(String tradetype) {
        this.tradetype = tradetype;
    }

    public Date getWareDate() {
        return WareDate;
    }

    public void setWareDate(Date WareDate) {
        this.WareDate = WareDate;
    }

    public Long getStockEmpid() {
        return stockEmpid;
    }

    public void setStockEmpid(Long stockEmpid) {
        this.stockEmpid = stockEmpid;
    }
}
