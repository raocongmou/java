package com.project.ftcsp.dec.server.model.json;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:34
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonDecListBean {
    private String entryId;
    private String gNo;
    private String ciqCurr;
    private String ciqCurrName;
    private String ciqDestCode;
    private String ciqDestCodeName;
    private String ciqOriginCountry;
    private String ciqQty;
    private String ciqQtyMeasUnit;
    private String ciqQtyMeasUnitName;
    private String codeTs;
    private String codeTsName;
    private String contrItem;
    private String createUser;
    private String cusCiqNo;
    private String cusOriginCountry;
    private String cusOriginCountryName;
    private String declPrice;
    private String declTotal;
    private String destinationCountry;
    private String destinationCountryName;
    private String districtCode;
    private String districtCodeName;
    private String dutyMode;
    private String dutyModeName;
    private String gModel;
    private String gName;
    private String gQty;
    private String gUnit;
    private String gUnitName;
    private String goodsAttr;
    private String goodsAttrName;
    private String goodsLegalInspectionMark;
    private String goodsTotalVal;
    private String hsCodeDesc;
    private String indbTime;
    private String purpose;
    private String purposeName;
    private String qty1;
    private String qty2;
    private String stdWeightUnitCode;
    private String tradeCurr;
    private String tradeCurrName;
    private String unit1;
    private String unit1Name;
    private String unit2;
    private String unit2Name;
    private String updateTime;
    private String updateUser;

    public JsonDecListBean() {
    }

    @Override
    public String toString() {
        return "JsonDecListBean{" +
                "entryId='" + entryId + '\'' +
                ", gNo='" + gNo + '\'' +
                ", ciqCurr='" + ciqCurr + '\'' +
                ", ciqCurrName='" + ciqCurrName + '\'' +
                ", ciqDestCode='" + ciqDestCode + '\'' +
                ", ciqDestCodeName='" + ciqDestCodeName + '\'' +
                ", ciqOriginCountry='" + ciqOriginCountry + '\'' +
                ", ciqQty='" + ciqQty + '\'' +
                ", ciqQtyMeasUnit='" + ciqQtyMeasUnit + '\'' +
                ", ciqQtyMeasUnitName='" + ciqQtyMeasUnitName + '\'' +
                ", codeTs='" + codeTs + '\'' +
                ", codeTsName='" + codeTsName + '\'' +
                ", contrItem='" + contrItem + '\'' +
                ", createUser='" + createUser + '\'' +
                ", cusCiqNo='" + cusCiqNo + '\'' +
                ", cusOriginCountry='" + cusOriginCountry + '\'' +
                ", cusOriginCountryName='" + cusOriginCountryName + '\'' +
                ", declPrice='" + declPrice + '\'' +
                ", declTotal='" + declTotal + '\'' +
                ", destinationCountry='" + destinationCountry + '\'' +
                ", destinationCountryName='" + destinationCountryName + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", districtCodeName='" + districtCodeName + '\'' +
                ", dutyMode='" + dutyMode + '\'' +
                ", dutyModeName='" + dutyModeName + '\'' +
                ", gModel='" + gModel + '\'' +
                ", gName='" + gName + '\'' +
                ", gQty='" + gQty + '\'' +
                ", gUnit='" + gUnit + '\'' +
                ", gUnitName='" + gUnitName + '\'' +
                ", goodsAttr='" + goodsAttr + '\'' +
                ", goodsAttrName='" + goodsAttrName + '\'' +
                ", goodsLegalInspectionMark='" + goodsLegalInspectionMark + '\'' +
                ", goodsTotalVal='" + goodsTotalVal + '\'' +
                ", hsCodeDesc='" + hsCodeDesc + '\'' +
                ", indbTime='" + indbTime + '\'' +
                ", purpose='" + purpose + '\'' +
                ", purposeName='" + purposeName + '\'' +
                ", qty1='" + qty1 + '\'' +
                ", qty2='" + qty2 + '\'' +
                ", stdWeightUnitCode='" + stdWeightUnitCode + '\'' +
                ", tradeCurr='" + tradeCurr + '\'' +
                ", tradeCurrName='" + tradeCurrName + '\'' +
                ", unit1='" + unit1 + '\'' +
                ", unit1Name='" + unit1Name + '\'' +
                ", unit2='" + unit2 + '\'' +
                ", unit2Name='" + unit2Name + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", updateUser='" + updateUser + '\'' +
                '}';
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getgNo() {
        return gNo == null ? "0" : gNo;
    }

    public void setgNo(String gNo) {
        this.gNo = gNo;
    }

    public String getCiqCurr() {
        return ciqCurr;
    }

    public void setCiqCurr(String ciqCurr) {
        this.ciqCurr = ciqCurr;
    }

    public String getCiqCurrName() {
        return ciqCurrName;
    }

    public void setCiqCurrName(String ciqCurrName) {
        this.ciqCurrName = ciqCurrName;
    }

    public String getCiqDestCode() {
        return ciqDestCode;
    }

    public void setCiqDestCode(String ciqDestCode) {
        this.ciqDestCode = ciqDestCode;
    }

    public String getCiqDestCodeName() {
        return ciqDestCodeName;
    }

    public void setCiqDestCodeName(String ciqDestCodeName) {
        this.ciqDestCodeName = ciqDestCodeName;
    }

    public String getCiqOriginCountry() {
        return ciqOriginCountry;
    }

    public void setCiqOriginCountry(String ciqOriginCountry) {
        this.ciqOriginCountry = ciqOriginCountry;
    }

    public String getCiqQty() {
        return ciqQty;
    }

    public void setCiqQty(String ciqQty) {
        this.ciqQty = ciqQty;
    }

    public String getCiqQtyMeasUnit() {
        return ciqQtyMeasUnit;
    }

    public void setCiqQtyMeasUnit(String ciqQtyMeasUnit) {
        this.ciqQtyMeasUnit = ciqQtyMeasUnit;
    }

    public String getCiqQtyMeasUnitName() {
        return ciqQtyMeasUnitName;
    }

    public void setCiqQtyMeasUnitName(String ciqQtyMeasUnitName) {
        this.ciqQtyMeasUnitName = ciqQtyMeasUnitName;
    }

    public String getCodeTs() {
        return codeTs;
    }

    public void setCodeTs(String codeTs) {
        this.codeTs = codeTs;
    }

    public String getCodeTsName() {
        return codeTsName;
    }

    public void setCodeTsName(String codeTsName) {
        this.codeTsName = codeTsName;
    }

    public String getContrItem() {
        return contrItem;
    }

    public void setContrItem(String contrItem) {
        this.contrItem = contrItem;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getCusCiqNo() {
        return cusCiqNo;
    }

    public void setCusCiqNo(String cusCiqNo) {
        this.cusCiqNo = cusCiqNo;
    }

    public String getCusOriginCountry() {
        return cusOriginCountry;
    }

    public void setCusOriginCountry(String cusOriginCountry) {
        this.cusOriginCountry = cusOriginCountry;
    }

    public String getCusOriginCountryName() {
        return cusOriginCountryName;
    }

    public void setCusOriginCountryName(String cusOriginCountryName) {
        this.cusOriginCountryName = cusOriginCountryName;
    }

    public String getDeclPrice() {
        return declPrice;
    }

    public void setDeclPrice(String declPrice) {
        this.declPrice = declPrice;
    }

    public String getDeclTotal() {
        return declTotal;
    }

    public void setDeclTotal(String declTotal) {
        this.declTotal = declTotal;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public void setDestinationCountry(String destinationCountry) {
        this.destinationCountry = destinationCountry;
    }

    public String getDestinationCountryName() {
        return destinationCountryName;
    }

    public void setDestinationCountryName(String destinationCountryName) {
        this.destinationCountryName = destinationCountryName;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public String getDistrictCodeName() {
        return districtCodeName;
    }

    public void setDistrictCodeName(String districtCodeName) {
        this.districtCodeName = districtCodeName;
    }

    public String getDutyMode() {
        return dutyMode;
    }

    public void setDutyMode(String dutyMode) {
        this.dutyMode = dutyMode;
    }

    public String getDutyModeName() {
        return dutyModeName;
    }

    public void setDutyModeName(String dutyModeName) {
        this.dutyModeName = dutyModeName;
    }

    public String getgModel() {
        return gModel;
    }

    public void setgModel(String gModel) {
        this.gModel = gModel;
    }

    public String getgName() {
        return gName;
    }

    public void setgName(String gName) {
        this.gName = gName;
    }

    public String getgQty() {
        return gQty;
    }

    public void setgQty(String gQty) {
        this.gQty = gQty;
    }

    public String getgUnit() {
        return gUnit;
    }

    public void setgUnit(String gUnit) {
        this.gUnit = gUnit;
    }

    public String getgUnitName() {
        return gUnitName;
    }

    public void setgUnitName(String gUnitName) {
        this.gUnitName = gUnitName;
    }

    public String getGoodsAttr() {
        return goodsAttr;
    }

    public void setGoodsAttr(String goodsAttr) {
        this.goodsAttr = goodsAttr;
    }

    public String getGoodsAttrName() {
        return goodsAttrName;
    }

    public void setGoodsAttrName(String goodsAttrName) {
        this.goodsAttrName = goodsAttrName;
    }

    public String getGoodsLegalInspectionMark() {
        return goodsLegalInspectionMark;
    }

    public void setGoodsLegalInspectionMark(String goodsLegalInspectionMark) {
        this.goodsLegalInspectionMark = goodsLegalInspectionMark;
    }

    public String getGoodsTotalVal() {
        return goodsTotalVal;
    }

    public void setGoodsTotalVal(String goodsTotalVal) {
        this.goodsTotalVal = goodsTotalVal;
    }

    public String getHsCodeDesc() {
        return hsCodeDesc;
    }

    public void setHsCodeDesc(String hsCodeDesc) {
        this.hsCodeDesc = hsCodeDesc;
    }

    public String getIndbTime() {
        return indbTime;
    }

    public void setIndbTime(String indbTime) {
        this.indbTime = indbTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getPurposeName() {
        return purposeName;
    }

    public void setPurposeName(String purposeName) {
        this.purposeName = purposeName;
    }

    public String getQty1() {
        return qty1;
    }

    public void setQty1(String qty1) {
        this.qty1 = qty1;
    }

    public String getQty2() {
        return qty2;
    }

    public void setQty2(String qty2) {
        this.qty2 = qty2;
    }

    public String getStdWeightUnitCode() {
        return stdWeightUnitCode;
    }

    public void setStdWeightUnitCode(String stdWeightUnitCode) {
        this.stdWeightUnitCode = stdWeightUnitCode;
    }

    public String getTradeCurr() {
        return tradeCurr;
    }

    public void setTradeCurr(String tradeCurr) {
        this.tradeCurr = tradeCurr;
    }

    public String getTradeCurrName() {
        return tradeCurrName;
    }

    public void setTradeCurrName(String tradeCurrName) {
        this.tradeCurrName = tradeCurrName;
    }

    public String getUnit1() {
        return unit1;
    }

    public void setUnit1(String unit1) {
        this.unit1 = unit1;
    }

    public String getUnit1Name() {
        return unit1Name;
    }

    public void setUnit1Name(String unit1Name) {
        this.unit1Name = unit1Name;
    }

    public String getUnit2() {
        return unit2;
    }

    public void setUnit2(String unit2) {
        this.unit2 = unit2;
    }

    public String getUnit2Name() {
        return unit2Name;
    }

    public void setUnit2Name(String unit2Name) {
        this.unit2Name = unit2Name;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(String updateUser) {
        this.updateUser = updateUser;
    }
}
