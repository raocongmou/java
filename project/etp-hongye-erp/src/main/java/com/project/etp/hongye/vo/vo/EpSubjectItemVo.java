package com.project.etp.hongye.vo.vo;

import com.project.etp.hongye.util.StringUtil;
import org.apache.commons.lang.StringUtils;

import java.util.List;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 11:01
 * @Description: TODO
 * @Version 1.0
 ***/
public class EpSubjectItemVo {

    private Long epId;
    private String subjectNo;
    private String subjectName;
    private String parentNo;
    private Integer subjectLevel;
    private String fullName;
    private String subjectNo1;
    private String subjectName1;
    private String subjectNo2;
    private String subjectName2;
    private String subjectNo3;
    private String subjectName3;
    private String subjectNo4;
    private String subjectName4;
    private String subjectNo5;
    private String subjectName5;
    private Integer enableFlag;
    private String remark;
    private String creator;
    private String createDate;
    private List<EpSubjectItemVo> items;

    public Long getEpId() {
        return epId;
    }

    public void setEpId(Long epId) {
        this.epId = epId;
    }

    public String getSubjectNo() {
        return subjectNo;
    }

    public void setSubjectNo(String subjectNo) {
        this.subjectNo = subjectNo;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getParentNo() {
        return parentNo == null ? "" : parentNo.trim();
    }

    public void setParentNo(String parentNo) {
        this.parentNo = parentNo;
    }

    public Integer getSubjectLevel() {
        return subjectLevel;
    }

    public void setSubjectLevel(Integer subjectLevel) {
        this.subjectLevel = subjectLevel;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSubjectNo1() {
        return subjectNo1;
    }

    public void setSubjectNo1(String subjectNo1) {
        this.subjectNo1 = subjectNo1;
    }

    public String getSubjectName1() {
        return subjectName1;
    }

    public void setSubjectName1(String subjectName1) {
        this.subjectName1 = subjectName1;
    }

    public String getSubjectNo2() {
        return subjectNo2;
    }

    public void setSubjectNo2(String subjectNo2) {
        this.subjectNo2 = subjectNo2;
    }

    public String getSubjectName2() {
        return subjectName2;
    }

    public void setSubjectName2(String subjectName2) {
        this.subjectName2 = subjectName2;
    }

    public String getSubjectNo3() {
        return subjectNo3;
    }

    public void setSubjectNo3(String subjectNo3) {
        this.subjectNo3 = subjectNo3;
    }

    public String getSubjectName3() {
        return subjectName3;
    }

    public void setSubjectName3(String subjectName3) {
        this.subjectName3 = subjectName3;
    }

    public String getSubjectNo4() {
        return subjectNo4;
    }

    public void setSubjectNo4(String subjectNo4) {
        this.subjectNo4 = subjectNo4;
    }

    public String getSubjectName4() {
        return subjectName4;
    }

    public void setSubjectName4(String subjectName4) {
        this.subjectName4 = subjectName4;
    }

    public String getSubjectNo5() {
        return subjectNo5;
    }

    public void setSubjectNo5(String subjectNo5) {
        this.subjectNo5 = subjectNo5;
    }

    public String getSubjectName5() {
        return subjectName5;
    }

    public void setSubjectName5(String subjectName5) {
        this.subjectName5 = subjectName5;
    }

    public Integer getEnableFlag() {
        return enableFlag;
    }

    public void setEnableFlag(Integer enableFlag) {
        this.enableFlag = enableFlag;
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

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public List<EpSubjectItemVo> getItems() {
        return items;
    }

    public void setItems(List<EpSubjectItemVo> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "EpSubjectItemVo{" +
                "epId=" + epId +
                ", subjectNo='" + subjectNo + '\'' +
                ", subjectName='" + subjectName + '\'' +
                ", parentNo='" + parentNo + '\'' +
                ", subjectLevel=" + subjectLevel +
                ", fullName='" + fullName + '\'' +
                ", subjectNo1='" + subjectNo1 + '\'' +
                ", subjectName1='" + subjectName1 + '\'' +
                ", subjectNo2='" + subjectNo2 + '\'' +
                ", subjectName2='" + subjectName2 + '\'' +
                ", subjectNo3='" + subjectNo3 + '\'' +
                ", subjectName3='" + subjectName3 + '\'' +
                ", subjectNo4='" + subjectNo4 + '\'' +
                ", subjectName4='" + subjectName4 + '\'' +
                ", subjectNo5='" + subjectNo5 + '\'' +
                ", subjectName5='" + subjectName5 + '\'' +
                ", enableFlag='" + enableFlag + '\'' +
                ", remark='" + remark + '\'' +
                ", creator='" + creator + '\'' +
                ", createDate='" + createDate + '\'' +
                ", items=" + items +
                '}';
    }

    public EpSubjectItemVo() {
    }


}
