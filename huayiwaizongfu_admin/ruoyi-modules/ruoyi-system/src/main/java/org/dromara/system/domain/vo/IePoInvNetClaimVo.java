package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

public class IePoInvNetClaimVo {
    private Long pkId;
    private Integer flag1;
    private String invNo;
    private String invCode;
    private Date invDate;
    private String salerName;
    private String salerTax;
    private String buyerName;
    private BigDecimal amount;
    private BigDecimal amountTax;
    private int yzzFlag;


    public IePoInvNetClaimVo() {
    }

    @Override
    public String toString() {
        return "IePoInvNetClaimVo{" +
            "pkId=" + pkId +
            ", flag1=" + flag1 +
            ", invNo='" + invNo + '\'' +
            ", invCode='" + invCode + '\'' +
            ", invDate=" + invDate +
            ", salerName='" + salerName + '\'' +
            ", salerTax='" + salerTax + '\'' +
            ", buyerName='" + buyerName + '\'' +
            ", amount=" + amount +
            ", amountTax=" + amountTax +
            ", yzzFlag=" + yzzFlag +
            '}';
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public Integer getFlag1() {
        return flag1;
    }

    public void setFlag1(Integer flag1) {
        this.flag1 = flag1;
    }

    public String getInvNo() {
        return invNo;
    }

    public void setInvNo(String invNo) {
        this.invNo = invNo;
    }

    public String getInvCode() {
        return invCode;
    }

    public void setInvCode(String invCode) {
        this.invCode = invCode;
    }

    public Date getInvDate() {
        return invDate;
    }

    public void setInvDate(Date invDate) {
        this.invDate = invDate;
    }

    public String getSalerName() {
        return salerName;
    }

    public void setSalerName(String salerName) {
        this.salerName = salerName;
    }

    public String getSalerTax() {
        return salerTax;
    }

    public void setSalerTax(String salerTax) {
        this.salerTax = salerTax;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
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

    public int getYzzFlag() {
        return yzzFlag;
    }

    public void setYzzFlag(int yzzFlag) {
        this.yzzFlag = yzzFlag;
    }
}
