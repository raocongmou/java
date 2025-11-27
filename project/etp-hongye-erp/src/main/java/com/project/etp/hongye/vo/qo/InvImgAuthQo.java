package com.project.etp.hongye.vo.qo;

import com.project.etp.hongye.vo.PageConditionVo;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 15:35
 * @Description: TODO
 * @Version 1.0
 ***/
public class InvImgAuthQo {

    private PageConditionVo page;

    private String userNo;
    private String createDate;
    private String imgNo;
    private int authStatus;


    public InvImgAuthQo() {
    }

    @Override
    public String toString() {
        return "InvImgAuthQo{" +
                "userNo='" + userNo + '\'' +
                ", createDate='" + createDate + '\'' +
                ", imgNo='" + imgNo + '\'' +
                ", authStatus=" + authStatus +
                '}';
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public String getImgNo() {
        return imgNo;
    }

    public void setImgNo(String imgNo) {
        this.imgNo = imgNo;
    }

    public int getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(int authStatus) {
        this.authStatus = authStatus;
    }

    public PageConditionVo getPage() {
        return page;
    }

    public void setPage(PageConditionVo page) {
        this.page = page;
    }
}
