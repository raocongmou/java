package com.project.etp.hongye.vo.qo.list;

import com.project.etp.hongye.vo.qo.BaseListQo;

import java.math.BigDecimal;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/25 15:09
 * @Description: TODO
 * @Version 1.0
 ***/
public class EpAccountListQo extends BaseListQo {
    private String userNo;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private String createDate;

    public EpAccountListQo() {
    }

    @Override
    public String toString() {
        return "EpAccountListQo{" +
                "userNo='" + userNo + '\'' +
                ", minAmount=" + minAmount +
                ", maxAmount=" + maxAmount +
                ", createDate='" + createDate + '\'' +
                '}';
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }
}
