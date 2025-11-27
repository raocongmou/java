package com.project.ftcsp.dec.server.dto;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 10:34
 * @Description: TODO
 * @Version 1.0
 ***/
public class FileMoveDto {
    private String localFilePath;
    private String fileType;
    private String seqNo;
    private String entryId;
    private Integer errorFile;


    public FileMoveDto() {
    }

    @Override
    public String toString() {
        return "FileMoveDto{" +
                ", localFilePath='" + localFilePath + '\'' +
                ", fileType='" + fileType + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", entryId='" + entryId + '\'' +
                ", errorFile=" + errorFile +
                '}';
    }


    public String getLocalFilePath() {
        return localFilePath;
    }

    public void setLocalFilePath(String localFilePath) {
        this.localFilePath = localFilePath;
    }

    public String getFileType() {

        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public Integer getErrorFile() {
        return errorFile;
    }

    public void setErrorFile(Integer errorFile) {
        this.errorFile = errorFile;
    }
}
