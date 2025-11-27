package com.project.ftcsp.dec.server.model.json;

/**
 * @Author: 刘胜
 * @DateTime: 2021/7/27 14:02
 * @e-mail: it.wizard@foxmail.com
 * @Description: TODO
 */

public class JsonDecStatusBean {
    private String agentName;
    private String billNo;
    private String channel;
    private String channelName;
    private String createUser;
    private String cusCiqNo;
    private String cusRetSeqNo;
    private String cusTrafMode;
    private String customMaster;
    private String customMasterName;
    private String dDate;
    private String dclrNo;
    private String entryId;
    private String grossWt;
    private String iEDate;
    private String indbTime;
    private String isudMark;
    private String netWt;
    private String note;
    private String noticeDate;
    private String packNo;
    private String rcptDspsDtldDesc;
    private String rcptDspsStuCode;
    private String spDecSeqNo;
    private String tradeCo;
    private String updateTime;
    private String updateUser;

    public JsonDecStatusBean() {
    }

    @Override
    public String toString() {
        return "JsonDecStatusBean{" +
                "agentName='" + agentName + '\'' +
                ", billNo='" + billNo + '\'' +
                ", channel='" + channel + '\'' +
                ", channelName='" + channelName + '\'' +
                ", createUser='" + createUser + '\'' +
                ", cusCiqNo='" + cusCiqNo + '\'' +
                ", cusRetSeqNo='" + cusRetSeqNo + '\'' +
                ", cusTrafMode='" + cusTrafMode + '\'' +
                ", customMaster='" + customMaster + '\'' +
                ", customMasterName='" + customMasterName + '\'' +
                ", dDate='" + dDate + '\'' +
                ", dclrNo='" + dclrNo + '\'' +
                ", entryId='" + entryId + '\'' +
                ", grossWt='" + grossWt + '\'' +
                ", iEDate='" + iEDate + '\'' +
                ", indbTime='" + indbTime + '\'' +
                ", isudMark='" + isudMark + '\'' +
                ", netWt='" + netWt + '\'' +
                ", note='" + note + '\'' +
                ", noticeDate='" + noticeDate + '\'' +
                ", packNo='" + packNo + '\'' +
                ", rcptDspsDtldDesc='" + rcptDspsDtldDesc + '\'' +
                ", rcptDspsStuCode='" + rcptDspsStuCode + '\'' +
                ", spDecSeqNo='" + spDecSeqNo + '\'' +
                ", tradeCo='" + tradeCo + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", updateUser='" + updateUser + '\'' +
                '}';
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getChannelName() {
        return channelName;
    }

    public void setChannelName(String channelName) {
        this.channelName = channelName;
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

    public String getCusRetSeqNo() {
        return cusRetSeqNo;
    }

    public void setCusRetSeqNo(String cusRetSeqNo) {
        this.cusRetSeqNo = cusRetSeqNo;
    }

    public String getCusTrafMode() {
        return cusTrafMode;
    }

    public void setCusTrafMode(String cusTrafMode) {
        this.cusTrafMode = cusTrafMode;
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

    public String getdDate() {
        return dDate;
    }

    public void setdDate(String dDate) {
        this.dDate = dDate;
    }

    public String getDclrNo() {
        return dclrNo;
    }

    public void setDclrNo(String dclrNo) {
        this.dclrNo = dclrNo;
    }

    public String getEntryId() {
        return entryId == null ? "" : entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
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

    public String getIndbTime() {
        return indbTime;
    }

    public void setIndbTime(String indbTime) {
        this.indbTime = indbTime;
    }

    public String getIsudMark() {
        return isudMark;
    }

    public void setIsudMark(String isudMark) {
        this.isudMark = isudMark;
    }

    public String getNetWt() {
        return netWt;
    }

    public void setNetWt(String netWt) {
        this.netWt = netWt;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getNoticeDate() {
        return noticeDate;
    }

    public void setNoticeDate(String noticeDate) {
        this.noticeDate = noticeDate;
    }

    public String getPackNo() {
        return packNo == null ? "0" : packNo;
    }

    public void setPackNo(String packNo) {
        this.packNo = packNo;
    }

    public String getRcptDspsDtldDesc() {
        return rcptDspsDtldDesc;
    }

    public void setRcptDspsDtldDesc(String rcptDspsDtldDesc) {
        this.rcptDspsDtldDesc = rcptDspsDtldDesc;
    }

    public String getRcptDspsStuCode() {
        return rcptDspsStuCode;
    }

    public void setRcptDspsStuCode(String rcptDspsStuCode) {
        this.rcptDspsStuCode = rcptDspsStuCode;
    }

    public String getSpDecSeqNo() {
        return spDecSeqNo;
    }

    public void setSpDecSeqNo(String spDecSeqNo) {
        this.spDecSeqNo = spDecSeqNo;
    }

    public String getTradeCo() {
        return tradeCo;
    }

    public void setTradeCo(String tradeCo) {
        this.tradeCo = tradeCo;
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
