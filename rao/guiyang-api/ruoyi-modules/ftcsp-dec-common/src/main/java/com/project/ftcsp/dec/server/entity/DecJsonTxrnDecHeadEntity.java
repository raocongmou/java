package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 12:44
 * @Description: 退税数据、表头
 * @Version 1.0
 ***/
@TableName("dec_head_ts_data")
public class DecJsonTxrnDecHeadEntity {

    @TableId(value = "entryId")
    private String entryId;
    @TableField(value = "seqNo")
    private String seqNo;
    @TableField(value = "preEntryId")
    private String preEntryId;
    @TableField(value = "ownerCode")
    private String ownerCode;
    @TableField(value = "ownerName")
    private String ownerName;
    @TableField(value = "tradeCo")
    private String tradeCo;
    @TableField(value = "tradeName")
    private String tradeName;
    @TableField(value = "dDate")
    private Date dDate;
    @TableField(value = "ieDate")
    private Date ieDate;
    @TableField(value = "billNo")
    private String billNo;
    @TableField(value = "contaId")
    private String contaId;
    @TableField(value = "contrNo")
    private String contrNo;
    @TableField(value = "agentCode")
    private String agentCode;
    @TableField(value = "agentName")
    private String agentName;
    @TableField(value = "declPort")
    private String declPort;
    @TableField(value = "destinatePort")
    private String destinatePort;
    @TableField(value = "districtCode")
    private String districtCode;
    @TableField(value = "iePort")
    private String iePort;
    @TableField(value = "tradeCountry")
    private String tradeCountry;
    @TableField(value = "iePort")
    private String tradeMode;
    @TableField(value = "trafMode")
    private String trafMode;
    @TableField(value = "trafName")
    private String trafName;
    @TableField(value = "transMode")
    private String transMode;
    @TableField(value = "noteS")
    private String noteS;
    @TableField(value = "packNo")
    private String packNo;
    @TableField(value = "ediNote")
    private String ediNote;
    @TableField(value = "voyageNo")
    private String voyageNo;
    @TableField(value = "wrapType")
    private String wrapType;
    @TableField(value = "rtxType")
    private String rtxType;
    @TableField(value = "feeRate")
    private BigDecimal feeRate;
    @TableField(value = "insurRate")
    private BigDecimal insurRate;
    @TableField(value = "otherRate")
    private BigDecimal otherRate;
    @TableField(value = "grossWt")
    private BigDecimal grossWt;
    @TableField(value = "netWt")
    private BigDecimal netWt;
    @TableField(value = "modNum")
    private String modNum;
    @TableField(value = "aFlag")
    private String aFlag;
    @TableField(value = "status")
    private String status;
    @TableField(value = "modifyDate")
    private Date modifyDate;
    @TableField(exist = false)
    private List<DecJsonTxrnDecListEntity> itemDetails;


    public DecJsonTxrnDecHeadEntity() {
    }

    @Override
    public String toString() {
        return "DecJsonTxrnDecHeadEntity{" +
                "entryId='" + entryId + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", preEntryId='" + preEntryId + '\'' +
                ", ownerCode='" + ownerCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", tradeCo='" + tradeCo + '\'' +
                ", tradeName='" + tradeName + '\'' +
                ", dDate=" + dDate +
                ", ieDate=" + ieDate +
                ", billNo='" + billNo + '\'' +
                ", contaId='" + contaId + '\'' +
                ", contrNo='" + contrNo + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", agentName='" + agentName + '\'' +
                ", declPort='" + declPort + '\'' +
                ", destinatePort='" + destinatePort + '\'' +
                ", districtCode='" + districtCode + '\'' +
                ", iePort='" + iePort + '\'' +
                ", tradeCountry='" + tradeCountry + '\'' +
                ", tradeMode='" + tradeMode + '\'' +
                ", trafMode='" + trafMode + '\'' +
                ", trafName='" + trafName + '\'' +
                ", transMode='" + transMode + '\'' +
                ", noteS='" + noteS + '\'' +
                ", packNo='" + packNo + '\'' +
                ", ediNote='" + ediNote + '\'' +
                ", voyageNo='" + voyageNo + '\'' +
                ", wrapType='" + wrapType + '\'' +
                ", rtxType='" + rtxType + '\'' +
                ", feeRate=" + feeRate +
                ", insurRate=" + insurRate +
                ", otherRate=" + otherRate +
                ", grossWt=" + grossWt +
                ", netWt=" + netWt +
                ", modNum='" + modNum + '\'' +
                ", aFlag='" + aFlag + '\'' +
                ", status='" + status + '\'' +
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

    public String getPreEntryId() {
        return preEntryId;
    }

    public void setPreEntryId(String preEntryId) {
        this.preEntryId = preEntryId;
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

    public String getTradeCo() {
        return tradeCo;
    }

    public void setTradeCo(String tradeCo) {
        this.tradeCo = tradeCo;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public Date getdDate() {
        return dDate;
    }

    public void setdDate(Date dDate) {
        this.dDate = dDate;
    }

    public Date getIeDate() {
        return ieDate;
    }

    public void setIeDate(Date ieDate) {
        this.ieDate = ieDate;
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

    public String getIePort() {
        return iePort;
    }

    public void setIePort(String iePort) {
        this.iePort = iePort;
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

    public String getNoteS() {
        return noteS;
    }

    public void setNoteS(String noteS) {
        this.noteS = noteS;
    }

    public String getPackNo() {
        return packNo;
    }

    public void setPackNo(String packNo) {
        this.packNo = packNo;
    }

    public String getEdiNote() {
        return ediNote;
    }

    public void setEdiNote(String ediNote) {
        this.ediNote = ediNote;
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

    public String getRtxType() {
        return rtxType;
    }

    public void setRtxType(String rtxType) {
        this.rtxType = rtxType;
    }

    public BigDecimal getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(BigDecimal feeRate) {
        this.feeRate = feeRate;
    }

    public BigDecimal getInsurRate() {
        return insurRate;
    }

    public void setInsurRate(BigDecimal insurRate) {
        this.insurRate = insurRate;
    }

    public BigDecimal getOtherRate() {
        return otherRate;
    }

    public void setOtherRate(BigDecimal otherRate) {
        this.otherRate = otherRate;
    }

    public BigDecimal getGrossWt() {
        return grossWt;
    }

    public void setGrossWt(BigDecimal grossWt) {
        this.grossWt = grossWt;
    }

    public BigDecimal getNetWt() {
        return netWt;
    }

    public void setNetWt(BigDecimal netWt) {
        this.netWt = netWt;
    }

    public String getModNum() {
        return modNum;
    }

    public void setModNum(String modNum) {
        this.modNum = modNum;
    }

    public String getaFlag() {
        return aFlag;
    }

    public void setaFlag(String aFlag) {
        this.aFlag = aFlag;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(Date modifyDate) {
        this.modifyDate = modifyDate;
    }

    public List<DecJsonTxrnDecListEntity> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<DecJsonTxrnDecListEntity> itemDetails) {
        this.itemDetails = itemDetails;
    }


}
