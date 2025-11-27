package com.project.ftcsp.dec.server.model.json;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 12:39
 * @Description: 退税数据
 * @Version 1.0
 ***/
public class JsonTxrnDecBean {

    private JsonTxrnDecStateBean state;
    private JsonTxrnDecHeadBean head;
    private List<JsonTxrnDecListBean> list;

    public JsonTxrnDecStateBean getState() {
        return state;
    }

    public void setState(JsonTxrnDecStateBean state) {
        this.state = state;
    }

    public JsonTxrnDecHeadBean getHead() {
        return head;
    }

    public void setHead(JsonTxrnDecHeadBean head) {
        this.head = head;
    }

    public List<JsonTxrnDecListBean> getList() {
        return list;
    }

    public void setList(List<JsonTxrnDecListBean> list) {
        this.list = list;
    }

    public JsonTxrnDecBean() {
    }

    @Override
    public String toString() {
        return "JsonTxrnDecBean{" +
                "state=" + state +
                ", head=" + head +
                ", list=" + list +
                '}';
    }

    public static class JsonTxrnDecHeadBean {
        private String aFlag;
        private String agentCode;
        private String agentName;
        private String billNo;
        private String contaId;
        private String contrNo;
        private String dDate;
        private String declPort;
        private String destinatePort;
        private String districtCode;
        private String ediNote;
        private String entryId;
        private String feeRate;
        private String grossWt;
        private String iEDate;
        private String iePort;
        private String insurRate;
        private String modNum;
        private String netWt;
        private String noteS;
        private String otherRate;
        private String ownerCode;
        private String ownerName;
        private String packNo;
        private String preEntryId;
        private String rtxType;
        private String seqNo;
        private String status;
        private String tradeCo;
        private String tradeCountry;
        private String tradeMode;
        private String tradeName;
        private String trafMode;
        private String trafName;
        private String transMode;
        private String voyageNo;
        private String wrapType;

        public JsonTxrnDecHeadBean() {
        }

        @Override
        public String toString() {
            return "JsonTxrnDecHeadBean{" +
                    "aFlag='" + aFlag + '\'' +
                    ", agentCode='" + agentCode + '\'' +
                    ", agentName='" + agentName + '\'' +
                    ", billNo='" + billNo + '\'' +
                    ", contaId='" + contaId + '\'' +
                    ", contrNo='" + contrNo + '\'' +
                    ", dDate='" + dDate + '\'' +
                    ", declPort='" + declPort + '\'' +
                    ", destinatePort='" + destinatePort + '\'' +
                    ", districtCode='" + districtCode + '\'' +
                    ", ediNote='" + ediNote + '\'' +
                    ", entryId='" + entryId + '\'' +
                    ", feeRate='" + feeRate + '\'' +
                    ", grossWt='" + grossWt + '\'' +
                    ", iEDate='" + iEDate + '\'' +
                    ", iePort='" + iePort + '\'' +
                    ", insurRate='" + insurRate + '\'' +
                    ", modNum='" + modNum + '\'' +
                    ", netWt='" + netWt + '\'' +
                    ", noteS='" + noteS + '\'' +
                    ", otherRate='" + otherRate + '\'' +
                    ", ownerCode='" + ownerCode + '\'' +
                    ", ownerName='" + ownerName + '\'' +
                    ", packNo='" + packNo + '\'' +
                    ", preEntryId='" + preEntryId + '\'' +
                    ", rtxType='" + rtxType + '\'' +
                    ", seqNo='" + seqNo + '\'' +
                    ", status='" + status + '\'' +
                    ", tradeCo='" + tradeCo + '\'' +
                    ", tradeCountry='" + tradeCountry + '\'' +
                    ", tradeMode='" + tradeMode + '\'' +
                    ", tradeName='" + tradeName + '\'' +
                    ", trafMode='" + trafMode + '\'' +
                    ", trafName='" + trafName + '\'' +
                    ", transMode='" + transMode + '\'' +
                    ", voyageNo='" + voyageNo + '\'' +
                    ", wrapType='" + wrapType + '\'' +
                    '}';
        }

        public String getaFlag() {
            return aFlag;
        }

        public void setaFlag(String aFlag) {
            this.aFlag = aFlag;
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

        public String getBillNo() {
            return billNo;
        }

        public void setBillNo(String billNo) {
            this.billNo = billNo;
        }

        public String getContaId() {
            return contaId;
        }

        public void setContaId(String contaId) {
            this.contaId = contaId;
        }

        public String getContrNo() {
            return contrNo;
        }

        public void setContrNo(String contrNo) {
            this.contrNo = contrNo;
        }

        public String getdDate() {
            return dDate;
        }

        public void setdDate(String dDate) {
            this.dDate = dDate;
        }

        public String getDeclPort() {
            return declPort;
        }

        public void setDeclPort(String declPort) {
            this.declPort = declPort;
        }

        public String getDestinatePort() {
            return destinatePort;
        }

        public void setDestinatePort(String destinatePort) {
            this.destinatePort = destinatePort;
        }

        public String getDistrictCode() {
            return districtCode;
        }

        public void setDistrictCode(String districtCode) {
            this.districtCode = districtCode;
        }

        public String getEdiNote() {
            return ediNote;
        }

        public void setEdiNote(String ediNote) {
            this.ediNote = ediNote;
        }

        public String getEntryId() {
            return entryId;
        }

        public void setEntryId(String entryId) {
            this.entryId = entryId;
        }

        public String getFeeRate() {
            return feeRate;
        }

        public void setFeeRate(String feeRate) {
            this.feeRate = feeRate;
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

        public String getIePort() {
            return iePort;
        }

        public void setIePort(String iePort) {
            this.iePort = iePort;
        }

        public String getInsurRate() {
            return insurRate;
        }

        public void setInsurRate(String insurRate) {
            this.insurRate = insurRate;
        }

        public String getModNum() {
            return modNum;
        }

        public void setModNum(String modNum) {
            this.modNum = modNum;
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

        public String getPackNo() {
            return packNo;
        }

        public void setPackNo(String packNo) {
            this.packNo = packNo;
        }

        public String getPreEntryId() {
            return preEntryId;
        }

        public void setPreEntryId(String preEntryId) {
            this.preEntryId = preEntryId;
        }

        public String getRtxType() {
            return rtxType;
        }

        public void setRtxType(String rtxType) {
            this.rtxType = rtxType;
        }

        public String getSeqNo() {
            return seqNo;
        }

        public void setSeqNo(String seqNo) {
            this.seqNo = seqNo;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getTradeCo() {
            return tradeCo;
        }

        public void setTradeCo(String tradeCo) {
            this.tradeCo = tradeCo;
        }

        public String getTradeCountry() {
            return tradeCountry;
        }

        public void setTradeCountry(String tradeCountry) {
            this.tradeCountry = tradeCountry;
        }

        public String getTradeMode() {
            return tradeMode;
        }

        public void setTradeMode(String tradeMode) {
            this.tradeMode = tradeMode;
        }

        public String getTradeName() {
            return tradeName;
        }

        public void setTradeName(String tradeName) {
            this.tradeName = tradeName;
        }

        public String getTrafMode() {
            return trafMode;
        }

        public void setTrafMode(String trafMode) {
            this.trafMode = trafMode;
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

        public String getVoyageNo() {
            return voyageNo;
        }

        public void setVoyageNo(String voyageNo) {
            this.voyageNo = voyageNo;
        }

        public String getWrapType() {
            return wrapType;
        }

        public void setWrapType(String wrapType) {
            this.wrapType = wrapType;
        }
    }

    public static class JsonTxrnDecStateBean {
        private Integer status;

        public JsonTxrnDecStateBean() {
        }

        @Override
        public String toString() {
            return "JsonTxrnDecStateBean{" +
                    "status=" + status +
                    '}';
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }
    }

    public static class JsonTxrnDecListBean {
        private String codeS;
        private String codeT;
        private String declPrice;
        private String declTotal;
        private String gModel;
        private String gName;
        private String gNo;
        private String gQty;
        private String gUnit;
        private String modNum;
        private String originCountry;
        private String qty1;
        private String qty2;
        private String rmbPrice;
        private String seqNo;
        private String tradeCurr;
        private String unit1;
        private String unit2;
        private String usdPrice;

        public JsonTxrnDecListBean() {
        }

        @Override
        public String toString() {
            return "JsonTxrnDecListBean{" +
                    "codeS='" + codeS + '\'' +
                    ", codeT='" + codeT + '\'' +
                    ", declPrice='" + declPrice + '\'' +
                    ", declTotal='" + declTotal + '\'' +
                    ", gModel='" + gModel + '\'' +
                    ", gName='" + gName + '\'' +
                    ", gNo='" + gNo + '\'' +
                    ", gQty='" + gQty + '\'' +
                    ", gUnit='" + gUnit + '\'' +
                    ", modNum='" + modNum + '\'' +
                    ", originCountry='" + originCountry + '\'' +
                    ", qty1='" + qty1 + '\'' +
                    ", qty2='" + qty2 + '\'' +
                    ", rmbPrice='" + rmbPrice + '\'' +
                    ", seqNo='" + seqNo + '\'' +
                    ", tradeCurr='" + tradeCurr + '\'' +
                    ", unit1='" + unit1 + '\'' +
                    ", unit2='" + unit2 + '\'' +
                    ", usdPrice='" + usdPrice + '\'' +
                    '}';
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

        public String getgNo() {
            return gNo;
        }

        public void setgNo(String gNo) {
            this.gNo = gNo;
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

        public String getModNum() {
            return modNum;
        }

        public void setModNum(String modNum) {
            this.modNum = modNum;
        }

        public String getOriginCountry() {
            return originCountry;
        }

        public void setOriginCountry(String originCountry) {
            this.originCountry = originCountry;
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

        public String getRmbPrice() {
            return rmbPrice;
        }

        public void setRmbPrice(String rmbPrice) {
            this.rmbPrice = rmbPrice;
        }

        public String getSeqNo() {
            return seqNo;
        }

        public void setSeqNo(String seqNo) {
            this.seqNo = seqNo;
        }

        public String getTradeCurr() {
            return tradeCurr;
        }

        public void setTradeCurr(String tradeCurr) {
            this.tradeCurr = tradeCurr;
        }

        public String getUnit1() {
            return unit1;
        }

        public void setUnit1(String unit1) {
            this.unit1 = unit1;
        }

        public String getUnit2() {
            return unit2;
        }

        public void setUnit2(String unit2) {
            this.unit2 = unit2;
        }

        public String getUsdPrice() {
            return usdPrice;
        }

        public void setUsdPrice(String usdPrice) {
            this.usdPrice = usdPrice;
        }
    }
}
