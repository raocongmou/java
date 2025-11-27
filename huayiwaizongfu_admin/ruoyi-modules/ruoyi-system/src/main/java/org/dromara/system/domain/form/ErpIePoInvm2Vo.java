package org.dromara.system.domain.form;

import java.math.BigDecimal;

public class ErpIePoInvm2Vo {
    private String invoiceNo;
    private Integer dzFlag;
    private Integer serverFlag;
    private String confirmNo;
    private String consignName;
    private String consignId;
    private Long invMid;
    private String pdtName;
    private String pdtCodeC;
    private BigDecimal atr;
    private BigDecimal dtra;
    private BigDecimal noteQuantity;
    private String noteUom;
    private BigDecimal jsAmount;
    private BigDecimal seAmount;
    private BigDecimal noteAmount;
    private BigDecimal appQuantity;
    private String appUom;
    private String poNo;

    public ErpIePoInvm2Vo() {
    }

    @Override
    public String toString() {
        return "ErpIePoInvm2Vo{" +
            "invoiceNo='" + invoiceNo + '\'' +
            ", dzFlag=" + dzFlag +
            ", serverFlag=" + serverFlag +
            ", confirmNo='" + confirmNo + '\'' +
            ", consignId='" + consignId + '\'' +
            ", invMid=" + invMid +
            ", pdtName='" + pdtName + '\'' +
            ", pdtCodeC='" + pdtCodeC + '\'' +
            ", atr=" + atr +
            ", dtra=" + dtra +
            ", noteQuantity=" + noteQuantity +
            ", noteUom='" + noteUom + '\'' +
            ", jsAmount=" + jsAmount +
            ", seAmount=" + seAmount +
            ", noteAmount=" + noteAmount +
            ", appQuantity=" + appQuantity +
            ", appUom='" + appUom + '\'' +
            ", poNo='" + poNo + '\'' +
            '}';
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Integer getDzFlag() {
        return dzFlag;
    }

    public void setDzFlag(Integer dzFlag) {
        this.dzFlag = dzFlag;
    }

    public Integer getServerFlag() {
        return serverFlag;
    }

    public void setServerFlag(Integer serverFlag) {
        this.serverFlag = serverFlag;
    }

    public String getConfirmNo() {
        return confirmNo;
    }

    public void setConfirmNo(String confirmNo) {
        this.confirmNo = confirmNo;
    }

    public String getConsignId() {
        return consignId;
    }

    public void setConsignId(String consignId) {
        this.consignId = consignId;
    }

    public Long getInvMid() {
        return invMid;
    }

    public void setInvMid(Long invMid) {
        this.invMid = invMid;
    }

    public String getPdtName() {
        return pdtName;
    }

    public void setPdtName(String pdtName) {
        this.pdtName = pdtName;
    }

    public String getPdtCodeC() {
        return pdtCodeC;
    }

    public void setPdtCodeC(String pdtCodeC) {
        this.pdtCodeC = pdtCodeC;
    }

    public BigDecimal getAtr() {
        return atr;
    }

    public void setAtr(BigDecimal atr) {
        this.atr = atr;
    }

    public BigDecimal getDtra() {
        return dtra;
    }

    public void setDtra(BigDecimal dtra) {
        this.dtra = dtra;
    }

    public BigDecimal getNoteQuantity() {
        return noteQuantity;
    }

    public void setNoteQuantity(BigDecimal noteQuantity) {
        this.noteQuantity = noteQuantity;
    }

    public String getNoteUom() {
        return noteUom;
    }

    public void setNoteUom(String noteUom) {
        this.noteUom = noteUom;
    }

    public BigDecimal getJsAmount() {
        return jsAmount;
    }

    public String getConsignName() {
        return consignName;
    }

    public void setConsignName(String consignName) {
        this.consignName = consignName;
    }

    public void setJsAmount(BigDecimal jsAmount) {
        this.jsAmount = jsAmount;
    }

    public BigDecimal getSeAmount() {
        return seAmount;
    }

    public void setSeAmount(BigDecimal seAmount) {
        this.seAmount = seAmount;
    }

    public BigDecimal getNoteAmount() {
        return noteAmount;
    }

    public void setNoteAmount(BigDecimal noteAmount) {
        this.noteAmount = noteAmount;
    }

    public BigDecimal getAppQuantity() {
        return appQuantity;
    }

    public void setAppQuantity(BigDecimal appQuantity) {
        this.appQuantity = appQuantity;
    }

    public String getAppUom() {
        return appUom;
    }

    public void setAppUom(String appUom) {
        this.appUom = appUom;
    }

    public String getPoNo() {
        return poNo;
    }

    public void setPoNo(String poNo) {
        this.poNo = poNo;
    }
}
