package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;

/**
 * @author x
 * @since 2021-05-12
 */
@TableName("dec_list")
public class DecListEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("entryId")
    private String entryId;

    @TableField("seqNo")
    private String seqNo;

    @TableField("gNo")
    private Integer gNo;

    @TableField("gName")
    private String gName;

    @TableField("gModel")
    private String gModel;

    @TableField("gQty")
    private Double gQty;

    @TableField("gUnit")
    private String gUnit;

    /**
     * 商品编号
     */
    @TableField("codeTs")
    private String codeTs;

    /**
     * 第一法定数量
     */
    @TableField("firstQty")
    private Double firstQty;

    /**
     * 第一计量单位（法定单位）
     */
    @TableField("firstUnit")
    private String firstUnit;

    /**
     * 第二法定数量
     */
    @TableField("secondQty")
    private Double secondQty;

    /**
     * 第二法定单位
     */
    @TableField("secondUnit")
    private String secondUnit;

    /**
     * 成交币制
     */
    @TableField("tradeCurr")
    private String tradeCurr;

    /**
     * 工缴费
     */
    @TableField("workUsd")
    private Double workUsd;

    /**
     * 美元离岸价
     */
    @TableField("usdPrice")
    private Double usdPrice;
    /**
     * 申报单价
     */
    @TableField("declPrice")
    private Double declPrice;

    /**
     * 申报总价
     */
    @TableField("declTotal")
    private Double declTotal;

    /**
     * 对于出口报关单，表体的originalCountry需要填目的国，destinationCountry填的是原产国。
     * 对于进口报关单，表体的originalCountry需要填原产国，destinationCountry填的是目的国。
     */
    @TableField("originCountry")
    private String originCountry;

    /**
     * 最终目的国（地区）
     */
    @TableField("destinationCountry")
    private String destinationCountry;

    /**
     * 征免方式
     */
    @TableField("dutyMode")
    private String dutyMode;

    /**
     * 归类标志
     */
    @TableField("classMark")
    private String classMark;

    @TableField("contrItem")
    private String contrItem;

    /**
     * 货号
     */
    @TableField("exgNo")
    private String exgNo;

    /**
     * 版本号
     */
    @TableField("exgVersion")
    private String exgVersion;

    /**
     * 申报计量单位与法定单位比例因子
     */
    private Double factor;

    /**
     * 用途/生产厂家
     */
    @TableField("useTo")
    private String useTo;

    /**
     * 检验检疫编码
     */
    @TableField("ciqCode")
    private String ciqCode;

    /**
     * 商品英文名称
     */
    @TableField("declGoodsEname")
    private String declGoodsEname;

    /**
     * 原产地区代码
     */
    @TableField("origPlaceCode")
    private String origPlaceCode;

    /**
     * 用途代码
     */
    private String purpose;

    /**
     * 产品有效期
     */
    @TableField("prodValidDt")
    private String prodValidDt;

    /**
     * 产品保质期【质量保障的月数或天数】
     */
    @TableField("prodQgp")
    private String prodQgp;

    /**
     * 货物属性代码【声明本项货物的相关属性】
     */
    @TableField("goodsAttr")
    private String goodsAttr;

    /**
     * 成份/原料/组份【本项货物含有的成份或者货物原料,或化学品组份】
     */
    private String stuff;

    /**
     * UN编码【危险品货物对应的《危险化学品目录》中的UN编码】
     */
    @TableField("unCode")
    private String unCode;

    /**
     * 目的地代码
     */
    @TableField("destCode")
    private String destCode;

    /**
     * 境内目的地/境内货源地(进口指境内目的地，出口指境内货源地)
     */
    @TableField("districtCode")
    private String districtCode;

    @TableField("ciqName")
    private String ciqName;

    /**
     * 生产单位注册号(出口独有)
     */
    @TableField("mnufctrRegno")
    private String mnufctrRegno;

    /**
     * 生产单位名称（出口独有）
     */
    @TableField("mnufctrRegName")
    private String mnufctrRegName;

    /**
     * 非危险化学品
     */
    @TableField("noDangFlag")
    private String noDangFlag;

    /**
     * 危险品名称【危险品货物对应的《危险化学品目录》中的名称】
     */
    @TableField("dangName")
    private String dangName;

    /**
     * 危包类别
     */
    @TableField("dangPackType")
    private String dangPackType;

    /**
     * 危包规格
     */
    @TableField("dangPackSpec")
    private String dangPackSpec;

    /**
     * 境外生产企业名称
     */
    @TableField("engManEntCnm")
    private String engManEntCnm;


    public DecListEntity() {
    }

    @Override
    public String toString() {
        return "DecListEntity{" +
                "entryId='" + entryId + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", gNo=" + gNo +
                ", gName='" + gName + '\'' +
                ", gModel='" + gModel + '\'' +
                ", gQty=" + gQty +
                ", gUnit='" + gUnit + '\'' +
                ", codeTs='" + codeTs + '\'' +
                ", firstQty=" + firstQty +
                ", firstUnit='" + firstUnit + '\'' +
                ", secondQty=" + secondQty +
                ", secondUnit='" + secondUnit + '\'' +
                ", tradeCurr='" + tradeCurr + '\'' +
                ", workUsd=" + workUsd +
                ", usdPrice=" + usdPrice +
                ", declPrice=" + declPrice +
                ", declTotal=" + declTotal +
                ", originCountry='" + originCountry + '\'' +
                ", destinationCountry='" + destinationCountry + '\'' +
                ", dutyMode='" + dutyMode + '\'' +
                ", classMark='" + classMark + '\'' +
                ", contrItem='" + contrItem + '\'' +
                ", exgNo='" + exgNo + '\'' +
                ", exgVersion=" + exgVersion +
                ", factor=" + factor +
                ", useTo='" + useTo + '\'' +
                ", ciqCode='" + ciqCode + '\'' +
                ", declGoodsEname='" + declGoodsEname + '\'' +
                ", origPlaceCode='" + origPlaceCode + '\'' +
                ", purpose='" + purpose + '\'' +
                ", prodValidDt='" + prodValidDt + '\'' +
                ", prodQgp='" + prodQgp + '\'' +
                ", goodsAttr='" + goodsAttr + '\'' +
                ", stuff='" + stuff + '\'' +
                ", unCode='" + unCode + '\'' +
                ", destCode='" + destCode + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", ciqName='" + ciqName + '\'' +
                ", mnufctrRegno='" + mnufctrRegno + '\'' +
                ", mnufctrRegName='" + mnufctrRegName + '\'' +
                ", noDangFlag='" + noDangFlag + '\'' +
                ", dangName='" + dangName + '\'' +
                ", dangPackType='" + dangPackType + '\'' +
                ", dangPackSpec='" + dangPackSpec + '\'' +
                ", engManEntCnm='" + engManEntCnm + '\'' +
                '}';
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public Integer getgNo() {
        return gNo;
    }

    public void setgNo(Integer gNo) {
        this.gNo = gNo;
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

    public Double getgQty() {
        return gQty;
    }

    public void setgQty(Double gQty) {
        this.gQty = gQty;
    }

    public String getgUnit() {
        return gUnit;
    }

    public void setgUnit(String gUnit) {
        this.gUnit = gUnit;
    }

    public String getCodeTs() {
        return codeTs;
    }

    public void setCodeTs(String codeTs) {
        this.codeTs = codeTs;
    }

    public Double getFirstQty() {
        return firstQty;
    }

    public void setFirstQty(Double firstQty) {
        this.firstQty = firstQty;
    }

    public String getFirstUnit() {
        return firstUnit;
    }

    public void setFirstUnit(String firstUnit) {
        this.firstUnit = firstUnit;
    }

    public Double getSecondQty() {
        return secondQty;
    }

    public void setSecondQty(Double secondQty) {
        this.secondQty = secondQty;
    }

    public String getSecondUnit() {
        return secondUnit;
    }

    public void setSecondUnit(String secondUnit) {
        this.secondUnit = secondUnit;
    }

    public String getTradeCurr() {
        return tradeCurr;
    }

    public void setTradeCurr(String tradeCurr) {
        this.tradeCurr = tradeCurr;
    }

    public Double getWorkUsd() {
        return workUsd;
    }

    public void setWorkUsd(Double workUsd) {
        this.workUsd = workUsd;
    }

    public Double getUsdPrice() {
        return usdPrice;
    }

    public void setUsdPrice(Double usdPrice) {
        this.usdPrice = usdPrice;
    }

    public Double getDeclPrice() {
        return declPrice;
    }

    public void setDeclPrice(Double declPrice) {
        this.declPrice = declPrice;
    }

    public Double getDeclTotal() {
        return declTotal;
    }

    public void setDeclTotal(Double declTotal) {
        this.declTotal = declTotal;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public String getDutyMode() {
        return dutyMode;
    }

    public void setDutyMode(String dutyMode) {
        this.dutyMode = dutyMode;
    }

    public String getClassMark() {
        return classMark;
    }

    public void setClassMark(String classMark) {
        this.classMark = classMark;
    }

    public String getContrItem() {
        return contrItem;
    }

    public void setContrItem(String contrItem) {
        this.contrItem = contrItem;
    }

    public String getExgNo() {
        return exgNo;
    }

    public void setExgNo(String exgNo) {
        this.exgNo = exgNo;
    }

    public String getExgVersion() {
        return exgVersion;
    }

    public void setExgVersion(String exgVersion) {
        this.exgVersion = exgVersion;
    }

    public Double getFactor() {
        return factor;
    }

    public void setFactor(Double factor) {
        this.factor = factor;
    }

    public String getUseTo() {
        return useTo;
    }

    public void setUseTo(String useTo) {
        this.useTo = useTo;
    }

    public String getCiqCode() {
        return ciqCode;
    }

    public void setCiqCode(String ciqCode) {
        this.ciqCode = ciqCode;
    }

    public String getDeclGoodsEname() {
        return declGoodsEname;
    }

    public void setDeclGoodsEname(String declGoodsEname) {
        this.declGoodsEname = declGoodsEname;
    }

    public String getOrigPlaceCode() {
        return origPlaceCode;
    }

    public void setOrigPlaceCode(String origPlaceCode) {
        this.origPlaceCode = origPlaceCode;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getProdValidDt() {
        return prodValidDt;
    }

    public void setProdValidDt(String prodValidDt) {
        this.prodValidDt = prodValidDt;
    }

    public String getProdQgp() {
        return prodQgp;
    }

    public void setProdQgp(String prodQgp) {
        this.prodQgp = prodQgp;
    }

    public String getGoodsAttr() {
        return goodsAttr;
    }

    public void setGoodsAttr(String goodsAttr) {
        this.goodsAttr = goodsAttr;
    }

    public String getStuff() {
        return stuff;
    }

    public void setStuff(String stuff) {
        this.stuff = stuff;
    }

    public String getUnCode() {
        return unCode;
    }

    public void setUnCode(String unCode) {
        this.unCode = unCode;
    }

    public String getDestCode() {
        return destCode;
    }

    public void setDestCode(String destCode) {
        this.destCode = destCode;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public String getCiqName() {
        return ciqName;
    }

    public void setCiqName(String ciqName) {
        this.ciqName = ciqName;
    }

    public String getMnufctrRegno() {
        return mnufctrRegno;
    }

    public void setMnufctrRegno(String mnufctrRegno) {
        this.mnufctrRegno = mnufctrRegno;
    }

    public String getMnufctrRegName() {
        return mnufctrRegName;
    }

    public void setMnufctrRegName(String mnufctrRegName) {
        this.mnufctrRegName = mnufctrRegName;
    }

    public String getNoDangFlag() {
        return noDangFlag;
    }

    public void setNoDangFlag(String noDangFlag) {
        this.noDangFlag = noDangFlag;
    }

    public String getDangName() {
        return dangName;
    }

    public void setDangName(String dangName) {
        this.dangName = dangName;
    }

    public String getDangPackType() {
        return dangPackType;
    }

    public void setDangPackType(String dangPackType) {
        this.dangPackType = dangPackType;
    }

    public String getDangPackSpec() {
        return dangPackSpec;
    }

    public void setDangPackSpec(String dangPackSpec) {
        this.dangPackSpec = dangPackSpec;
    }

    public String getEngManEntCnm() {
        return engManEntCnm;
    }

    public void setEngManEntCnm(String engManEntCnm) {
        this.engManEntCnm = engManEntCnm;
    }
}
