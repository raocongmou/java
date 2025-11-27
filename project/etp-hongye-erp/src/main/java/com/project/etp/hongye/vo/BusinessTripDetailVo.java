package com.project.etp.hongye.vo;

import com.project.etp.hongye.entity.BtApplyOrderEntity;
import com.project.etp.hongye.entity.BtApplyUserEntity;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:24
 * @Description: TODO
 * @Version 1.0
 ***/
public class BusinessTripDetailVo extends BusinessTripVo {
    private String orgCoNo;
    private String orgNo;
    private String adtStatus;
    private String vendorNo;
    private String creator;
    private String dfFlag;
    private String travelMode;
    private String otherTravelMode;
    private String remark;


    private List<BtApplyUserEntity> tripUsers;

    public static BtApplyOrderEntity convertEntity(BusinessTripDetailVo businessTripDetailVo) {
        if (businessTripDetailVo == null) {
            return null;
        }
        BtApplyOrderEntity btApplyOrderEntity = new BtApplyOrderEntity();

        btApplyOrderEntity.setOrgCoNo(businessTripDetailVo.getOrgCoNo());
        btApplyOrderEntity.setOrgNo(businessTripDetailVo.getOrgNo());
        // btApplyOrderEntity.setAdtStatus(businessTripDetailVo.getAdtStatus());
        btApplyOrderEntity.setVendorNo(businessTripDetailVo.getVendorNo());
        btApplyOrderEntity.setVendorName(businessTripDetailVo.getVendorName());

        btApplyOrderEntity.setCreator(businessTripDetailVo.getCreator());
        btApplyOrderEntity.setOrgCoNo(businessTripDetailVo.getOrgCoNo());
        btApplyOrderEntity.setOrgNo(businessTripDetailVo.getOrgNo());
        btApplyOrderEntity.setFromSite(businessTripDetailVo.getFromSite());
        btApplyOrderEntity.setRemark(businessTripDetailVo.getRemark());
        btApplyOrderEntity.setMainContent(businessTripDetailVo.getMainContent());
        btApplyOrderEntity.setVendorNo(businessTripDetailVo.getVendorNo());
        btApplyOrderEntity.setDfFlag(businessTripDetailVo.getDfFlag());
        btApplyOrderEntity.setBeginDate(businessTripDetailVo.getBeginDate());
        btApplyOrderEntity.setEndDate(businessTripDetailVo.getEndDate());
        btApplyOrderEntity.setTravelMode(businessTripDetailVo.getTravelMode());
        btApplyOrderEntity.setOtherTravelMode(businessTripDetailVo.getOtherTravelMode());
        btApplyOrderEntity.setFromSite(businessTripDetailVo.getFromSite());
        btApplyOrderEntity.setToSite(businessTripDetailVo.getToSite());
        return btApplyOrderEntity;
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

    public String getAdtStatus() {
        return adtStatus;
    }

    public void setAdtStatus(String adtStatus) {
        this.adtStatus = adtStatus;
    }


    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }


    public String getVendorNo() {
        return vendorNo;
    }

    public void setVendorNo(String vendorNo) {
        this.vendorNo = vendorNo;
    }

    public List<BtApplyUserEntity> getTripUsers() {
        return tripUsers;
    }

    public void setTripUsers(List<BtApplyUserEntity> tripUsers) {
        this.tripUsers = tripUsers;
    }

    public String getDfFlag() {
        return dfFlag;
    }

    public String getTravelMode() {
        return travelMode;
    }

    public void setTravelMode(String travelMode) {
        this.travelMode = travelMode;
    }

    public void setDfFlag(String dfFlag) {
        this.dfFlag = dfFlag;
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

    @Override
    public String toString() {
        return "BusinessTripDetailVo{" +
                "orgCoNo='" + orgCoNo + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", adtStatus='" + adtStatus + '\'' +
                ", vendorNo='" + vendorNo + '\'' +
                ", tripUsers=" + tripUsers +
                '}';
    }

    public BusinessTripDetailVo() {
    }
}
