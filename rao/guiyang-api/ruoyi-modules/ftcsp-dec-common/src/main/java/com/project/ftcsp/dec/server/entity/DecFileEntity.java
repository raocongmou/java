package com.project.ftcsp.dec.server.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

/***
 * @Author: ftcsp-001
 * @Date: 2023/12/4 16:18
 * @Description: TODO
 * @Version 1.0
 ***/
@TableName("dec_file_task")
public class DecFileEntity {
    @TableId
    private Long pkId;
    private String filePath;
    private int flag;
    private String fileType;

    @Override
    public String toString() {
        return "DecFileEntity{" +
                "pkId=" + pkId +
                ", filePath='" + filePath + '\'' +
                ", flag=" + flag +
                '}';
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }
}
