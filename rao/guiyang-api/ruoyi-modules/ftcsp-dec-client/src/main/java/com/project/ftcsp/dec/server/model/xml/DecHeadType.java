package com.project.ftcsp.dec.server.model.xml;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;
import org.apache.commons.lang.StringUtils;


/**
 * 报关单表头信息
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DecHeadType", propOrder = {
        "seqNo",
        "ieFlag",
        "type",
        "agentCode",
        "agentName",
        "apprNo",
        "billNo",
        "contrNo",
        "customMaster",
        "cutMode",
        "distinatePort",
        "feeCurr",
        "feeMark",
        "feeRate",
        "grossWet",
        "ieDate",
        "iePort",
        "insurCurr",
        "insurMark",
        "insurRate",
        "licenseNo",
        "manualNo",
        "netWt",
        "noteS",
        "otherCurr",
        "otherMark",
        "otherRate",
        "ownerCode",
        "ownerName",
        "packNo",
        "tradeCode",
        "tradeCountry",
        "tradeMode",
        "tradeName",
        "trafMode",
        "trafName",
        "transMode",
        "wrapType",
        "entryId",
        "preEntryId",
        "ediId",
        "risk",
        "copName",
        "copCode",
        "entryType",
        "pDate",
        "typistNo",
        "inputerName",
        "partenerID",
        "tgdNo",
        "dataSource",
        "declTrnRel",
        "chkSurety",
        "billType",
        "copCodeScc",
        "ownerCodeScc",
        "agentCodeScc",
        "tradeCoScc",
        "promiseItmes",
        "tradeAreaCode",
        "checkFlow",
        "taxAaminMark",
        "markNo",
        "despPortCode",
        "entyPortCode",
        "goodsPlace",
        "blNo",
        "inspOrgCode",
        "specDeclFlag",
        "purpOrgCode",
        "despDate",
        "cmplDschrgDt",
        "correlationReasonFlag",
        "vsaOrgCode",
        "origBoxFlag",
        "declareName",
        "noOtherPack",
        "orgCode",
        "overseasConsignorCode",
        "overseasConsignorCname",
        "overseasConsignorEname",
        "overseasConsignorAddr",
        "overseasConsigneeCode",
        "overseasConsigneeEname",
        "domesticConsigneeEname",
        "correlationNo",
        "ediRemark2",
        "ediRemark",
        "tradeCiqCode",
        "ownerCiqCode",
        "declCiqCode"
        , "contaCount"
        , "dDate"
        , "DATASTORE"
})
public class DecHeadType {

    @XmlElement(name = "SeqNo")
    protected String seqNo;
    @XmlElement(name = "IEFlag", required = true)
    protected String ieFlag;
    @XmlElement(name = "Type")
    protected String type;
    @XmlElement(name = "AgentCode", required = true)
    protected String agentCode;
    @XmlElement(name = "AgentName", required = true)
    protected String agentName;
    @XmlElement(name = "ApprNo")
    protected String apprNo;
    @XmlElement(name = "BillNo")
    protected String billNo;
    @XmlElement(name = "ContrNo")
    protected String contrNo;
    @XmlElement(name = "CustomMaster", required = true)
    protected String customMaster;
    @XmlElement(name = "CutMode")
    protected String cutMode;
    @XmlElement(name = "DistinatePort", required = true)
    protected String distinatePort;
    @XmlElement(name = "FeeCurr")
    protected String feeCurr;
    @XmlElement(name = "FeeMark")
    protected String feeMark;
    @XmlElement(name = "FeeRate")
    protected String feeRate;
    @XmlElement(name = "GrossWet", required = true)
    protected String grossWet;
    @XmlElement(name = "IEDate")
    protected String ieDate;
    @XmlElement(name = "IEPort")
    protected String iePort;
    @XmlElement(name = "InsurCurr")
    protected String insurCurr;
    @XmlElement(name = "InsurMark")
    protected String insurMark;
    @XmlElement(name = "InsurRate")
    protected String insurRate;
    @XmlElement(name = "LicenseNo")
    protected String licenseNo;
    @XmlElement(name = "ManualNo")
    protected String manualNo;
    @XmlElement(name = "NetWt", required = true)
    protected String netWt;
    @XmlElement(name = "NoteS")
    protected String noteS;
    @XmlElement(name = "OtherCurr")
    protected String otherCurr;
    @XmlElement(name = "OtherMark")
    protected String otherMark;
    @XmlElement(name = "OtherRate")
    protected String otherRate;
    @XmlElement(name = "OwnerCode")
    protected String ownerCode;
    @XmlElement(name = "OwnerName", required = true)
    protected String ownerName;
    @XmlElement(name = "PackNo", required = true)
    protected String packNo;
    @XmlElement(name = "TradeCode", required = true)
    protected String tradeCode;
    @XmlElement(name = "TradeCountry", required = true)
    protected String tradeCountry;
    @XmlElement(name = "TradeMode", required = true)
    protected String tradeMode;
    @XmlElement(name = "TradeName", required = true)
    protected String tradeName;
    @XmlElement(name = "TrafMode", required = true)
    protected String trafMode;
    @XmlElement(name = "TrafName")
    protected String trafName;
    @XmlElement(name = "TransMode")
    protected String transMode;
    @XmlElement(name = "WrapType", required = true)
    protected String wrapType;
    @XmlElement(name = "EntryId")
    protected String entryId;
    @XmlElement(name = "PreEntryId")
    protected String preEntryId;
    @XmlElement(name = "EdiId", required = true)
    protected String ediId;
    @XmlElement(name = "Risk")
    protected String risk;
    @XmlElement(name = "CopName", required = true)
    protected String copName;
    @XmlElement(name = "CopCode")
    protected String copCode;
    @XmlElement(name = "EntryType", required = true)
    protected String entryType;
    @XmlElement(name = "PDate")
    protected String pDate;
    @XmlElement(name = "TypistNo")
    protected String typistNo;
    @XmlElement(name = "InputerName")
    protected String inputerName;
    @XmlElement(name = "PartenerID")
    protected String partenerID;
    @XmlElement(name = "TgdNo")
    protected String tgdNo;
    @XmlElement(name = "DataSource")
    protected String dataSource;
    @XmlElement(name = "DeclTrnRel", required = true)
    protected String declTrnRel;
    @XmlElement(name = "ChkSurety")
    protected String chkSurety;
    @XmlElement(name = "BillType")
    protected String billType;
    @XmlElement(name = "CopCodeScc")
    protected String copCodeScc;
    @XmlElement(name = "OwnerCodeScc")
    protected String ownerCodeScc;
    @XmlElement(name = "AgentCodeScc")
    protected String agentCodeScc;
    @XmlElement(name = "TradeCoScc")
    protected String tradeCoScc;
    @XmlElement(name = "PromiseItmes", required = true)
    protected String promiseItmes;
    @XmlElement(name = "TradeAreaCode", required = true)
    protected String tradeAreaCode;
    @XmlElement(name = "CheckFlow")
    protected String checkFlow;
    @XmlElement(name = "TaxAaminMark")
    protected String taxAaminMark;
    @XmlElement(name = "MarkNo")
    protected String markNo;
    @XmlElement(name = "DespPortCode", required = true)
    protected String despPortCode;
    @XmlElement(name = "EntyPortCode", required = true)
    protected String entyPortCode;
    @XmlElement(name = "GoodsPlace", required = true)
    protected String goodsPlace;
    @XmlElement(name = "BLNo")
    protected String blNo;
    @XmlElement(name = "InspOrgCode")
    protected String inspOrgCode;
    @XmlElement(name = "SpecDeclFlag")
    protected String specDeclFlag;
    @XmlElement(name = "PurpOrgCode")
    protected String purpOrgCode;
    @XmlElement(name = "DespDate")
    protected String despDate;
    @XmlElement(name = "CmplDschrgDt")
    protected String cmplDschrgDt;
    @XmlElement(name = "CorrelationReasonFlag")
    protected String correlationReasonFlag;
    @XmlElement(name = "VsaOrgCode")
    protected String vsaOrgCode;
    @XmlElement(name = "OrigBoxFlag")
    protected String origBoxFlag;
    @XmlElement(name = "DeclareName", required = true)
    protected String declareName;
    @XmlElement(name = "NoOtherPack", required = true)
    protected String noOtherPack;
    @XmlElement(name = "OrgCode")
    protected String orgCode;
    @XmlElement(name = "OverseasConsignorCode")
    protected String overseasConsignorCode;
    @XmlElement(name = "OverseasConsignorCname")
    protected String overseasConsignorCname;
    @XmlElement(name = "OverseasConsignorEname")
    protected String overseasConsignorEname;
    @XmlElement(name = "OverseasConsignorAddr")
    protected String overseasConsignorAddr;
    @XmlElement(name = "OverseasConsigneeCode")
    protected String overseasConsigneeCode;
    @XmlElement(name = "OverseasConsigneeEname")
    protected String overseasConsigneeEname;
    @XmlElement(name = "DomesticConsigneeEname")
    protected String domesticConsigneeEname;
    @XmlElement(name = "CorrelationNo")
    protected String correlationNo;
    @XmlElement(name = "EdiRemark2")
    protected String ediRemark2;
    @XmlElement(name = "EdiRemark")
    protected String ediRemark;
    @XmlElement(name = "TradeCiqCode")
    protected String tradeCiqCode;
    @XmlElement(name = "OwnerCiqCode")
    protected String ownerCiqCode;
    @XmlElement(name = "DeclCiqCode")
    protected String declCiqCode;
    @XmlElement(name = "ContaCount")
    protected String contaCount;

    @XmlElement(name = "DDate")
    protected String dDate;

    @XmlElement(name = "DATASTORE")
    protected String DATASTORE;


    public String getdDate() {
        return dDate == null ? null : "".equals(dDate.trim()) ? null : dDate;
    }

    public String getDATASTORE() {
        return DATASTORE;
    }

    public void setDATASTORE(String DATASTORE) {
        this.DATASTORE = DATASTORE;
    }

    public void setdDate(String dDate) {
        this.dDate = dDate;
    }

    @Override
    public String toString() {
        return "DecHeadType{" +
                "seqNo='" + seqNo + '\'' +
                ", ieFlag='" + ieFlag + '\'' +
                ", type='" + type + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", agentName='" + agentName + '\'' +
                ", apprNo='" + apprNo + '\'' +
                ", billNo='" + billNo + '\'' +
                ", contrNo='" + contrNo + '\'' +
                ", customMaster='" + customMaster + '\'' +
                ", cutMode='" + cutMode + '\'' +
                ", distinatePort='" + distinatePort + '\'' +
                ", feeCurr='" + feeCurr + '\'' +
                ", feeMark='" + feeMark + '\'' +
                ", feeRate='" + feeRate + '\'' +
                ", grossWet='" + grossWet + '\'' +
                ", ieDate='" + ieDate + '\'' +
                ", iePort='" + iePort + '\'' +
                ", insurCurr='" + insurCurr + '\'' +
                ", insurMark='" + insurMark + '\'' +
                ", insurRate='" + insurRate + '\'' +
                ", licenseNo='" + licenseNo + '\'' +
                ", manualNo='" + manualNo + '\'' +
                ", netWt='" + netWt + '\'' +
                ", noteS='" + noteS + '\'' +
                ", otherCurr='" + otherCurr + '\'' +
                ", otherMark='" + otherMark + '\'' +
                ", otherRate='" + otherRate + '\'' +
                ", ownerCode='" + ownerCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", packNo='" + packNo + '\'' +
                ", tradeCode='" + tradeCode + '\'' +
                ", tradeCountry='" + tradeCountry + '\'' +
                ", tradeMode='" + tradeMode + '\'' +
                ", tradeName='" + tradeName + '\'' +
                ", trafMode='" + trafMode + '\'' +
                ", trafName='" + trafName + '\'' +
                ", transMode='" + transMode + '\'' +
                ", wrapType='" + wrapType + '\'' +
                ", entryId='" + entryId + '\'' +
                ", preEntryId='" + preEntryId + '\'' +
                ", ediId='" + ediId + '\'' +
                ", risk='" + risk + '\'' +
                ", copName='" + copName + '\'' +
                ", copCode='" + copCode + '\'' +
                ", entryType='" + entryType + '\'' +
                ", pDate='" + pDate + '\'' +
                ", typistNo='" + typistNo + '\'' +
                ", inputerName='" + inputerName + '\'' +
                ", partenerID='" + partenerID + '\'' +
                ", tgdNo='" + tgdNo + '\'' +
                ", dataSource='" + dataSource + '\'' +
                ", declTrnRel='" + declTrnRel + '\'' +
                ", chkSurety='" + chkSurety + '\'' +
                ", billType='" + billType + '\'' +
                ", copCodeScc='" + copCodeScc + '\'' +
                ", ownerCodeScc='" + ownerCodeScc + '\'' +
                ", agentCodeScc='" + agentCodeScc + '\'' +
                ", tradeCoScc='" + tradeCoScc + '\'' +
                ", promiseItmes='" + promiseItmes + '\'' +
                ", tradeAreaCode='" + tradeAreaCode + '\'' +
                ", checkFlow='" + checkFlow + '\'' +
                ", taxAaminMark='" + taxAaminMark + '\'' +
                ", markNo='" + markNo + '\'' +
                ", despPortCode='" + despPortCode + '\'' +
                ", entyPortCode='" + entyPortCode + '\'' +
                ", goodsPlace='" + goodsPlace + '\'' +
                ", blNo='" + blNo + '\'' +
                ", inspOrgCode='" + inspOrgCode + '\'' +
                ", specDeclFlag='" + specDeclFlag + '\'' +
                ", purpOrgCode='" + purpOrgCode + '\'' +
                ", despDate='" + despDate + '\'' +
                ", cmplDschrgDt='" + cmplDschrgDt + '\'' +
                ", correlationReasonFlag='" + correlationReasonFlag + '\'' +
                ", vsaOrgCode='" + vsaOrgCode + '\'' +
                ", origBoxFlag='" + origBoxFlag + '\'' +
                ", declareName='" + declareName + '\'' +
                ", noOtherPack='" + noOtherPack + '\'' +
                ", orgCode='" + orgCode + '\'' +
                ", overseasConsignorCode='" + overseasConsignorCode + '\'' +
                ", overseasConsignorCname='" + overseasConsignorCname + '\'' +
                ", overseasConsignorEname='" + overseasConsignorEname + '\'' +
                ", overseasConsignorAddr='" + overseasConsignorAddr + '\'' +
                ", overseasConsigneeCode='" + overseasConsigneeCode + '\'' +
                ", overseasConsigneeEname='" + overseasConsigneeEname + '\'' +
                ", domesticConsigneeEname='" + domesticConsigneeEname + '\'' +
                ", correlationNo='" + correlationNo + '\'' +
                ", ediRemark2='" + ediRemark2 + '\'' +
                ", ediRemark='" + ediRemark + '\'' +
                ", tradeCiqCode='" + tradeCiqCode + '\'' +
                ", ownerCiqCode='" + ownerCiqCode + '\'' +
                ", declCiqCode='" + declCiqCode + '\'' +
                //", contaCount='" + contaCount + '\'' +
                '}';
    }

    /**
     * 获取seqNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getSeqNo() {
        return seqNo;
    }

    /**
     * 设置seqNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setSeqNo(String value) {
        this.seqNo = value;
    }

    /**
     * 获取ieFlag属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getIEFlag() {
        return ieFlag;
    }

    /**
     * 设置ieFlag属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setIEFlag(String value) {
        this.ieFlag = value;
    }

    /**
     * 获取type属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getType() {
        return type;
    }

    /**
     * 设置type属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setType(String value) {
        this.type = value;
    }

    /**
     * 获取agentCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getAgentCode() {
        return agentCode;
    }

    /**
     * 设置agentCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setAgentCode(String value) {
        this.agentCode = value;
    }

    /**
     * 获取agentName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getAgentName() {
        return agentName;
    }

    /**
     * 设置agentName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setAgentName(String value) {
        this.agentName = value;
    }

    /**
     * 获取apprNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getApprNo() {
        return apprNo;
    }

    /**
     * 设置apprNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setApprNo(String value) {
        this.apprNo = value;
    }

    /**
     * 获取billNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getBillNo() {
        return billNo;
    }

    /**
     * 设置billNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setBillNo(String value) {
        this.billNo = value;
    }

    /**
     * 获取contrNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getContrNo() {
        return contrNo;
    }

    /**
     * 设置contrNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setContrNo(String value) {
        this.contrNo = value;
    }

    /**
     * 获取customMaster属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCustomMaster() {
        return customMaster;
    }

    /**
     * 设置customMaster属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCustomMaster(String value) {
        this.customMaster = value;
    }

    /**
     * 获取cutMode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCutMode() {
        return cutMode;
    }

    /**
     * 设置cutMode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCutMode(String value) {
        this.cutMode = value;
    }

    /**
     * 获取distinatePort属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDistinatePort() {
        return distinatePort;
    }

    /**
     * 设置distinatePort属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDistinatePort(String value) {
        this.distinatePort = value;
    }

    /**
     * 获取feeCurr属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getFeeCurr() {
        return feeCurr;
    }

    /**
     * 设置feeCurr属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setFeeCurr(String value) {
        this.feeCurr = value;
    }

    /**
     * 获取feeMark属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getFeeMark() {
        return feeMark;
    }

    /**
     * 设置feeMark属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setFeeMark(String value) {
        this.feeMark = value;
    }

    /**
     * 获取feeRate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getFeeRate() {
        return feeRate == null ? "0" : feeRate.trim().equals("") ? "0" : feeRate;
    }

    /**
     * 设置feeRate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setFeeRate(String value) {
        this.feeRate = value;
    }

    /**
     * 获取grossWet属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getGrossWet() {
        return grossWet == null ? "0" : grossWet.trim().equals("") ? "0" : grossWet;
    }

    /**
     * 设置grossWet属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setGrossWet(String value) {
        this.grossWet = value;
    }

    /**
     * 获取ieDate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getIEDate() {
        return ieDate == null ? null : "".equals(ieDate.trim()) ? null : ieDate;
    }

    /**
     * 设置ieDate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setIEDate(String value) {
        this.ieDate = value;
    }

    /**
     * 获取iePort属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getIEPort() {
        return iePort;
    }

    /**
     * 设置iePort属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setIEPort(String value) {
        this.iePort = value;
    }

    /**
     * 获取insurCurr属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getInsurCurr() {
        return insurCurr;
    }

    /**
     * 设置insurCurr属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setInsurCurr(String value) {
        this.insurCurr = value;
    }

    /**
     * 获取insurMark属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getInsurMark() {
        return insurMark;
    }

    /**
     * 设置insurMark属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setInsurMark(String value) {
        this.insurMark = value;
    }

    /**
     * 获取insurRate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getInsurRate() {
        return insurRate == null ? "0" : insurRate.trim().equals("") ? "0" : insurRate;
    }

    /**
     * 设置insurRate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setInsurRate(String value) {
        this.insurRate = value;
    }

    /**
     * 获取licenseNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getLicenseNo() {
        return licenseNo;
    }

    /**
     * 设置licenseNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setLicenseNo(String value) {
        this.licenseNo = value;
    }

    /**
     * 获取manualNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getManualNo() {
        return manualNo;
    }

    /**
     * 设置manualNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setManualNo(String value) {
        this.manualNo = value;
    }

    /**
     * 获取netWt属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getNetWt() {
        return netWt == null ? "0" : netWt.trim().equals("") ? "0" : netWt;
    }

    /**
     * 设置netWt属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setNetWt(String value) {
        this.netWt = value;
    }

    /**
     * 获取noteS属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getNoteS() {
        return noteS;
    }

    /**
     * 设置noteS属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setNoteS(String value) {
        this.noteS = value;
    }

    /**
     * 获取otherCurr属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOtherCurr() {
        return otherCurr;
    }

    /**
     * 设置otherCurr属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOtherCurr(String value) {
        this.otherCurr = value;
    }

    /**
     * 获取otherMark属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOtherMark() {
        return otherMark;
    }

    /**
     * 设置otherMark属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOtherMark(String value) {
        this.otherMark = value;
    }

    /**
     * 获取otherRate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOtherRate() {
        return otherRate == null ? "0" : otherRate.trim().equals("") ? "0" : otherRate;
    }

    /**
     * 设置otherRate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOtherRate(String value) {
        this.otherRate = value;
    }

    /**
     * 获取ownerCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOwnerCode() {
        return ownerCode;
    }

    /**
     * 设置ownerCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOwnerCode(String value) {
        this.ownerCode = value;
    }

    /**
     * 获取ownerName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOwnerName() {
        return ownerName;
    }

    /**
     * 设置ownerName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOwnerName(String value) {
        this.ownerName = value;
    }

    /**
     * 获取packNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPackNo() {
        return packNo == null ? "0" : packNo.trim().equals("") ? "0" : packNo;
    }

    /**
     * 设置packNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPackNo(String value) {
        this.packNo = value;
    }

    /**
     * 获取tradeCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeCode() {
        return tradeCode;
    }

    /**
     * 设置tradeCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeCode(String value) {
        this.tradeCode = value;
    }

    /**
     * 获取tradeCountry属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeCountry() {
        return tradeCountry;
    }

    /**
     * 设置tradeCountry属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeCountry(String value) {
        this.tradeCountry = value;
    }

    /**
     * 获取tradeMode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeMode() {
        return tradeMode;
    }

    /**
     * 设置tradeMode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeMode(String value) {
        this.tradeMode = value;
    }

    /**
     * 获取tradeName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeName() {
        return tradeName;
    }

    /**
     * 设置tradeName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeName(String value) {
        this.tradeName = value;
    }

    /**
     * 获取trafMode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTrafMode() {
        return trafMode;
    }

    /**
     * 设置trafMode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTrafMode(String value) {
        this.trafMode = value;
    }

    /**
     * 获取trafName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTrafName() {
        return trafName;
    }

    /**
     * 设置trafName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTrafName(String value) {
        this.trafName = value;
    }

    /**
     * 获取transMode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTransMode() {
        return transMode;
    }

    /**
     * 设置transMode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTransMode(String value) {
        this.transMode = value;
    }

    /**
     * 获取wrapType属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getWrapType() {
        return wrapType;
    }

    /**
     * 设置wrapType属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setWrapType(String value) {
        this.wrapType = value;
    }

    /**
     * 获取entryId属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEntryId() {
        return entryId;
    }

    /**
     * 设置entryId属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEntryId(String value) {
        this.entryId = value;
    }

    /**
     * 获取preEntryId属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPreEntryId() {
        return preEntryId;
    }

    /**
     * 设置preEntryId属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPreEntryId(String value) {
        this.preEntryId = value;
    }

    /**
     * 获取ediId属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEdiId() {
        return ediId;
    }

    /**
     * 设置ediId属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEdiId(String value) {
        this.ediId = value;
    }

    /**
     * 获取risk属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getRisk() {
        return risk;
    }

    /**
     * 设置risk属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setRisk(String value) {
        this.risk = value;
    }

    /**
     * 获取copName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCopName() {
        return copName;
    }

    /**
     * 设置copName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCopName(String value) {
        this.copName = value;
    }

    /**
     * 获取copCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCopCode() {
        return copCode;
    }

    /**
     * 设置copCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCopCode(String value) {
        this.copCode = value;
    }

    /**
     * 获取entryType属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEntryType() {
        return entryType;
    }

    /**
     * 设置entryType属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEntryType(String value) {
        this.entryType = value;
    }

    /**
     * 获取pDate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPDate() {
        return pDate == null ? null : "".equals(pDate.trim()) ? null : pDate;
    }

    /**
     * 设置pDate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPDate(String value) {
        this.pDate = value;
    }

    /**
     * 获取typistNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTypistNo() {
        return typistNo;
    }

    /**
     * 设置typistNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTypistNo(String value) {
        this.typistNo = value;
    }

    /**
     * 获取inputerName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getInputerName() {
        return inputerName;
    }

    /**
     * 设置inputerName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setInputerName(String value) {
        this.inputerName = value;
    }

    /**
     * 获取partenerID属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPartenerID() {
        return partenerID;
    }

    /**
     * 设置partenerID属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPartenerID(String value) {
        this.partenerID = value;
    }

    /**
     * 获取tgdNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTgdNo() {
        return tgdNo;
    }

    /**
     * 设置tgdNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTgdNo(String value) {
        this.tgdNo = value;
    }

    /**
     * 获取dataSource属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDataSource() {
        return dataSource;
    }

    /**
     * 设置dataSource属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDataSource(String value) {
        this.dataSource = value;
    }

    /**
     * 获取declTrnRel属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDeclTrnRel() {
        return declTrnRel;
    }

    /**
     * 设置declTrnRel属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDeclTrnRel(String value) {
        this.declTrnRel = value;
    }

    /**
     * 获取chkSurety属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getChkSurety() {
        return chkSurety;
    }

    /**
     * 设置chkSurety属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setChkSurety(String value) {
        this.chkSurety = value;
    }

    /**
     * 获取billType属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getBillType() {
        return billType;
    }

    /**
     * 设置billType属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setBillType(String value) {
        this.billType = value;
    }

    /**
     * 获取copCodeScc属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCopCodeScc() {
        return copCodeScc;
    }

    /**
     * 设置copCodeScc属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCopCodeScc(String value) {
        this.copCodeScc = value;
    }

    /**
     * 获取ownerCodeScc属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOwnerCodeScc() {
        return ownerCodeScc;
    }

    /**
     * 设置ownerCodeScc属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOwnerCodeScc(String value) {
        this.ownerCodeScc = value;
    }

    /**
     * 获取agentCodeScc属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getAgentCodeScc() {
        return agentCodeScc;
    }

    /**
     * 设置agentCodeScc属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setAgentCodeScc(String value) {
        this.agentCodeScc = value;
    }

    /**
     * 获取tradeCoScc属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeCoScc() {
        return tradeCoScc;
    }

    /**
     * 设置tradeCoScc属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeCoScc(String value) {
        this.tradeCoScc = value;
    }

    /**
     * 获取promiseItmes属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPromiseItmes() {
        return promiseItmes;
    }

    /**
     * 设置promiseItmes属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPromiseItmes(String value) {
        this.promiseItmes = value;
    }

    /**
     * 获取tradeAreaCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeAreaCode() {
        return tradeAreaCode;
    }

    /**
     * 设置tradeAreaCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeAreaCode(String value) {
        this.tradeAreaCode = value;
    }

    /**
     * 获取checkFlow属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCheckFlow() {
        return checkFlow;
    }

    /**
     * 设置checkFlow属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCheckFlow(String value) {
        this.checkFlow = value;
    }

    /**
     * 获取taxAaminMark属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTaxAaminMark() {
        return taxAaminMark;
    }

    /**
     * 设置taxAaminMark属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTaxAaminMark(String value) {
        this.taxAaminMark = value;
    }

    /**
     * 获取markNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getMarkNo() {
        return markNo;
    }

    /**
     * 设置markNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setMarkNo(String value) {
        this.markNo = value;
    }

    /**
     * 获取despPortCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDespPortCode() {
        return despPortCode;
    }

    /**
     * 设置despPortCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDespPortCode(String value) {
        this.despPortCode = value;
    }

    /**
     * 获取entyPortCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEntyPortCode() {
        return entyPortCode;
    }

    /**
     * 设置entyPortCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEntyPortCode(String value) {
        this.entyPortCode = value;
    }

    /**
     * 获取goodsPlace属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getGoodsPlace() {
        return goodsPlace;
    }

    /**
     * 设置goodsPlace属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setGoodsPlace(String value) {
        this.goodsPlace = value;
    }

    /**
     * 获取blNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getBLNo() {
        return blNo;
    }

    /**
     * 设置blNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setBLNo(String value) {
        this.blNo = value;
    }

    /**
     * 获取inspOrgCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getInspOrgCode() {
        return inspOrgCode;
    }

    /**
     * 设置inspOrgCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setInspOrgCode(String value) {
        this.inspOrgCode = value;
    }

    /**
     * 获取specDeclFlag属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getSpecDeclFlag() {
        return specDeclFlag;
    }

    /**
     * 设置specDeclFlag属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setSpecDeclFlag(String value) {
        this.specDeclFlag = value;
    }

    /**
     * 获取purpOrgCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getPurpOrgCode() {
        return purpOrgCode;
    }

    /**
     * 设置purpOrgCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setPurpOrgCode(String value) {
        this.purpOrgCode = value;
    }

    /**
     * 获取despDate属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDespDate() {
        return despDate == null ? null : "".equals(despDate.trim()) ? null : despDate;
    }

    /**
     * 设置despDate属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDespDate(String value) {
        this.despDate = value;
    }

    /**
     * 获取cmplDschrgDt属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCmplDschrgDt() {
        return cmplDschrgDt;
    }

    /**
     * 设置cmplDschrgDt属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCmplDschrgDt(String value) {
        this.cmplDschrgDt = value;
    }

    /**
     * 获取correlationReasonFlag属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCorrelationReasonFlag() {
        return correlationReasonFlag;
    }

    /**
     * 设置correlationReasonFlag属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCorrelationReasonFlag(String value) {
        this.correlationReasonFlag = value;
    }

    /**
     * 获取vsaOrgCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getVsaOrgCode() {
        return vsaOrgCode;
    }

    /**
     * 设置vsaOrgCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setVsaOrgCode(String value) {
        this.vsaOrgCode = value;
    }

    /**
     * 获取origBoxFlag属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOrigBoxFlag() {
        return origBoxFlag;
    }

    /**
     * 设置origBoxFlag属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOrigBoxFlag(String value) {
        this.origBoxFlag = value;
    }

    /**
     * 获取declareName属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDeclareName() {
        return declareName;
    }

    /**
     * 设置declareName属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDeclareName(String value) {
        this.declareName = value;
    }

    /**
     * 获取noOtherPack属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getNoOtherPack() {
        return noOtherPack;
    }

    /**
     * 设置noOtherPack属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setNoOtherPack(String value) {
        this.noOtherPack = value;
    }

    /**
     * 获取orgCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOrgCode() {
        return orgCode;
    }

    /**
     * 设置orgCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOrgCode(String value) {
        this.orgCode = value;
    }

    /**
     * 获取overseasConsignorCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsignorCode() {
        return overseasConsignorCode;
    }

    /**
     * 设置overseasConsignorCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsignorCode(String value) {
        this.overseasConsignorCode = value;
    }

    /**
     * 获取overseasConsignorCname属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsignorCname() {
        return overseasConsignorCname;
    }

    /**
     * 设置overseasConsignorCname属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsignorCname(String value) {
        this.overseasConsignorCname = value;
    }

    /**
     * 获取overseasConsignorEname属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsignorEname() {
        return overseasConsignorEname;
    }

    /**
     * 设置overseasConsignorEname属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsignorEname(String value) {
        this.overseasConsignorEname = value;
    }

    /**
     * 获取overseasConsignorAddr属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsignorAddr() {
        return overseasConsignorAddr;
    }

    /**
     * 设置overseasConsignorAddr属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsignorAddr(String value) {
        this.overseasConsignorAddr = value;
    }

    /**
     * 获取overseasConsigneeCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsigneeCode() {
        return overseasConsigneeCode;
    }

    /**
     * 设置overseasConsigneeCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsigneeCode(String value) {
        this.overseasConsigneeCode = value;
    }

    /**
     * 获取overseasConsigneeEname属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOverseasConsigneeEname() {
        return overseasConsigneeEname;
    }

    /**
     * 设置overseasConsigneeEname属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOverseasConsigneeEname(String value) {
        this.overseasConsigneeEname = value;
    }

    /**
     * 获取domesticConsigneeEname属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDomesticConsigneeEname() {
        return domesticConsigneeEname;
    }

    /**
     * 设置domesticConsigneeEname属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDomesticConsigneeEname(String value) {
        this.domesticConsigneeEname = value;
    }

    /**
     * 获取correlationNo属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getCorrelationNo() {
        return correlationNo;
    }

    /**
     * 设置correlationNo属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setCorrelationNo(String value) {
        this.correlationNo = value;
    }

    /**
     * 获取ediRemark2属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEdiRemark2() {
        return ediRemark2;
    }

    /**
     * 设置ediRemark2属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEdiRemark2(String value) {
        this.ediRemark2 = value;
    }

    /**
     * 获取ediRemark属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getEdiRemark() {
        return ediRemark;
    }

    /**
     * 设置ediRemark属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setEdiRemark(String value) {
        this.ediRemark = value;
    }

    /**
     * 获取tradeCiqCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getTradeCiqCode() {
        return tradeCiqCode;
    }

    /**
     * 设置tradeCiqCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setTradeCiqCode(String value) {
        this.tradeCiqCode = value;
    }

    /**
     * 获取ownerCiqCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getOwnerCiqCode() {
        return ownerCiqCode;
    }

    /**
     * 设置ownerCiqCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setOwnerCiqCode(String value) {
        this.ownerCiqCode = value;
    }

    /**
     * 获取declCiqCode属性的值。
     *
     * @return possible object is
     * {@link String }
     */
    public String getDeclCiqCode() {
        return declCiqCode;
    }

    /**
     * 设置declCiqCode属性的值。
     *
     * @param value allowed object is
     *              {@link String }
     */
    public void setDeclCiqCode(String value) {
        this.declCiqCode = value;
    }

    public String getContaCount() {
        return StringUtils.isEmpty(contaCount) ? "0" : contaCount;
    }

    public void setContaCount(String contaCount) {
        this.contaCount = contaCount;
    }
}
