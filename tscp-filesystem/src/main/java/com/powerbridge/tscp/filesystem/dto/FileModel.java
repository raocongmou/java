package com.powerbridge.tscp.filesystem.dto;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * @Author wizard
 * @email it.wizard@foxmail.com
 * @Date 2020/9/1 16:04
 * @remark
 **/
public class FileModel {
    private String createBy;
    private MultipartFile multipartFile;
    private String fileId;
    private String fileName;
    private String fileUrl;
    private File file;
    private int contentLength;

    public FileModel() {
    }


    @Override
    public String toString() {
        return "FileModel{" +
                "createBy='" + createBy + '\'' +
                ", fileId='" + fileId + '\'' +
                ", fileName='" + fileName + '\'' +
                ", contentLength='" + contentLength + '\'' +
                '}';
    }


    public int getContentLength() {
        return contentLength;
    }

    public void setContentLength(int contentLength) {
        this.contentLength = contentLength;
    }


    public String getCreateBy() {
        return createBy;
    }

    public void setCreateBy(String createBy) {
        this.createBy = createBy;
    }

    public MultipartFile getMultipartFile() {
        return multipartFile;
    }

    public void setMultipartFile(MultipartFile multipartFile) {
        this.multipartFile = multipartFile;
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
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

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
}
