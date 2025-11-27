package com.project.etp.hongye.vo.qo.list;

import com.project.etp.hongye.vo.qo.BaseListQo;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:14
 * @Description: TODO
 * @Version 1.0
 ***/
public class BusinessTripListQo extends BaseListQo {
    private String userNo;
    private String orgNo;
    private String tripUserName;


    public BusinessTripListQo() {
    }

    @Override
    public String toString() {
        return "BusinessTripListQo{" +
                "userNo='" + userNo + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", tripUserName='" + tripUserName + '\'' +
                '}';
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getTripUserName() {
        return tripUserName;
    }

    public void setTripUserName(String tripUserName) {
        this.tripUserName = tripUserName;
    }
}
