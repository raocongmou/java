package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author x
 * @since 2021-05-12
 */

@TableName("dec_head")
public class DecHeadEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("entryId")
    private String entryId;

    /**
     * 数据中心统一编号(唯一标识一票报关单。首次导入传空值，由系统自动生成并返回客户端。)
     */
    @TableField("seqNo")
    private String seqNo;

    /**
     * 申报单位代码
     */
    @TableField("agentCode")
    private String agentCode;

    /**
     * 申报单位名称
     */
    @TableField("agentName")
    private String agentName;

    /**
     * 批准文号
     */
    @TableField("apprNo")
    private String apprNo;

    /**
     * 提单号
     */
    @TableField("billNo")
    private String billNo;

    /**
     * 合同号
     */
    @TableField("contrNo")
    private String contrNo;

    /**
     * 录入单位代码
     */
    @TableField("copCode")
    private String copCode;

    /**
     * 录入单位名称
     */
    @TableField("copName")
    private String copName;

    /**
     * 主管海关（申报地海关）
     */
    @TableField("customMaster")
    private String customMaster;

    /**
     * 征免性质
     */
    @TableField("cutMode")
    private String cutMode;

    /**
     * 数据来源(空值，预留字段)
     */
    @TableField("dataSource")
    private String dataSource;

    /**
     * 报关/转关关系标志(0：一般报关单；1：转关提前报关单)
     */
    @TableField("declTrnRel")
    private String declTrnRel;

    /**
     * 申报单位检验检疫编码
     */
    @TableField("declCiqCode")
    private String declCiqCode;

    /**
     * 经停港/指运港
     */
    @TableField("distinatePort")
    private String distinatePort;

    /**
     * 报关标志(1：普通报关 ;3：北方转关提前;5：南方转关提前;6：普通报关，运输工具名称以'O'开头，南方H2000直转)
     */
    @TableField("ediId")
    private String ediId;

    /**
     * 报关单类型(0普通报关单，L为带报关单清单的报关单，W无纸报关类型，D既是清单又是无纸报关的情况，M：无纸化通关)
     */
    @TableField("entryType")
    private String entryType;

    /**
     * 入境口岸代码【货物从运输工具卸离的第一个境内口岸】
     */
    @TableField("entyPortCode")
    private String entyPortCode;

    /**
     * 运费币制
     */
    @TableField("feeCurr")
    private String feeCurr;

    /**
     * 运费标志
     */
    @TableField("feeMark")
    private String feeMark;

    /**
     * 运费／率
     */
    @TableField("feeRate")
    private Double feeRate;

    /**
     * 毛重
     */
    @TableField("grossWet")
    private Double grossWet;

    /**
     * 进出口日期
     */
    @TableField("iEDate")
    private Date iEDate;

    /**
     * 进出口标志。“I”：进口。“E”：出口
     */
    @TableField("iEFlag")
    private String iEFlag;

    /**
     * 进出境关别(需要代码转换)
     */
    @TableField("iEPort")
    private String iEPort;

    /**
     * 录入员名称(导入暂存时，必填)
     */
    @TableField("inputerName")
    private String inputerName;

    /**
     * 保险费币制
     */
    @TableField("insurCurr")
    private String insurCurr;

    /**
     * 保险费标记
     */
    @TableField("insurMark")
    private String insurMark;

    /**
     * 保险费／率
     */
    @TableField("insurRate")
    private Double insurRate;

    /**
     * 许可证编号
     */
    @TableField("licenseNo")
    private String licenseNo;

    /**
     * 备案号
     */
    @TableField("manualNo")
    private String manualNo;

    /**
     * 净重
     */
    @TableField("netWt")
    private Double netWt;

    /**
     * 备注
     */
    @TableField("noteS")
    private String noteS;

    /**
     * 杂费币制
     */
    @TableField("otherCurr")
    private String otherCurr;

    /**
     * 杂费标志
     */
    @TableField("otherMark")
    private String otherMark;

    /**
     * 杂费／率
     */
    @TableField("otherRate")
    private Double otherRate;

    /**
     * 消费使用/生产销售单位代码
     */
    @TableField("ownerCode")
    private String ownerCode;

    /**
     * 消费使用/生产销售单位名称
     */
    @TableField("ownerName")
    private String ownerName;

    /**
     * 件数
     */
    @TableField("packNo")
    private Integer packNo;

    /**
     * 申报人姓名
     */
    @TableField("partenerID")
    private String partenerID;

    /**
     * 打印日期
     */
    @TableField("pDate")
    private Date pDate;

    /**
     * 预录入编号
     */
    @TableField("preEntryId")
    private String preEntryId;

    /**
     * 风险评估参数
     */
    private String risk;

    /**
     * 关联单据号(空值，预留字段)
     */
    @TableField("tgdNo")
    private String tgdNo;

    /**
     * 启运国/运抵国（（进口：起运国；出口：运抵国））
     */
    @TableField("tradeCountry")
    private String tradeCountry;

    /**
     * 监管方式
     */
    @TableField("tradeMode")
    private String tradeMode;

    /**
     * 境内收发货人编号(私有通道导入时，必填)
     */
    @TableField("tradeCode")
    private String tradeCode;

    /**
     * 境内收发货人名称(私有通道导入时，必填)
     */
    @TableField("tradeName")
    private String tradeName;

    /**
     * 运输方式代码
     */
    @TableField("trafMode")
    private String trafMode;

    /**
     * 运输工具代码及名称
     */
    @TableField("trafName")
    private String trafName;

    /**
     * 成交方式
     */
    @TableField("transMode")
    private String transMode;

    /**
     * 单据类型(decType)
     */
    private String type;

    /**
     * 录入员IC卡号
     */
    @TableField("typistNo")
    private String typistNo;

    /**
     * 包装类型
     */
    @TableField("wrapType")
    private String wrapType;

    /**
     * 担保验放:1:是；0否
     */
    @TableField("chkSurety")
    private String chkSurety;

    /**
     * 备案清单类型
     */
    @TableField("billType")
    private String billType;

    /**
     * 录入单位统一编码
     */
    @TableField("copCodeScc")
    private String copCodeScc;

    /**
     * 收发货人统一编码
     */
    @TableField("tradeCoScc")
    private String tradeCoScc;

    /**
     * 申报代码统一编码
     */
    @TableField("agentCodeScc")
    private String agentCodeScc;

    /**
     * 消费使用/生产销售单位单位统一编码
     */
    @TableField("ownerCodeScc")
    private String ownerCodeScc;

    /**
     * 承诺事项(1勾选 0-未选 9-空)  (第一位特殊关系确认;第二位价格影响确认;第三位支付特许权使用费确认)
     */
    @TableField("promisItems")
    private String promisItems;

    /**
     * 贸易国别
     */
    @TableField("tradeAreaCode")
    private String tradeAreaCode;

    /**
     * 查验分流
     */
    @TableField("checkFlow")
    private String checkFlow;

    /**
     * 税收征管标记：0-无 1-有
     */
    @TableField("taxAaminMark")
    private String taxAaminMark;

    /**
     * 标记唛码 - 标记及号码【本批货物的标记和号码】
     */
    @TableField("markNo")
    private String markNo;

    /**
     * 启运港代码- 启运港代码【本批货物的启运口岸】
     */
    @TableField("despPortCode")
    private String despPortCode;

    /**
     * 存放地点(货物存放地点【报检时货物的存放地点】)
     */
    @TableField("goodsPlace")
    private String goodsPlace;

    /**
     * B/L号 - 提货单号【本批货物的提货单或出库单号码】
     */
    @TableField("bLNo")
    private String bLNo;

    /**
     * 口岸检验检疫机关-施检机构【对本批货物实施检验检疫的机构】
     */
    @TableField("inspOrgCode")
    private String inspOrgCode;

    /**
     * 特种业务标识
     */
    @TableField("specDeclFlag")
    private String specDeclFlag;

    /**
     * 目的地检验检疫机关 - 目的机构代码【入境货物流向的目的地检验检疫机构】
     */
    @TableField("purpOrgCode")
    private String purpOrgCode;

    /**
     * 启运日期  - 发货日期【本批拟发货的日期】
     */
    @TableField("despDate")
    private Date despDate;

    /**
     * 卸毕日期 -  卸毕日期【本批货物全部卸离运输工具的日期】
     */
    @TableField("cmplDschrgDt")
    private Date cmplDschrgDt;

    /**
     * 关联理由 - 【关联报检号的关联理由】
     */
    @TableField("correlationReasonFlag")
    private String correlationReasonFlag;

    /**
     * 领证机关
     */
    @TableField("vsaOrgCode")
    private String vsaOrgCode;

    /**
     * 原集装箱标识 - 入境原集装箱装载直接到目的机构，【1：是；0：否】
     */
    @TableField("origBoxFlag")
    private String origBoxFlag;

    /**
     * 申报人员姓名
     */
    @TableField("declareName")
    private String declareName;

    /**
     * 无其他包装 -  勾选 0-未选，有其他包装；1：选中，无其他包装。
     */
    @TableField("noOtherPack")
    private String noOtherPack;

    /**
     * 检验检疫受理机关 -
     */
    @TableField("orgCode")
    private String orgCode;

    /**
     * 境外发货人代码 -
     */
    @TableField("overseasConsignorCode")
    private String overseasConsignorCode;

    /**
     * 境外收发货人名称
     */
    @TableField("overseasConsignorCname")
    private String overseasConsignorCname;

    /**
     * 境外发货人名称（外文）
     */
    @TableField("overseasConsignorEname")
    private String overseasConsignorEname;

    /**
     * 境外收发货人地址
     */
    @TableField("overseasConsignorAddr")
    private String overseasConsignorAddr;

    /**
     * 境外收货人编码
     */
    @TableField("overseasConsigneeCode")
    private String overseasConsigneeCode;

    /**
     * 境外收货人名称(外文)
     */
    @TableField("overseasConsigneeEname")
    private String overseasConsigneeEname;

    /**
     * 境内收发货人名称（外文）
     */
    @TableField("domesticConsigneeEname")
    private String domesticConsigneeEname;

    /**
     * 关联号码
     */
    @TableField("correlationNo")
    private String correlationNo;

    /**
     * EDI申报备注
     */
    @TableField("ediRemark")
    private String ediRemark;

    /**
     * EDI申报备注2
     */
    @TableField("ediRemark2")
    private String ediRemark2;

    /**
     * 境内收发货人检验检疫编码
     */
    @TableField("tradeCiqCode")
    private String tradeCiqCode;

    /**
     * 消费使用/生产销售单位检验检疫编码
     */
    @TableField("ownerCiqCode")
    private String ownerCiqCode;

    @TableField("dDate")
    private Date dDate;

    @TableField("voyageNo")
    private String voyageNo;

    @TableField("contaCount")
    private Integer contaCount;

    @TableField("modifyDate")
    private Date modifyDate;

    @TableField(exist = false)
    private List<DecListEntity> itemDetails;
    @TableField(exist = false)
    private List<DecContainerEntity> itemContainers;
    @TableField(exist = false)
    private List<DecResultEntity> itemResults;

    @Override
    public String toString() {
        return "DecHeadEntity{" +
                "entryId='" + entryId + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", agentCode='" + agentCode + '\'' +
                ", agentName='" + agentName + '\'' +
                ", apprNo='" + apprNo + '\'' +
                ", billNo='" + billNo + '\'' +
                ", contrNo='" + contrNo + '\'' +
                ", copCode='" + copCode + '\'' +
                ", copName='" + copName + '\'' +
                ", customMaster='" + customMaster + '\'' +
                ", cutMode='" + cutMode + '\'' +
                ", dataSource='" + dataSource + '\'' +
                ", declTrnRel='" + declTrnRel + '\'' +
                ", declCiqCode='" + declCiqCode + '\'' +
                ", distinatePort='" + distinatePort + '\'' +
                ", ediId='" + ediId + '\'' +
                ", entryType='" + entryType + '\'' +
                ", entyPortCode='" + entyPortCode + '\'' +
                ", feeCurr='" + feeCurr + '\'' +
                ", feeMark='" + feeMark + '\'' +
                ", feeRate=" + feeRate +
                ", grossWet=" + grossWet +
                ", iEDate=" + iEDate +
                ", iEFlag='" + iEFlag + '\'' +
                ", iEPort='" + iEPort + '\'' +
                ", inputerName='" + inputerName + '\'' +
                ", insurCurr='" + insurCurr + '\'' +
                ", insurMark='" + insurMark + '\'' +
                ", insurRate=" + insurRate +
                ", licenseNo='" + licenseNo + '\'' +
                ", manualNo='" + manualNo + '\'' +
                ", netWt=" + netWt +
                ", noteS='" + noteS + '\'' +
                ", otherCurr='" + otherCurr + '\'' +
                ", otherMark='" + otherMark + '\'' +
                ", otherRate=" + otherRate +
                ", ownerCode='" + ownerCode + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", packNo=" + packNo +
                ", partenerID='" + partenerID + '\'' +
                ", pDate=" + pDate +
                ", preEntryId='" + preEntryId + '\'' +
                ", risk='" + risk + '\'' +
                ", tgdNo='" + tgdNo + '\'' +
                ", tradeCountry='" + tradeCountry + '\'' +
                ", tradeMode='" + tradeMode + '\'' +
                ", tradeCode='" + tradeCode + '\'' +
                ", tradeName='" + tradeName + '\'' +
                ", trafMode='" + trafMode + '\'' +
                ", trafName='" + trafName + '\'' +
                ", transMode='" + transMode + '\'' +
                ", type='" + type + '\'' +
                ", typistNo='" + typistNo + '\'' +
                ", wrapType='" + wrapType + '\'' +
                ", chkSurety='" + chkSurety + '\'' +
                ", billType='" + billType + '\'' +
                ", copCodeScc='" + copCodeScc + '\'' +
                ", tradeCoScc='" + tradeCoScc + '\'' +
                ", agentCodeScc='" + agentCodeScc + '\'' +
                ", ownerCodeScc='" + ownerCodeScc + '\'' +
                ", promisItems='" + promisItems + '\'' +
                ", tradeAreaCode='" + tradeAreaCode + '\'' +
                ", checkFlow='" + checkFlow + '\'' +
                ", taxAaminMark='" + taxAaminMark + '\'' +
                ", markNo='" + markNo + '\'' +
                ", despPortCode='" + despPortCode + '\'' +
                ", goodsPlace='" + goodsPlace + '\'' +
                ", bLNo='" + bLNo + '\'' +
                ", inspOrgCode='" + inspOrgCode + '\'' +
                ", specDeclFlag='" + specDeclFlag + '\'' +
                ", purpOrgCode='" + purpOrgCode + '\'' +
                ", despDate=" + despDate +
                ", cmplDschrgDt=" + cmplDschrgDt +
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
                ", ediRemark='" + ediRemark + '\'' +
                ", ediRemark2='" + ediRemark2 + '\'' +
                ", tradeCiqCode='" + tradeCiqCode + '\'' +
                ", ownerCiqCode='" + ownerCiqCode + '\'' +
                ", dDate=" + dDate +
                ", voyageNo='" + voyageNo + '\'' +
                ", contaCount=" + contaCount +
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

    public String getApprNo() {
        return apprNo;
    }

    public void setApprNo(String apprNo) {
        this.apprNo = apprNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getContrNo() {
        return contrNo;
    }

    public void setContrNo(String contrNo) {
        this.contrNo = contrNo;
    }

    public String getCopCode() {
        return copCode;
    }

    public void setCopCode(String copCode) {
        this.copCode = copCode;
    }

    public String getCopName() {
        return copName;
    }

    public void setCopName(String copName) {
        this.copName = copName;
    }

    public String getCustomMaster() {
        return customMaster;
    }

    public void setCustomMaster(String customMaster) {
        this.customMaster = customMaster;
    }

    public String getCutMode() {
        return cutMode;
    }

    public void setCutMode(String cutMode) {
        this.cutMode = cutMode;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getDeclTrnRel() {
        return declTrnRel;
    }

    public void setDeclTrnRel(String declTrnRel) {
        this.declTrnRel = declTrnRel;
    }

    public String getDeclCiqCode() {
        return declCiqCode;
    }

    public void setDeclCiqCode(String declCiqCode) {
        this.declCiqCode = declCiqCode;
    }

    public String getDistinatePort() {
        return distinatePort;
    }

    public void setDistinatePort(String distinatePort) {
        this.distinatePort = distinatePort;
    }

    public String getEdiId() {
        return ediId;
    }

    public void setEdiId(String ediId) {
        this.ediId = ediId;
    }

    public String getEntryType() {
        return entryType;
    }

    public void setEntryType(String entryType) {
        this.entryType = entryType;
    }

    public String getEntyPortCode() {
        return entyPortCode;
    }

    public void setEntyPortCode(String entyPortCode) {
        this.entyPortCode = entyPortCode;
    }

    public String getFeeCurr() {
        return feeCurr;
    }

    public void setFeeCurr(String feeCurr) {
        this.feeCurr = feeCurr;
    }

    public String getFeeMark() {
        return feeMark;
    }

    public void setFeeMark(String feeMark) {
        this.feeMark = feeMark;
    }

    public Double getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(Double feeRate) {
        this.feeRate = feeRate;
    }

    public Double getGrossWet() {
        return grossWet;
    }

    public void setGrossWet(Double grossWet) {
        this.grossWet = grossWet;
    }

    public Date getiEDate() {
        return iEDate;
    }

    public void setiEDate(Date iEDate) {
        this.iEDate = iEDate;
    }

    public String getiEFlag() {
        return iEFlag;
    }

    public void setiEFlag(String iEFlag) {
        this.iEFlag = iEFlag;
    }

    public String getiEPort() {
        return iEPort;
    }

    public void setiEPort(String iEPort) {
        this.iEPort = iEPort;
    }

    public String getInputerName() {
        return inputerName;
    }

    public void setInputerName(String inputerName) {
        this.inputerName = inputerName;
    }

    public String getInsurCurr() {
        return insurCurr;
    }

    public void setInsurCurr(String insurCurr) {
        this.insurCurr = insurCurr;
    }

    public String getInsurMark() {
        return insurMark;
    }

    public void setInsurMark(String insurMark) {
        this.insurMark = insurMark;
    }

    public Double getInsurRate() {
        return insurRate;
    }

    public void setInsurRate(Double insurRate) {
        this.insurRate = insurRate;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public String getManualNo() {
        return manualNo;
    }

    public void setManualNo(String manualNo) {
        this.manualNo = manualNo;
    }

    public Double getNetWt() {
        return netWt;
    }

    public void setNetWt(Double netWt) {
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

    public String getOtherMark() {
        return otherMark;
    }

    public void setOtherMark(String otherMark) {
        this.otherMark = otherMark;
    }

    public Double getOtherRate() {
        return otherRate;
    }

    public void setOtherRate(Double otherRate) {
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

    public Integer getPackNo() {
        return packNo;
    }

    public void setPackNo(Integer packNo) {
        this.packNo = packNo;
    }

    public String getPartenerID() {
        return partenerID;
    }

    public void setPartenerID(String partenerID) {
        this.partenerID = partenerID;
    }

    public Date getpDate() {
        return pDate;
    }

    public void setpDate(Date pDate) {
        this.pDate = pDate;
    }

    public String getPreEntryId() {
        return preEntryId;
    }

    public void setPreEntryId(String preEntryId) {
        this.preEntryId = preEntryId;
    }

    public String getRisk() {
        return risk;
    }

    public void setRisk(String risk) {
        this.risk = risk;
    }

    public String getTgdNo() {
        return tgdNo;
    }

    public void setTgdNo(String tgdNo) {
        this.tgdNo = tgdNo;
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

    public String getTradeCode() {
        return tradeCode;
    }

    public void setTradeCode(String tradeCode) {
        this.tradeCode = tradeCode;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTypistNo() {
        return typistNo;
    }

    public void setTypistNo(String typistNo) {
        this.typistNo = typistNo;
    }

    public String getWrapType() {
        return wrapType;
    }

    public void setWrapType(String wrapType) {
        this.wrapType = wrapType;
    }

    public String getChkSurety() {
        return chkSurety;
    }

    public void setChkSurety(String chkSurety) {
        this.chkSurety = chkSurety;
    }

    public String getBillType() {
        return billType;
    }

    public void setBillType(String billType) {
        this.billType = billType;
    }

    public String getCopCodeScc() {
        return copCodeScc;
    }

    public void setCopCodeScc(String copCodeScc) {
        this.copCodeScc = copCodeScc;
    }

    public String getTradeCoScc() {
        return tradeCoScc;
    }

    public void setTradeCoScc(String tradeCoScc) {
        this.tradeCoScc = tradeCoScc;
    }

    public String getAgentCodeScc() {
        return agentCodeScc;
    }

    public void setAgentCodeScc(String agentCodeScc) {
        this.agentCodeScc = agentCodeScc;
    }

    public String getOwnerCodeScc() {
        return ownerCodeScc;
    }

    public void setOwnerCodeScc(String ownerCodeScc) {
        this.ownerCodeScc = ownerCodeScc;
    }

    public String getPromisItems() {
        return promisItems;
    }

    public void setPromisItems(String promisItems) {
        this.promisItems = promisItems;
    }

    public String getTradeAreaCode() {
        return tradeAreaCode;
    }

    public void setTradeAreaCode(String tradeAreaCode) {
        this.tradeAreaCode = tradeAreaCode;
    }

    public String getCheckFlow() {
        return checkFlow;
    }

    public void setCheckFlow(String checkFlow) {
        this.checkFlow = checkFlow;
    }

    public String getTaxAaminMark() {
        return taxAaminMark;
    }

    public void setTaxAaminMark(String taxAaminMark) {
        this.taxAaminMark = taxAaminMark;
    }

    public String getMarkNo() {
        return markNo;
    }

    public void setMarkNo(String markNo) {
        this.markNo = markNo;
    }

    public String getDespPortCode() {
        return despPortCode;
    }

    public void setDespPortCode(String despPortCode) {
        this.despPortCode = despPortCode;
    }

    public String getGoodsPlace() {
        return goodsPlace;
    }

    public void setGoodsPlace(String goodsPlace) {
        this.goodsPlace = goodsPlace;
    }

    public String getbLNo() {
        return bLNo;
    }

    public void setbLNo(String bLNo) {
        this.bLNo = bLNo;
    }

    public String getInspOrgCode() {
        return inspOrgCode;
    }

    public void setInspOrgCode(String inspOrgCode) {
        this.inspOrgCode = inspOrgCode;
    }

    public String getSpecDeclFlag() {
        return specDeclFlag;
    }

    public void setSpecDeclFlag(String specDeclFlag) {
        this.specDeclFlag = specDeclFlag;
    }

    public String getPurpOrgCode() {
        return purpOrgCode;
    }

    public void setPurpOrgCode(String purpOrgCode) {
        this.purpOrgCode = purpOrgCode;
    }

    public Date getDespDate() {
        return despDate;
    }

    public void setDespDate(Date despDate) {
        this.despDate = despDate;
    }

    public Date getCmplDschrgDt() {
        return cmplDschrgDt;
    }

    public void setCmplDschrgDt(Date cmplDschrgDt) {
        this.cmplDschrgDt = cmplDschrgDt;
    }

    public String getCorrelationReasonFlag() {
        return correlationReasonFlag;
    }

    public void setCorrelationReasonFlag(String correlationReasonFlag) {
        this.correlationReasonFlag = correlationReasonFlag;
    }

    public String getVsaOrgCode() {
        return vsaOrgCode;
    }

    public void setVsaOrgCode(String vsaOrgCode) {
        this.vsaOrgCode = vsaOrgCode;
    }

    public String getOrigBoxFlag() {
        return origBoxFlag;
    }

    public void setOrigBoxFlag(String origBoxFlag) {
        this.origBoxFlag = origBoxFlag;
    }

    public String getDeclareName() {
        return declareName;
    }

    public void setDeclareName(String declareName) {
        this.declareName = declareName;
    }

    public String getNoOtherPack() {
        return noOtherPack;
    }

    public void setNoOtherPack(String noOtherPack) {
        this.noOtherPack = noOtherPack;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public String getOverseasConsignorCode() {
        return overseasConsignorCode;
    }

    public void setOverseasConsignorCode(String overseasConsignorCode) {
        this.overseasConsignorCode = overseasConsignorCode;
    }

    public String getOverseasConsignorCname() {
        return overseasConsignorCname;
    }

    public void setOverseasConsignorCname(String overseasConsignorCname) {
        this.overseasConsignorCname = overseasConsignorCname;
    }

    public String getOverseasConsignorEname() {
        return overseasConsignorEname;
    }

    public void setOverseasConsignorEname(String overseasConsignorEname) {
        this.overseasConsignorEname = overseasConsignorEname;
    }

    public String getOverseasConsignorAddr() {
        return overseasConsignorAddr;
    }

    public void setOverseasConsignorAddr(String overseasConsignorAddr) {
        this.overseasConsignorAddr = overseasConsignorAddr;
    }

    public String getOverseasConsigneeCode() {
        return overseasConsigneeCode;
    }

    public void setOverseasConsigneeCode(String overseasConsigneeCode) {
        this.overseasConsigneeCode = overseasConsigneeCode;
    }

    public String getOverseasConsigneeEname() {
        return overseasConsigneeEname;
    }

    public void setOverseasConsigneeEname(String overseasConsigneeEname) {
        this.overseasConsigneeEname = overseasConsigneeEname;
    }

    public String getDomesticConsigneeEname() {
        return domesticConsigneeEname;
    }

    public void setDomesticConsigneeEname(String domesticConsigneeEname) {
        this.domesticConsigneeEname = domesticConsigneeEname;
    }

    public String getCorrelationNo() {
        return correlationNo;
    }

    public void setCorrelationNo(String correlationNo) {
        this.correlationNo = correlationNo;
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

    public String getTradeCiqCode() {
        return tradeCiqCode;
    }

    public void setTradeCiqCode(String tradeCiqCode) {
        this.tradeCiqCode = tradeCiqCode;
    }

    public String getOwnerCiqCode() {
        return ownerCiqCode;
    }

    public void setOwnerCiqCode(String ownerCiqCode) {
        this.ownerCiqCode = ownerCiqCode;
    }

    public Date getdDate() {
        return dDate;
    }

    public void setdDate(Date dDate) {
        this.dDate = dDate;
    }

    public String getVoyageNo() {
        return voyageNo;
    }

    public void setVoyageNo(String voyageNo) {
        this.voyageNo = voyageNo;
    }

    public Integer getContaCount() {
        return contaCount;
    }

    public void setContaCount(Integer contaCount) {
        this.contaCount = contaCount;
    }

    public Date getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(Date modifyDate) {
        this.modifyDate = modifyDate;
    }

    public List<DecListEntity> getItemDetails() {
        return itemDetails;
    }

    public void setItemDetails(List<DecListEntity> itemDetails) {
        this.itemDetails = itemDetails;
    }

    public List<DecContainerEntity> getItemContainers() {
        return itemContainers;
    }

    public void setItemContainers(List<DecContainerEntity> itemContainers) {
        this.itemContainers = itemContainers;
    }

    public List<DecResultEntity> getItemResults() {
        return itemResults;
    }

    public void setItemResults(List<DecResultEntity> itemResults) {
        this.itemResults = itemResults;
    }
}
