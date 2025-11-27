package com.project.etp.hongye.vo.qo;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 13:56
 * @Description: TODO
 * @Version 1.0
 ***/
public class VatInvoiceImgListQo extends BaseListQo {

    private String creator;
    private String imgNo;
    private String createDate;
    private int authStatus;


    public VatInvoiceImgListQo() {
    }

    @Override
    public String toString() {
        return "VatInvoiceImgListQo{" +
                "imgNo='" + imgNo + '\'' +
                ", createDate='" + createDate + '\'' +
                ", authStatus=" + authStatus +
                '}';
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public String getImgNo() {
        return imgNo;
    }

    public void setImgNo(String imgNo) {
        this.imgNo = imgNo;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public int getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(int authStatus) {
        this.authStatus = authStatus;
    }
}
