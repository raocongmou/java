package com.powerbridge.tscp.filesystem.entity;

import java.util.Date;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:15
 * @remark
 **/
public class FileEntity {
    private String fileUuid;
    private String fileName;
    private String fileUrl;
    private String createName;
    private String createBy;
    private Date createTime;

    public FileEntity() {
    }

    @Override
    public String toString() {
        return "FileEntity{" +
                "fileUuid='" + fileUuid + '\'' +
                ", fileName='" + fileName + '\'' +
                ", fileUrl='" + fileUrl + '\'' +
                ", createTime=" + createTime + '\'' +
                ", createBy='" + createBy  +
                '}';
    }

    public String getFileUuid() {
        return fileUuid;
    }

    public void setFileUuid(String fileUuid) {
        this.fileUuid = fileUuid;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getCreateName() {
        return createName;
    }

    public void setCreateName(String createName) {
        this.createName = createName;
    }

    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
