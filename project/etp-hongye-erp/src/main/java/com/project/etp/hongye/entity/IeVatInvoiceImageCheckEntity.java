package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/8/4 10:48
 * @Description: 进项发票图片验证功能
 * @Version 1.0
 ***/
@TableName("ie_vat_invoice_image_check")
public class IeVatInvoiceImageCheckEntity {
    @TableId
    private String imgNo;
    private String fileId;
    private String creator;
    private int authStatus;
    private Date authDate;
    private int authResultSize;


    public IeVatInvoiceImageCheckEntity() {
    }

    @Override
    public String toString() {
        return "IeVatInvoiceImageCheckEntity{" +
                "imgNo='" + imgNo + '\'' +
                ", fileId='" + fileId + '\'' +
                ", creator='" + creator + '\'' +
                ", authStatus=" + authStatus +
                ", authDate=" + authDate +
                ", authResultSize=" + authResultSize +
                '}';
    }

    public String getImgNo() {
        return imgNo;
    }

    public void setImgNo(String imgNo) {
        this.imgNo = imgNo;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public int getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(int authStatus) {
        this.authStatus = authStatus;
    }

    public Date getAuthDate() {
        return authDate;
    }

    public void setAuthDate(Date authDate) {
        this.authDate = authDate;
    }

    public int getAuthResultSize() {
        return authResultSize;
    }

    public void setAuthResultSize(int authResultSize) {
        this.authResultSize = authResultSize;
    }
}
