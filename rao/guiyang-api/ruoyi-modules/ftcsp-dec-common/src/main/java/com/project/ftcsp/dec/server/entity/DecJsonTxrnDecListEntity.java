package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 12:44
 * @Description: 退税数据、明细
 * @Version 1.0
 ***/
@TableName("dec_list_ts_data")

public class DecJsonTxrnDecListEntity {

    @TableField("seqNo")
    private String seqNo;
    @TableField("entryId")
    private String entryId;
    @TableField("gno")
    private Integer gno;
    @TableField("gName")
    private String gName;
    @TableField("gModel")
    private String gModel;
    @TableField("declPrice")
    private BigDecimal declPrice;
    @TableField("usdPrice")
    private BigDecimal usdPrice;
    @TableField("rmbPrice")
    private BigDecimal rmbPrice;
    @TableField("declTotal")
    private BigDecimal declTotal;
    @TableField("gQty")
    private BigDecimal gQty;
    @TableField("gUnit")
    private String gUnit;
    @TableField("qty1")
    private BigDecimal qty1;
    @TableField("unit1")
    private String unit1;
    @TableField("qty2")
    private BigDecimal qty2;
    @TableField("unit2")
    private String unit2;
    @TableField("tradeCurr")
    private String tradeCurr;
    @TableField("originCountry")
    private String originCountry;
    @TableField("codeS")
    private String codeS;
    @TableField("codeT")
    private String codeT;
    @TableField("modNum")
    private String modNum;

    public DecJsonTxrnDecListEntity() {

    }

    @Override
    public String toString() {
        return "DecJsonTxrnDecListEntity{" +
                "seqNo='" + seqNo + '\'' +
                ", entryId='" + entryId + '\'' +
                ", gno=" + gno +
                ", gName='" + gName + '\'' +
                ", gModel='" + gModel + '\'' +
                ", declPrice=" + declPrice +
                ", usdPrice=" + usdPrice +
                ", rmbPrice=" + rmbPrice +
                ", declTotal=" + declTotal +
                ", gQty=" + gQty +
                ", gUnit='" + gUnit + '\'' +
                ", qty1=" + qty1 +
                ", unit1='" + unit1 + '\'' +
                ", qty2=" + qty2 +
                ", unit2='" + unit2 + '\'' +
                ", tradeCurr='" + tradeCurr + '\'' +
                ", originCountry='" + originCountry + '\'' +
                ", codeS='" + codeS + '\'' +
                ", codeT='" + codeT + '\'' +
                ", modNum='" + modNum + '\'' +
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

    public Integer getGno() {
        return gno;
    }

    public void setGno(Integer gno) {
        this.gno = gno;
    }

    public String getgName() {
        return gName;
    }

    public void setgName(String gName) {
        this.gName = gName;
    }

    public String getgModel() {
        return gModel;
    }

    public void setgModel(String gModel) {
        this.gModel = gModel;
    }

    public BigDecimal getDeclPrice() {
        return declPrice;
    }

    public void setDeclPrice(BigDecimal declPrice) {
        this.declPrice = declPrice;
    }

    public BigDecimal getUsdPrice() {
        return usdPrice;
    }

    public void setUsdPrice(BigDecimal usdPrice) {
        this.usdPrice = usdPrice;
    }

    public BigDecimal getRmbPrice() {
        return rmbPrice;
    }

    public void setRmbPrice(BigDecimal rmbPrice) {
        this.rmbPrice = rmbPrice;
    }

    public BigDecimal getDeclTotal() {
        return declTotal;
    }

    public void setDeclTotal(BigDecimal declTotal) {
        this.declTotal = declTotal;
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

    public String getUnit1() {
        return unit1;
    }

    public void setUnit1(String unit1) {
        this.unit1 = unit1;
    }

    public BigDecimal getQty2() {
        return qty2;
    }

    public void setQty2(BigDecimal qty2) {
        this.qty2 = qty2;
    }

    public String getUnit2() {
        return unit2;
    }

    public void setUnit2(String unit2) {
        this.unit2 = unit2;
    }

    public String getTradeCurr() {
        return tradeCurr;
    }

    public void setTradeCurr(String tradeCurr) {
        this.tradeCurr = tradeCurr;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public String getCodeS() {
        return codeS;
    }

    public void setCodeS(String codeS) {
        this.codeS = codeS;
    }

    public String getCodeT() {
        return codeT;
    }

    public void setCodeT(String codeT) {
        this.codeT = codeT;
    }

    public String getModNum() {
        return modNum;
    }

    public void setModNum(String modNum) {
        this.modNum = modNum;
    }
}
