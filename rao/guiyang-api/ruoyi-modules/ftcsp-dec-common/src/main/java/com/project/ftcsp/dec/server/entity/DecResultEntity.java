package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;

/**
 * @author
 * @since 2021-05-12
 */
@TableName("dec_result")
public class DecResultEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "resultId", type = IdType.AUTO)
    private Integer resultId;

    @TableField("seqNo")
    private String seqNo;

    /**
     * 海关编号
     */
    @TableField("entryId")
    private String entryId;

    /**
     * 通知时间 - YYYYMMDD”T”HHMMSSmm,日期与时间之间用“T”作分割符（ISO）,数据中心回执为空
     */
    @TableField("noticeDate")
    private Date noticeDate;

    /**
     * 处理结果
     */
    private String channel;

    /**
     * 审核备注
     */
    private String note;

    /**
     * 申报口岸
     */
    @TableField("declPort")
    private String declPort;

    /**
     * 申报单位
     */
    @TableField("agentName")
    private String agentName;

    /**
     * 报关单员代码
     */
    @TableField("declareNo")
    private String declareNo;

    /**
     * 货场代码
     */
    @TableField("customsField")
    private String customsField;

    /**
     * 境内收发货人代码
     */
    @TableField("tradeCo")
    private String tradeCo;

    /**
     * 保税仓库代码
     */
    @TableField("bondedNo")
    private String bondedNo;

    /**
     * 进出口日期  -  YYYYMMDD”T”HHMMSSmm,日期与时间之间用“T”作分割符（ISO）
     */
    @TableField("ieDate")
    private Date ieDate;

    /**
     * 件数
     */
    @TableField("packNo")
    private Integer packNo;

    /**
     * 提单号
     */
    @TableField("billNo")
    private String billNo;

    /**
     * 运输方式
     */
    @TableField("trafMode")
    private String trafMode;

    /**
     * 航班号
     */
    @TableField("voyageNo")
    private String voyageNo;

    /**
     * 净重
     */
    @TableField("netWt")
    private Double netWt;

    /**
     * 毛重
     */
    @TableField("grossWt")
    private Double grossWt;

    /**
     * 申报日期
     */
    @TableField("dDate")
    private Date dDate;
    @TableField("modifyDate")
    private Date modifyDate;

    public DecResultEntity() {
    }

    @Override
    public String toString() {
        return "DecResultEntity{" +
            "resultId=" + resultId +
            ", seqNo='" + seqNo + '\'' +
            ", entryId='" + entryId + '\'' +
            ", noticeDate=" + noticeDate +
            ", channel='" + channel + '\'' +
            ", note='" + note + '\'' +
            ", declPort='" + declPort + '\'' +
            ", agentName='" + agentName + '\'' +
            ", declareNo='" + declareNo + '\'' +
            ", customsField='" + customsField + '\'' +
            ", tradeCo='" + tradeCo + '\'' +
            ", bondedNo='" + bondedNo + '\'' +
            ", ieDate=" + ieDate +
            ", packNo=" + packNo +
            ", billNo='" + billNo + '\'' +
            ", trafMode='" + trafMode + '\'' +
            ", voyageNo='" + voyageNo + '\'' +
            ", netWt=" + netWt +
            ", grossWt=" + grossWt +
            ", dDate=" + dDate +
            '}';
    }

    public Integer getResultId() {
        return resultId;
    }

    public void setResultId(Integer resultId) {
        this.resultId = resultId;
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

    public Date getNoticeDate() {
        return noticeDate;
    }

    public void setNoticeDate(Date noticeDate) {
        this.noticeDate = noticeDate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getDeclPort() {
        return declPort;
    }

    public void setDeclPort(String declPort) {
        this.declPort = declPort;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getDeclareNo() {
        return declareNo;
    }

    public void setDeclareNo(String declareNo) {
        this.declareNo = declareNo;
    }

    public String getCustomsField() {
        return customsField;
    }

    public void setCustomsField(String customsField) {
        this.customsField = customsField;
    }

    public String getTradeCo() {
        return tradeCo;
    }

    public void setTradeCo(String tradeCo) {
        this.tradeCo = tradeCo;
    }

    public String getBondedNo() {
        return bondedNo;
    }

    public void setBondedNo(String bondedNo) {
        this.bondedNo = bondedNo;
    }

    public Date getIeDate() {
        return ieDate;
    }

    public void setIeDate(Date ieDate) {
        this.ieDate = ieDate;
    }

    public Integer getPackNo() {
        return packNo;
    }

    public void setPackNo(Integer packNo) {
        this.packNo = packNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getTrafMode() {
        return trafMode;
    }

    public void setTrafMode(String trafMode) {
        this.trafMode = trafMode;
    }

    public String getVoyageNo() {
        return voyageNo;
    }

    public void setVoyageNo(String voyageNo) {
        this.voyageNo = voyageNo;
    }

    public Double getNetWt() {
        return netWt;
    }

    public void setNetWt(Double netWt) {
        this.netWt = netWt;
    }

    public Double getGrossWt() {
        return grossWt;
    }

    public void setGrossWt(Double grossWt) {
        this.grossWt = grossWt;
    }

    public Date getdDate() {
        return dDate;
    }

    public void setdDate(Date dDate) {
        this.dDate = dDate;
    }

    public Date getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(Date modifyDate) {
        this.modifyDate = modifyDate;
    }
}
