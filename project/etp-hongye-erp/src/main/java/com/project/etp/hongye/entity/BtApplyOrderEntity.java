package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:18
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("bt_apply_order")
public class BtApplyOrderEntity {
    @TableId
    private String docNo;
    private String orgCoNo;
    private String orgNo;
    private String mainContent;
    private String adtStatus;
    private String vendorName;
    private String vendorNo;
    private String dfFlag;
    private String refDocNo;
    private String beginDate;
    private String endDate;
    private String fromSite;
    private String toSite;
    private String travelMode;
    private String otherTravelMode;
    private String remark;
    private String creator;
    private String creatorName;
    private String createDate;

    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }

    public String getOrgCoNo() {
        return orgCoNo;
    }

    public void setOrgCoNo(String orgCoNo) {
        this.orgCoNo = orgCoNo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getMainContent() {
        return mainContent;
    }

    public void setMainContent(String mainContent) {
        this.mainContent = mainContent;
    }

    public String getAdtStatus() {
        return adtStatus;
    }

    public void setAdtStatus(String adtStatus) {
        this.adtStatus = adtStatus;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getVendorNo() {
        return vendorNo;
    }

    public void setVendorNo(String vendorNo) {
        this.vendorNo = vendorNo;
    }

    public String getDfFlag() {
        return dfFlag;
    }

    public void setDfFlag(String dfFlag) {
        this.dfFlag = dfFlag;
    }

    public String getRefDocNo() {
        return refDocNo;
    }

    public void setRefDocNo(String refDocNo) {
        this.refDocNo = refDocNo;
    }

    public String getBeginDate() {
        return beginDate;
    }

    public void setBeginDate(String beginDate) {
        this.beginDate = beginDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getFromSite() {
        return fromSite;
    }

    public void setFromSite(String fromSite) {
        this.fromSite = fromSite;
    }

    public String getToSite() {
        return toSite;
    }

    public void setToSite(String toSite) {
        this.toSite = toSite;
    }

    public String getTravelMode() {
        return travelMode;
    }

    public void setTravelMode(String travelMode) {
        this.travelMode = travelMode;
    }

    public String getOtherTravelMode() {
        return otherTravelMode;
    }

    public void setOtherTravelMode(String otherTravelMode) {
        this.otherTravelMode = otherTravelMode;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public BtApplyOrderEntity() {
    }

    @Override
    public String toString() {
        return "BtApplyOrderEntity{" +
                "docNo='" + docNo + '\'' +
                ", orgCoNo='" + orgCoNo + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", mainContent='" + mainContent + '\'' +
                ", adtStatus='" + adtStatus + '\'' +
                ", vendorName='" + vendorName + '\'' +
                ", vendorNo='" + vendorNo + '\'' +
                ", dfFlag='" + dfFlag + '\'' +
                ", refDocNo='" + refDocNo + '\'' +
                ", beginDate='" + beginDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", fromSite='" + fromSite + '\'' +
                ", toSite='" + toSite + '\'' +
                ", travelMode='" + travelMode + '\'' +
                ", otherTravelMode='" + otherTravelMode + '\'' +
                ", remark='" + remark + '\'' +
                ", creator='" + creator + '\'' +
                ", creatorName='" + creatorName + '\'' +
                ", createDate='" + createDate + '\'' +
                '}';
    }
}
