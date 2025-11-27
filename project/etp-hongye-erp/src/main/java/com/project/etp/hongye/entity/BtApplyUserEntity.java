package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/24 14:20
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("bt_apply_user")
public class BtApplyUserEntity {
    @TableId(type = IdType.AUTO)
    private Long pkId;
    private String docNo;
    private String orgCoNo;
    private String orgCoName;
    private String orgNo;
    private String orgName;
    private String employeeNo;
    private String employeeName;


    public BtApplyUserEntity() {
    }


    @Override
    public String toString() {
        return "BtApplyUserEntity{" +
                "pkId=" + pkId +
                ", docNo='" + docNo + '\'' +
                ", orgCoNo='" + orgCoNo + '\'' +
                ", orgCoName='" + orgCoName + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", orgName='" + orgName + '\'' +
                ", employeeNo='" + employeeNo + '\'' +
                ", employeeName='" + employeeName + '\'' +
                '}';
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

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

    public String getOrgCoName() {
        return orgCoName;
    }

    public void setOrgCoName(String orgCoName) {
        this.orgCoName = orgCoName;
    }

    public String getOrgNo() {
        return orgNo;
    }

    public void setOrgNo(String orgNo) {
        this.orgNo = orgNo;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getEmployeeNo() {
        return employeeNo;
    }

    public void setEmployeeNo(String employeeNo) {
        this.employeeNo = employeeNo;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
}
