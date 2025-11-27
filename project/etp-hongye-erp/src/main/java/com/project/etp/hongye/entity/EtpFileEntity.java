package com.project.etp.hongye.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2023/7/20 14:54
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("etp_files")
public class EtpFileEntity {
    @TableId
    private String fileId;
    private String fileName;
    private String fileFullName;
    private String objectNo;
    private String creator;
    private Date insertDate;


    public EtpFileEntity() {
    }

    @Override
    public String toString() {
        return "EtpFileEntity{" +
                "fileId='" + fileId + '\'' +
                ", fileFullName='" + fileFullName + '\'' +
                ", objectNo='" + objectNo + '\'' +
                ", creator='" + creator + '\'' +
                ", insertDate=" + insertDate +
                '}';
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileFullName() {
        return fileFullName;
    }

    public void setFileFullName(String fileFullName) {
        this.fileFullName = fileFullName;
    }

    public String getObjectNo() {
        return objectNo;
    }

    public void setObjectNo(String objectNo) {
        this.objectNo = objectNo;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public Date getInsertDate() {
        return insertDate;
    }

    public void setInsertDate(Date insertDate) {
        this.insertDate = insertDate;
    }
}
