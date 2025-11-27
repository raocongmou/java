package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

/***
 * @Author: it.wizard@foxmail.com
 * @Date: 2022/7/21 10:21
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("dec_handle_log")
public class DecHandleFileLogEntity {

    @TableId(type = IdType.AUTO)
    private Long pkid;
    @TableField("entryId")
    private String entryId;
    @TableField("seqNo")
    private String seqNo;
    @TableField("filePath")
    private String filePath;
    @TableField("fileType")
    private String fileType;
    @TableField("fileContent")
    private String fileContent;
    @TableField("dealTime")
    private Date dealTime;


    public DecHandleFileLogEntity() {
    }

    @Override
    public String toString() {
        return "DecHandleFileLogEntity{" +
                "pkid=" + pkid +
                ", entryId='" + entryId + '\'' +
                ", seqNo='" + seqNo + '\'' +
                ", filePath='" + filePath + '\'' +
                ", fileType='" + fileType + '\'' +
                ", fileContent='" + fileContent + '\'' +
                '}';
    }

    public Long getPkid() {
        return pkid;
    }

    public void setPkid(Long pkid) {
        this.pkid = pkid;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }

    public String getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(String seqNo) {
        this.seqNo = seqNo;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getFileContent() {
        return fileContent;
    }

    public void setFileContent(String fileContent) {
        this.fileContent = fileContent;
    }

    public Date getDealTime() {
        return dealTime;
    }

    public void setDealTime(Date dealTime) {
        this.dealTime = dealTime;
    }
}
