package com.project.etp.hongye.vo.vo;


/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/21 11:01
 * @Description: TODO
 * @Version 1.0
 ***/
public class EpSubjectVo {

    private Long epId;
    private String subjectNo;
    private String subjectName;
    private String parentNo;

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
        return parentNo;
    }

    public void setParentNo(String parentNo) {
        this.parentNo = parentNo;
    }
    

    public EpSubjectVo() {
    }


    @Override
    public String toString() {
        return "EpSubjectVo{" +
                "epId=" + epId +
                ", subjectNo='" + subjectNo + '\'' +
                ", subjectName='" + subjectName + '\'' +
                ", parentNo='" + parentNo + '\'' +
                '}';
    }


}
