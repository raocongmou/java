package com.project.etp.hongye.vo;

import com.project.etp.hongye.entity.BtApplyOrderEntity;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:24
 * @Description: TODO
 * @Version 1.0
 ***/
public class BusinessTripVo {
    private String docNo;
    private String orgCoName;
    private String orgName;
    private String mainContent;
    private String adtStatusName;
    private String vendorName;
    private String dfFlagName;
    private String refDocNo;
    private String beginDate;
    private String endDate;
    private String fromSite;
    private String toSite;
    private String creatorName;
    private String createDate;

    public static BusinessTripVo getInstance(BtApplyOrderEntity record) {
        if (record == null) {
            return null;
        }
        BusinessTripVo businessTripVo = new BusinessTripVo();
        businessTripVo.setDocNo(record.getDocNo());
        businessTripVo.setMainContent(record.getMainContent());
        businessTripVo.setVendorName(record.getVendorName());
        businessTripVo.setRefDocNo(record.getRefDocNo());
        businessTripVo.setBeginDate(record.getBeginDate());
        businessTripVo.setEndDate(record.getEndDate());
        businessTripVo.setFromSite(record.getFromSite());
        businessTripVo.setToSite(record.getToSite());
        businessTripVo.setCreatorName(record.getCreatorName());
        businessTripVo.setCreateDate(record.getCreateDate());
        return businessTripVo;
    }

    public String getDocNo() {
        return docNo;
    }

    public void setDocNo(String docNo) {
        this.docNo = docNo;
    }

    public String getOrgCoName() {
        return orgCoName;
    }

    public void setOrgCoName(String orgCoName) {
        this.orgCoName = orgCoName;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getMainContent() {
        return mainContent;
    }

    public void setMainContent(String mainContent) {
        this.mainContent = mainContent;
    }

    public String getAdtStatusName() {
        return adtStatusName;
    }

    public void setAdtStatusName(String adtStatusName) {
        this.adtStatusName = adtStatusName;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getDfFlagName() {
        return dfFlagName;
    }

    public void setDfFlagName(String dfFlagName) {
        this.dfFlagName = dfFlagName;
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

    @Override
    public String toString() {
        return "BusinessTripVo{" +
                "docNo='" + docNo + '\'' +
                ", orgCoName='" + orgCoName + '\'' +
                ", orgName='" + orgName + '\'' +
                ", mainContent='" + mainContent + '\'' +
                ", adtStatusName='" + adtStatusName + '\'' +
                ", vendorName='" + vendorName + '\'' +
                ", dfFlagName='" + dfFlagName + '\'' +
                ", refDocNo='" + refDocNo + '\'' +
                ", beginDate='" + beginDate + '\'' +
                ", endDate='" + endDate + '\'' +
                ", fromSite='" + fromSite + '\'' +
                ", toSite='" + toSite + '\'' +
                ", creatorName='" + creatorName + '\'' +
                ", createDate='" + createDate + '\'' +
                '}';
    }
}
