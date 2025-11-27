package com.project.ftcsp.dec.server.model.json;

/**
 * @Author
 * @email
 * @Date 2021-05-08 10:46
 * @remark
 **/

public class JsonDecContainerBean {
    private String cntnrModeCode;
    private String cntnrModeCodeName;
    private String containerMdCode;
    private String containerMdCodeName;
    private String containerNo;
    private String createUser;
    private String cusCiqNo;
    private String lclFlag;
    private String containerWt;
    private String goodsNo;
    private String indbTime;
    private String updateTime;
    private String updateUser;

    public JsonDecContainerBean() {
    }

    @Override
    public String toString() {
        return "JsonDecContainerBean{" +
                "cntnrModeCode='" + cntnrModeCode + '\'' +
                ", cntnrModeCodeName='" + cntnrModeCodeName + '\'' +
                ", containerMdCode='" + containerMdCode + '\'' +
                ", containerMdCodeName='" + containerMdCodeName + '\'' +
                ", containerNo='" + containerNo + '\'' +
                ", createUser='" + createUser + '\'' +
                ", cusCiqNo='" + cusCiqNo + '\'' +
                ", lclFlag='" + lclFlag + '\'' +
                ", containerWt='" + containerWt + '\'' +
                ", goodsNo='" + goodsNo + '\'' +
                ", indbTime='" + indbTime + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", updateUser='" + updateUser + '\'' +
                '}';
    }

    public String getCntnrModeCode() {
        return cntnrModeCode;
    }

    public void setCntnrModeCode(String cntnrModeCode) {
        this.cntnrModeCode = cntnrModeCode;
    }

    public String getCntnrModeCodeName() {
        return cntnrModeCodeName;
    }

    public void setCntnrModeCodeName(String cntnrModeCodeName) {
        this.cntnrModeCodeName = cntnrModeCodeName;
    }

    public String getContainerMdCode() {
        return containerMdCode;
    }

    public void setContainerMdCode(String containerMdCode) {
        this.containerMdCode = containerMdCode;
    }

    public String getContainerMdCodeName() {
        return containerMdCodeName;
    }

    public void setContainerMdCodeName(String containerMdCodeName) {
        this.containerMdCodeName = containerMdCodeName;
    }

    public String getContainerNo() {
        return containerNo;
    }

    public void setContainerNo(String containerNo) {
        this.containerNo = containerNo;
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

    public String getLclFlag() {
        return lclFlag;
    }

    public void setLclFlag(String lclFlag) {
        this.lclFlag = lclFlag;
    }

    public String getContainerWt() {
        return containerWt;
    }

    public void setContainerWt(String containerWt) {
        this.containerWt = containerWt;
    }

    public String getGoodsNo() {
        return goodsNo;
    }

    public void setGoodsNo(String goodsNo) {
        this.goodsNo = goodsNo;
    }

    public String getIndbTime() {
        return indbTime;
    }

    public void setIndbTime(String indbTime) {
        this.indbTime = indbTime;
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
