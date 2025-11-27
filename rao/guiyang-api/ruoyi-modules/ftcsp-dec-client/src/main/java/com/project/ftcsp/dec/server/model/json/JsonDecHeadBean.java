package com.project.ftcsp.dec.server.model.json;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 14:32
 * @Description: TODO
 * @Version 1.0
 ***/
public class JsonDecHeadBean {
    private String entryId;
    private String agentCode;
    private String agentName;
    private String agentScc;
    private String arrivPortCode;
    private String arrivPortCodeName;
    private String attaDocuCdstr;
    private String billNo;
    private String chktstFlag;
    private String ciqDecStatus;
    private String ciqDecStatusName;
    private String ciqDespCtryCode;
    private String ciqDespCtryCodeName;
    private String ciqDestCode;
    private String ciqEntyPortCode;
    private String ciqEntyPortCodeName;
    private String ciqIEFlag;
    private String ciqIsudMark;
    private String ciqTradeCountryCode;
    private String ciqTradeCountryCodeName;
    private String ciqTrafMode;
    private String ciqTrafModeName;
    private String ciqVoyageNo;
    private String coOwner;
    private String coOwnerName;
    private String consigneeCname;
    private String consignorEname;
    private String contaCount;
    private String contrNo;
    private String contractNo;
    private String createUser;
    private String cusCiqNo;
    private String cusDecStatus;
    private String cusDecStatusName;
    private String cusIEFlag;
    private String cusRemark;
    private String cusTradeCountry;
    private String cusTradeCountryName;
    private String cusTradeNationCode;
    private String cusTradeNationCodeName;
    private String cusTrafMode;
    private String cusTrafModeName;
    private String cusVoyageNo;
    private String customMaster;
    private String customMasterName;
    private String cutMode;
    private String cutModeName;
    private String dDate;
    private String dataSrcCode;
    private String dataSrcModeCode;
    private String dataSrcUnitCode;
    private String dclTrnRelFlag;
    private String dclrNo;
    private String declCode;
    private String declCodeName;
    private String declDate;
    private String declRegName;
    private String declRegNo;
    private String deliveryOrder;
    private String despPortCode;
    private String despPortCodeName;
    private String distinatePort;
    private String distinatePortName;
    private String districtCode;
    private String ediId;
    private String ediRemark;
    private String ediRemark2;
    private String entryType;
    private String entryTypeName;
    private String extendField;
    private String gdsArvlDate;
    private String goodsPlace;
    private String grossWt;
    private String iEDate;
    private String iEPort;
    private String iEPortName;
    private String indbTime;
    private String inputErName;
    private String inputEtpsCode;
    private String inputEtpsName;
    private String isCopPromise;
    private String isudMark;
    private String manualNo;
    private String markNo;
    private String netWt;
    private String noteS;
    private String otherCurr;
    private String otherCurrName;
    private String otherMark;
    private String otherMarkName;
    private String otherRate;
    private String ownerCode;
    private String ownerName;
    private String ownerScc;
    private String packNo;
    private String portStopCode;
    private String portStopCodeName;
    private String preEntryId;
    private String promiseItems;
    private String rcvgdTradeCode;
    private String rcvgdTradeScc;
    private String spDecSeqNo;
    private String specDeclFlag;
    private String specPassFlag;
    private String speclInspQuraRe;
    private String supvModeCdde;
    private String supvModeCddeName;
    private String tableFlag;
    private String tradeModeCode;
    private String tradeModeCodeName;
    private String trafName;
    private String transMode;
    private String transModeName;
    private String typistNo;
    private String updateTime;
    private String updateUser;
    private String wrapType;
    private String wrapTypeName;
    private String dataStore;
    private String flag_deal;
    private Date insertTime;

    private String cnsnTradeCode;
    private String consignorCname;
    private String feeMark;
    private String feeCurr;
    private Double feeRate;

    private String insurMark;
    private String insurCurr;
    private Double insurRate;

    private String consigneeEname;
    private String cnsnTradeScc;

    @Override
    public String toString() {
        return "JsonDecHeadBean{" +
                "entryId='" + entryId + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", agentName='" + agentName + '\'' +
                ", agentScc='" + agentScc + '\'' +
                ", arrivPortCode='" + arrivPortCode + '\'' +
                ", arrivPortCodeName='" + arrivPortCodeName + '\'' +
                ", attaDocuCdstr='" + attaDocuCdstr + '\'' +
                ", billNo='" + billNo + '\'' +
                ", chktstFlag='" + chktstFlag + '\'' +
                ", ciqDecStatus='" + ciqDecStatus + '\'' +
                ", ciqDecStatusName='" + ciqDecStatusName + '\'' +
                ", ciqDespCtryCode='" + ciqDespCtryCode + '\'' +
                ", ciqDespCtryCodeName='" + ciqDespCtryCodeName + '\'' +
                ", ciqDestCode='" + ciqDestCode + '\'' +
                ", ciqEntyPortCode='" + ciqEntyPortCode + '\'' +
                ", ciqEntyPortCodeName='" + ciqEntyPortCodeName + '\'' +
                ", ciqIEFlag='" + ciqIEFlag + '\'' +
                ", ciqIsudMark='" + ciqIsudMark + '\'' +
                ", ciqTradeCountryCode='" + ciqTradeCountryCode + '\'' +
                ", ciqTradeCountryCodeName='" + ciqTradeCountryCodeName + '\'' +
                ", ciqTrafMode='" + ciqTrafMode + '\'' +
                ", ciqTrafModeName='" + ciqTrafModeName + '\'' +
                ", ciqVoyageNo='" + ciqVoyageNo + '\'' +
                ", coOwner='" + coOwner + '\'' +
                ", coOwnerName='" + coOwnerName + '\'' +
                ", consigneeCname='" + consigneeCname + '\'' +
                ", consignorEname='" + consignorEname + '\'' +
                ", contaCount='" + contaCount + '\'' +
                ", contrNo='" + contrNo + '\'' +
                ", contractNo='" + contractNo + '\'' +
                ", createUser='" + createUser + '\'' +
                ", cusCiqNo='" + cusCiqNo + '\'' +
                ", cusDecStatus='" + cusDecStatus + '\'' +
                ", cusDecStatusName='" + cusDecStatusName + '\'' +
                ", cusIEFlag='" + cusIEFlag + '\'' +
                ", cusRemark='" + cusRemark + '\'' +
                ", cusTradeCountry='" + cusTradeCountry + '\'' +
                ", cusTradeCountryName='" + cusTradeCountryName + '\'' +
                ", cusTradeNationCode='" + cusTradeNationCode + '\'' +
                ", cusTradeNationCodeName='" + cusTradeNationCodeName + '\'' +
                ", cusTrafMode='" + cusTrafMode + '\'' +
                ", cusTrafModeName='" + cusTrafModeName + '\'' +
                ", cusVoyageNo='" + cusVoyageNo + '\'' +
                ", customMaster='" + customMaster + '\'' +
                ", customMasterName='" + customMasterName + '\'' +
                ", cutMode='" + cutMode + '\'' +
                ", cutModeName='" + cutModeName + '\'' +
                ", dDate='" + dDate + '\'' +
                ", dataSrcCode='" + dataSrcCode + '\'' +
                ", dataSrcModeCode='" + dataSrcModeCode + '\'' +
                ", dataSrcUnitCode='" + dataSrcUnitCode + '\'' +
                ", dclTrnRelFlag='" + dclTrnRelFlag + '\'' +
                ", dclrNo='" + dclrNo + '\'' +
                ", declCode='" + declCode + '\'' +
                ", declCodeName='" + declCodeName + '\'' +
                ", declDate='" + declDate + '\'' +
                ", declRegName='" + declRegName + '\'' +
                ", declRegNo='" + declRegNo + '\'' +
                ", deliveryOrder='" + deliveryOrder + '\'' +
                ", despPortCode='" + despPortCode + '\'' +
                ", despPortCodeName='" + despPortCodeName + '\'' +
                ", distinatePort='" + distinatePort + '\'' +
                ", distinatePortName='" + distinatePortName + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", ediId='" + ediId + '\'' +
                ", ediRemark='" + ediRemark + '\'' +
                ", ediRemark2='" + ediRemark2 + '\'' +
                ", entryType='" + entryType + '\'' +
                ", entryTypeName='" + entryTypeName + '\'' +
                ", extendField='" + extendField + '\'' +
                ", gdsArvlDate='" + gdsArvlDate + '\'' +
                ", goodsPlace='" + goodsPlace + '\'' +
                ", grossWt='" + grossWt + '\'' +
                ", iEDate='" + iEDate + '\'' +
                ", iEPort='" + iEPort + '\'' +
                ", iEPortName='" + iEPortName + '\'' +
                ", indbTime='" + indbTime + '\'' +
                ", inputErName='" + inputErName + '\'' +
                ", inputEtpsCode='" + inputEtpsCode + '\'' +
                ", inputEtpsName='" + inputEtpsName + '\'' +
                ", isCopPromise='" + isCopPromise + '\'' +
                ", isudMark='" + isudMark + '\'' +
                ", manualNo='" + manualNo + '\'' +
                ", markNo='" + markNo + '\'' +
                ", netWt='" + netWt + '\'' +
                ", noteS='" + noteS + '\'' +
                ", otherCurr='" + otherCurr + '\'' +
                ", otherCurrName='" + otherCurrName + '\'' +
                ", otherMark='" + otherMark + '\'' +
                ", otherMarkName='" + otherMarkName + '\'' +
                ", otherRate='" + otherRate + '\'' +
                ", ownerCode='" + ownerCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", ownerScc='" + ownerScc + '\'' +
                ", packNo='" + packNo + '\'' +
                ", portStopCode='" + portStopCode + '\'' +
                ", portStopCodeName='" + portStopCodeName + '\'' +
                ", preEntryId='" + preEntryId + '\'' +
                ", promiseItems='" + promiseItems + '\'' +
                ", rcvgdTradeCode='" + rcvgdTradeCode + '\'' +
                ", rcvgdTradeScc='" + rcvgdTradeScc + '\'' +
                ", spDecSeqNo='" + spDecSeqNo + '\'' +
                ", specDeclFlag='" + specDeclFlag + '\'' +
                ", specPassFlag='" + specPassFlag + '\'' +
                ", speclInspQuraRe='" + speclInspQuraRe + '\'' +
                ", supvModeCdde='" + supvModeCdde + '\'' +
                ", supvModeCddeName='" + supvModeCddeName + '\'' +
                ", tableFlag='" + tableFlag + '\'' +
                ", tradeModeCode='" + tradeModeCode + '\'' +
                ", tradeModeCodeName='" + tradeModeCodeName + '\'' +
                ", trafName='" + trafName + '\'' +
                ", transMode='" + transMode + '\'' +
                ", transModeName='" + transModeName + '\'' +
                ", typistNo='" + typistNo + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", updateUser='" + updateUser + '\'' +
                ", wrapType='" + wrapType + '\'' +
                ", wrapTypeName='" + wrapTypeName + '\'' +
                ", dataStore='" + dataStore + '\'' +
                ", flag_deal='" + flag_deal + '\'' +
                ", insertTime=" + insertTime +
                ", cnsnTradeCode='" + cnsnTradeCode + '\'' +
                ", consignorCname='" + consignorCname + '\'' +
                ", feeMark='" + feeMark + '\'' +
                ", feeCurr='" + feeCurr + '\'' +
                ", feeRate=" + feeRate +
                ", insurMark='" + insurMark + '\'' +
                ", insurCurr='" + insurCurr + '\'' +
                ", insurRate=" + insurRate +
                ", consigneeEname='" + consigneeEname + '\'' +
                ", cnsnTradeScc='" + cnsnTradeScc + '\'' +
                '}';
    }


    public JsonDecHeadBean() {
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getAgentCode() {
        return agentCode;
    }

    public void setAgentCode(String agentCode) {
        this.agentCode = agentCode;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgentScc() {
        return agentScc;
    }

    public void setAgentScc(String agentScc) {
        this.agentScc = agentScc;
    }

    public String getArrivPortCode() {
        return arrivPortCode;
    }

    public void setArrivPortCode(String arrivPortCode) {
        this.arrivPortCode = arrivPortCode;
    }

    public String getArrivPortCodeName() {
        return arrivPortCodeName;
    }

    public void setArrivPortCodeName(String arrivPortCodeName) {
        this.arrivPortCodeName = arrivPortCodeName;
    }

    public String getAttaDocuCdstr() {
        return attaDocuCdstr;
    }

    public void setAttaDocuCdstr(String attaDocuCdstr) {
        this.attaDocuCdstr = attaDocuCdstr;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getChktstFlag() {
        return chktstFlag;
    }

    public void setChktstFlag(String chktstFlag) {
        this.chktstFlag = chktstFlag;
    }

    public String getCiqDecStatus() {
        return ciqDecStatus;
    }

    public void setCiqDecStatus(String ciqDecStatus) {
        this.ciqDecStatus = ciqDecStatus;
    }

    public String getCiqDecStatusName() {
        return ciqDecStatusName;
    }

    public void setCiqDecStatusName(String ciqDecStatusName) {
        this.ciqDecStatusName = ciqDecStatusName;
    }

    public String getCiqDespCtryCode() {
        return ciqDespCtryCode;
    }

    public void setCiqDespCtryCode(String ciqDespCtryCode) {
        this.ciqDespCtryCode = ciqDespCtryCode;
    }

    public String getCiqDespCtryCodeName() {
        return ciqDespCtryCodeName;
    }

    public void setCiqDespCtryCodeName(String ciqDespCtryCodeName) {
        this.ciqDespCtryCodeName = ciqDespCtryCodeName;
    }

    public String getCiqDestCode() {
        return ciqDestCode;
    }

    public void setCiqDestCode(String ciqDestCode) {
        this.ciqDestCode = ciqDestCode;
    }

    public String getCiqEntyPortCode() {
        return ciqEntyPortCode;
    }

    public void setCiqEntyPortCode(String ciqEntyPortCode) {
        this.ciqEntyPortCode = ciqEntyPortCode;
    }

    public String getCiqEntyPortCodeName() {
        return ciqEntyPortCodeName;
    }

    public void setCiqEntyPortCodeName(String ciqEntyPortCodeName) {
        this.ciqEntyPortCodeName = ciqEntyPortCodeName;
    }

    public String getCiqIEFlag() {
        return ciqIEFlag;
    }

    public void setCiqIEFlag(String ciqIEFlag) {
        this.ciqIEFlag = ciqIEFlag;
    }

    public String getCiqIsudMark() {
        return ciqIsudMark;
    }

    public void setCiqIsudMark(String ciqIsudMark) {
        this.ciqIsudMark = ciqIsudMark;
    }

    public String getCiqTradeCountryCode() {
        return ciqTradeCountryCode;
    }

    public void setCiqTradeCountryCode(String ciqTradeCountryCode) {
        this.ciqTradeCountryCode = ciqTradeCountryCode;
    }

    public String getCiqTradeCountryCodeName() {
        return ciqTradeCountryCodeName;
    }

    public void setCiqTradeCountryCodeName(String ciqTradeCountryCodeName) {
        this.ciqTradeCountryCodeName = ciqTradeCountryCodeName;
    }

    public String getCiqTrafMode() {
        return ciqTrafMode;
    }

    public void setCiqTrafMode(String ciqTrafMode) {
        this.ciqTrafMode = ciqTrafMode;
    }

    public String getCiqTrafModeName() {
        return ciqTrafModeName;
    }

    public void setCiqTrafModeName(String ciqTrafModeName) {
        this.ciqTrafModeName = ciqTrafModeName;
    }

    public String getCiqVoyageNo() {
        return ciqVoyageNo;
    }

    public void setCiqVoyageNo(String ciqVoyageNo) {
        this.ciqVoyageNo = ciqVoyageNo;
    }

    public String getCoOwner() {
        return coOwner;
    }

    public void setCoOwner(String coOwner) {
        this.coOwner = coOwner;
    }

    public String getCoOwnerName() {
        return coOwnerName;
    }

    public void setCoOwnerName(String coOwnerName) {
        this.coOwnerName = coOwnerName;
    }

    public String getConsigneeCname() {
        return consigneeCname;
    }

    public void setConsigneeCname(String consigneeCname) {
        this.consigneeCname = consigneeCname;
    }

    public String getConsignorEname() {
        return consignorEname;
    }

    public void setConsignorEname(String consignorEname) {
        this.consignorEname = consignorEname;
    }

    public String getContaCount() {
        return contaCount == null ? "0" : contaCount;
    }

    public void setContaCount(String contaCount) {
        this.contaCount = contaCount;
    }

    public String getContrNo() {
        return contrNo;
    }

    public void setContrNo(String contrNo) {
        this.contrNo = contrNo;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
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

    public String getCusDecStatus() {
        return cusDecStatus;
    }

    public void setCusDecStatus(String cusDecStatus) {
        this.cusDecStatus = cusDecStatus;
    }

    public String getCusDecStatusName() {
        return cusDecStatusName;
    }

    public void setCusDecStatusName(String cusDecStatusName) {
        this.cusDecStatusName = cusDecStatusName;
    }

    public String getCusIEFlag() {
        return cusIEFlag;
    }

    public void setCusIEFlag(String cusIEFlag) {
        this.cusIEFlag = cusIEFlag;
    }

    public String getCusRemark() {
        return cusRemark;
    }

    public void setCusRemark(String cusRemark) {
        this.cusRemark = cusRemark;
    }

    public String getCusTradeCountry() {
        return cusTradeCountry;
    }

    public void setCusTradeCountry(String cusTradeCountry) {
        this.cusTradeCountry = cusTradeCountry;
    }

    public String getCusTradeCountryName() {
        return cusTradeCountryName;
    }

    public void setCusTradeCountryName(String cusTradeCountryName) {
        this.cusTradeCountryName = cusTradeCountryName;
    }

    public String getCusTradeNationCode() {
        return cusTradeNationCode;
    }

    public void setCusTradeNationCode(String cusTradeNationCode) {
        this.cusTradeNationCode = cusTradeNationCode;
    }

    public String getCusTradeNationCodeName() {
        return cusTradeNationCodeName;
    }

    public void setCusTradeNationCodeName(String cusTradeNationCodeName) {
        this.cusTradeNationCodeName = cusTradeNationCodeName;
    }

    public String getCusTrafMode() {
        return cusTrafMode;
    }

    public void setCusTrafMode(String cusTrafMode) {
        this.cusTrafMode = cusTrafMode;
    }

    public String getCusTrafModeName() {
        return cusTrafModeName;
    }

    public void setCusTrafModeName(String cusTrafModeName) {
        this.cusTrafModeName = cusTrafModeName;
    }

    public String getCusVoyageNo() {
        return cusVoyageNo;
    }

    public void setCusVoyageNo(String cusVoyageNo) {
        this.cusVoyageNo = cusVoyageNo;
    }

    public String getCustomMaster() {
        return customMaster;
    }

    public void setCustomMaster(String customMaster) {
        this.customMaster = customMaster;
    }

    public String getCustomMasterName() {
        return customMasterName;
    }

    public void setCustomMasterName(String customMasterName) {
        this.customMasterName = customMasterName;
    }

    public String getCutMode() {
        return cutMode;
    }

    public void setCutMode(String cutMode) {
        this.cutMode = cutMode;
    }

    public String getCutModeName() {
        return cutModeName;
    }

    public void setCutModeName(String cutModeName) {
        this.cutModeName = cutModeName;
    }

    public String getdDate() {
        return dDate;
    }

    public void setdDate(String dDate) {
        this.dDate = dDate;
    }

    public String getDataSrcCode() {
        return dataSrcCode;
    }

    public void setDataSrcCode(String dataSrcCode) {
        this.dataSrcCode = dataSrcCode;
    }

    public String getDataSrcModeCode() {
        return dataSrcModeCode;
    }

    public void setDataSrcModeCode(String dataSrcModeCode) {
        this.dataSrcModeCode = dataSrcModeCode;
    }

    public String getDataSrcUnitCode() {
        return dataSrcUnitCode;
    }

    public void setDataSrcUnitCode(String dataSrcUnitCode) {
        this.dataSrcUnitCode = dataSrcUnitCode;
    }

    public String getDclTrnRelFlag() {
        return dclTrnRelFlag;
    }

    public void setDclTrnRelFlag(String dclTrnRelFlag) {
        this.dclTrnRelFlag = dclTrnRelFlag;
    }

    public String getDclrNo() {
        return dclrNo;
    }

    public void setDclrNo(String dclrNo) {
        this.dclrNo = dclrNo;
    }

    public String getDeclCode() {
        return declCode;
    }

    public void setDeclCode(String declCode) {
        this.declCode = declCode;
    }

    public String getDeclCodeName() {
        return declCodeName;
    }

    public void setDeclCodeName(String declCodeName) {
        this.declCodeName = declCodeName;
    }

    public String getDeclDate() {
        return declDate;
    }

    public void setDeclDate(String declDate) {
        this.declDate = declDate;
    }

    public String getDeclRegName() {
        return declRegName;
    }

    public void setDeclRegName(String declRegName) {
        this.declRegName = declRegName;
    }

    public String getDeclRegNo() {
        return declRegNo;
    }

    public void setDeclRegNo(String declRegNo) {
        this.declRegNo = declRegNo;
    }

    public String getDeliveryOrder() {
        return deliveryOrder;
    }

    public void setDeliveryOrder(String deliveryOrder) {
        this.deliveryOrder = deliveryOrder;
    }

    public String getDespPortCode() {
        return despPortCode;
    }

    public void setDespPortCode(String despPortCode) {
        this.despPortCode = despPortCode;
    }

    public String getDespPortCodeName() {
        return despPortCodeName;
    }

    public void setDespPortCodeName(String despPortCodeName) {
        this.despPortCodeName = despPortCodeName;
    }

    public String getDistinatePort() {
        return distinatePort;
    }

    public void setDistinatePort(String distinatePort) {
        this.distinatePort = distinatePort;
    }

    public String getDistinatePortName() {
        return distinatePortName;
    }

    public void setDistinatePortName(String distinatePortName) {
        this.distinatePortName = distinatePortName;
    }

    public String getDistrictCode() {
        return districtCode;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public String getEdiId() {
        return ediId;
    }

    public void setEdiId(String ediId) {
        this.ediId = ediId;
    }

    public String getEdiRemark() {
        return ediRemark;
    }

    public void setEdiRemark(String ediRemark) {
        this.ediRemark = ediRemark;
    }

    public String getEdiRemark2() {
        return ediRemark2;
    }

    public void setEdiRemark2(String ediRemark2) {
        this.ediRemark2 = ediRemark2;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public String getEntryTypeName() {
        return entryTypeName;
    }

    public void setEntryTypeName(String entryTypeName) {
        this.entryTypeName = entryTypeName;
    }

    public String getExtendField() {
        return extendField;
    }

    public void setExtendField(String extendField) {
        this.extendField = extendField;
    }

    public String getGdsArvlDate() {
        return gdsArvlDate;
    }

    public void setGdsArvlDate(String gdsArvlDate) {
        this.gdsArvlDate = gdsArvlDate;
    }

    public String getGoodsPlace() {
        return goodsPlace;
    }

    public void setGoodsPlace(String goodsPlace) {
        this.goodsPlace = goodsPlace;
    }

    public String getGrossWt() {
        return grossWt;
    }

    public void setGrossWt(String grossWt) {
        this.grossWt = grossWt;
    }

    public String getiEDate() {
        return iEDate;
    }

    public void setiEDate(String iEDate) {
        this.iEDate = iEDate;
    }

    public String getiEPort() {
        return iEPort;
    }

    public void setiEPort(String iEPort) {
        this.iEPort = iEPort;
    }

    public String getiEPortName() {
        return iEPortName;
    }

    public void setiEPortName(String iEPortName) {
        this.iEPortName = iEPortName;
    }

    public String getIndbTime() {
        return indbTime;
    }

    public void setIndbTime(String indbTime) {
        this.indbTime = indbTime;
    }

    public String getInputErName() {
        return inputErName;
    }

    public void setInputErName(String inputErName) {
        this.inputErName = inputErName;
    }

    public String getInputEtpsCode() {
        return inputEtpsCode;
    }

    public void setInputEtpsCode(String inputEtpsCode) {
        this.inputEtpsCode = inputEtpsCode;
    }

    public String getInputEtpsName() {
        return inputEtpsName;
    }

    public void setInputEtpsName(String inputEtpsName) {
        this.inputEtpsName = inputEtpsName;
    }

    public String getIsCopPromise() {
        return isCopPromise;
    }

    public void setIsCopPromise(String isCopPromise) {
        this.isCopPromise = isCopPromise;
    }

    public String getIsudMark() {
        return isudMark;
    }

    public void setIsudMark(String isudMark) {
        this.isudMark = isudMark;
    }

    public String getManualNo() {
        return manualNo;
    }

    public void setManualNo(String manualNo) {
        this.manualNo = manualNo;
    }

    public String getMarkNo() {
        return markNo;
    }

    public void setMarkNo(String markNo) {
        this.markNo = markNo;
    }

    public String getNetWt() {
        return netWt;
    }

    public void setNetWt(String netWt) {
        this.netWt = netWt;
    }

    public String getNoteS() {
        return noteS;
    }

    public void setNoteS(String noteS) {
        this.noteS = noteS;
    }

    public String getOtherCurr() {
        return otherCurr;
    }

    public void setOtherCurr(String otherCurr) {
        this.otherCurr = otherCurr;
    }

    public String getOtherCurrName() {
        return otherCurrName;
    }

    public void setOtherCurrName(String otherCurrName) {
        this.otherCurrName = otherCurrName;
    }

    public String getOtherMark() {
        return otherMark;
    }

    public void setOtherMark(String otherMark) {
        this.otherMark = otherMark;
    }

    public String getOtherMarkName() {
        return otherMarkName;
    }

    public void setOtherMarkName(String otherMarkName) {
        this.otherMarkName = otherMarkName;
    }

    public String getOtherRate() {
        return otherRate;
    }

    public void setOtherRate(String otherRate) {
        this.otherRate = otherRate;
    }

    public String getOwnerCode() {
        return ownerCode;
    }

    public void setOwnerCode(String ownerCode) {
        this.ownerCode = ownerCode;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerScc() {
        return ownerScc;
    }

    public void setOwnerScc(String ownerScc) {
        this.ownerScc = ownerScc;
    }

    public String getPackNo() {
        return packNo == null ? "0" : packNo;
    }

    public void setPackNo(String packNo) {
        this.packNo = packNo;
    }

    public String getPortStopCode() {
        return portStopCode;
    }

    public void setPortStopCode(String portStopCode) {
        this.portStopCode = portStopCode;
    }

    public String getPortStopCodeName() {
        return portStopCodeName;
    }

    public void setPortStopCodeName(String portStopCodeName) {
        this.portStopCodeName = portStopCodeName;
    }

    public String getPreEntryId() {
        return preEntryId;
    }

    public void setPreEntryId(String preEntryId) {
        this.preEntryId = preEntryId;
    }

    public String getPromiseItems() {
        return promiseItems;
    }

    public void setPromiseItems(String promiseItems) {
        this.promiseItems = promiseItems;
    }

    public String getRcvgdTradeCode() {
        return rcvgdTradeCode;
    }

    public void setRcvgdTradeCode(String rcvgdTradeCode) {
        this.rcvgdTradeCode = rcvgdTradeCode;
    }

    public String getRcvgdTradeScc() {
        return rcvgdTradeScc;
    }

    public void setRcvgdTradeScc(String rcvgdTradeScc) {
        this.rcvgdTradeScc = rcvgdTradeScc;
    }

    public String getSpDecSeqNo() {
        return spDecSeqNo;
    }

    public void setSpDecSeqNo(String spDecSeqNo) {
        this.spDecSeqNo = spDecSeqNo;
    }

    public String getSpecDeclFlag() {
        return specDeclFlag;
    }

    public void setSpecDeclFlag(String specDeclFlag) {
        this.specDeclFlag = specDeclFlag;
    }

    public String getSpecPassFlag() {
        return specPassFlag;
    }

    public void setSpecPassFlag(String specPassFlag) {
        this.specPassFlag = specPassFlag;
    }

    public String getSpeclInspQuraRe() {
        return speclInspQuraRe;
    }

    public void setSpeclInspQuraRe(String speclInspQuraRe) {
        this.speclInspQuraRe = speclInspQuraRe;
    }

    public String getSupvModeCdde() {
        return supvModeCdde;
    }

    public void setSupvModeCdde(String supvModeCdde) {
        this.supvModeCdde = supvModeCdde;
    }

    public String getSupvModeCddeName() {
        return supvModeCddeName;
    }

    public void setSupvModeCddeName(String supvModeCddeName) {
        this.supvModeCddeName = supvModeCddeName;
    }

    public String getTableFlag() {
        return tableFlag;
    }

    public void setTableFlag(String tableFlag) {
        this.tableFlag = tableFlag;
    }

    public String getTradeModeCode() {
        return tradeModeCode;
    }

    public void setTradeModeCode(String tradeModeCode) {
        this.tradeModeCode = tradeModeCode;
    }

    public String getTradeModeCodeName() {
        return tradeModeCodeName;
    }

    public void setTradeModeCodeName(String tradeModeCodeName) {
        this.tradeModeCodeName = tradeModeCodeName;
    }

    public String getTrafName() {
        return trafName;
    }

    public void setTrafName(String trafName) {
        this.trafName = trafName;
    }

    public String getTransMode() {
        return transMode;
    }

    public void setTransMode(String transMode) {
        this.transMode = transMode;
    }

    public String getTransModeName() {
        return transModeName;
    }

    public void setTransModeName(String transModeName) {
        this.transModeName = transModeName;
    }

    public String getTypistNo() {
        return typistNo;
    }

    public void setTypistNo(String typistNo) {
        this.typistNo = typistNo;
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

    public String getWrapType() {
        return wrapType;
    }

    public void setWrapType(String wrapType) {
        this.wrapType = wrapType;
    }

    public String getWrapTypeName() {
        return wrapTypeName;
    }

    public void setWrapTypeName(String wrapTypeName) {
        this.wrapTypeName = wrapTypeName;
    }

    public String getDataStore() {
        return dataStore;
    }

    public void setDataStore(String dataStore) {
        this.dataStore = dataStore;
    }

    public String getFlag_deal() {
        return flag_deal;
    }

    public void setFlag_deal(String flag_deal) {
        this.flag_deal = flag_deal;
    }

    public Date getInsertTime() {
        return insertTime;
    }

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }

    public String getCnsnTradeCode() {
        return cnsnTradeCode;
    }

    public void setCnsnTradeCode(String cnsnTradeCode) {
        this.cnsnTradeCode = cnsnTradeCode;
    }

    public String getConsignorCname() {
        return consignorCname;
    }

    public void setConsignorCname(String consignorCname) {
        this.consignorCname = consignorCname;
    }

    public String getFeeMark() {
        return feeMark;
    }

    public void setFeeMark(String feeMark) {
        this.feeMark = feeMark;
    }

    public String getFeeCurr() {
        return feeCurr;
    }

    public void setFeeCurr(String feeCurr) {
        this.feeCurr = feeCurr;
    }

    public Double getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(Double feeRate) {
        this.feeRate = feeRate;
    }

    public String getInsurMark() {
        return insurMark;
    }

    public void setInsurMark(String insurMark) {
        this.insurMark = insurMark;
    }

    public String getInsurCurr() {
        return insurCurr;
    }

    public void setInsurCurr(String insurCurr) {
        this.insurCurr = insurCurr;
    }

    public Double getInsurRate() {
        return insurRate;
    }

    public void setInsurRate(Double insurRate) {
        this.insurRate = insurRate;
    }

    public String getConsigneeEname() {
        return consigneeEname;
    }

    public void setConsigneeEname(String consigneeEname) {
        this.consigneeEname = consigneeEname;
    }

    public String getCnsnTradeScc() {
        return cnsnTradeScc;
    }

    public void setCnsnTradeScc(String cnsnTradeScc) {
        this.cnsnTradeScc = cnsnTradeScc;
    }
}
