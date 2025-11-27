package com.project.etp.hongye.entity;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/22 14:36
 * @Description: TODO
 * @Version 1.0
 ***/
public class UserHandleOrgEntity {

    private Integer pkId;
    private String employeeNo;
    private String employeeName;
    /**
     * 平台公司编码
     */
    private String orgNo;
    /**
     * 平台公司全称
     */
    private String orgName;
    /**
     * 平台公司简称
     */
    private String orgNameAbbr;
    /**
     * 部门编号
     */
    private String deptNo;
    /**
     * 部门名称
     */
    private String deptName;


    public UserHandleOrgEntity() {
    }


    @Override
    public String toString() {
        return "UserHandleOrgEntity{" +
                "employeeNo='" + employeeNo + '\'' +
                ", employeeName='" + employeeName + '\'' +
                ", orgNo='" + orgNo + '\'' +
                ", orgName='" + orgName + '\'' +
                ", orgNameAbbr='" + orgNameAbbr + '\'' +
                ", deptNo='" + deptNo + '\'' +
                ", deptName='" + deptName + '\'' +
                '}';
    }

    public Integer getPkId() {
        return pkId;
    }

    public void setPkId(Integer pkId) {
        this.pkId = pkId;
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

    public String getOrgNameAbbr() {
        return orgNameAbbr;
    }

    public void setOrgNameAbbr(String orgNameAbbr) {
        this.orgNameAbbr = orgNameAbbr;
    }

    public String getDeptNo() {
        return deptNo;
    }

    public void setDeptNo(String deptNo) {
        this.deptNo = deptNo;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
}
