package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 11:35
 * @Description: 美元离岸价，实际上也是退税数来来的。
 * @Version 1.0
 ***/
@TableName("dec_usd_json")
public class DecJsonFtTxrnDecEntity {

    @TableField("seqNo")
    private String seqNo;
    @TableField("entryId")
    private String entryId;
    @TableField("gNo")
    private Integer gNo;
    @TableField("ieDate")
    private Date ieDate;
    @TableField("usdPrice")
    private BigDecimal usdPrice;
    @TableField("modifyDate")
    private Date modifyDate;


    public DecJsonFtTxrnDecEntity() {
    }

    @Override
    public String toString() {
        return "DecJsonFtTxrnDecEntity{" +
                "seqNo='" + seqNo + '\'' +
                ", entryId='" + entryId + '\'' +
                ", gNo=" + gNo +
                ", ieDate=" + ieDate +
                ", usdPrice=" + usdPrice +
                ", modifyDate=" + modifyDate +
                '}';
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Integer getgNo() {
        return gNo;
    }

    public void setgNo(Integer gNo) {
        this.gNo = gNo;
    }

    public Date getIeDate() {
        return ieDate;
    }

    public void setIeDate(Date ieDate) {
        this.ieDate = ieDate;
    }

    public BigDecimal getUsdPrice() {
        return usdPrice;
    }

    public void setUsdPrice(BigDecimal usdPrice) {
        this.usdPrice = usdPrice;
    }

    public Date getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(Date modifyDate) {
        this.modifyDate = modifyDate;
    }
}
