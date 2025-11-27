package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.util.Date;

@TableName("ie_doc_files_http")
@DS("sqlserverdb")
public class IeDocFileHttpEntity {
    @TableId(value = "pkId", type = IdType.AUTO)
    private Long pkId;
    private String uuid;
    @TableField("objectNo")
    private String objectNo;
    @TableField("flag")
    private int flag;
    @TableField(exist = false)
    private String fileUrl;
    @TableField("filePath")
    private String filePath;
    @TableField("fileName")
    private String fileName;
    @TableField("fileDate")
    private Date fileDate;
    @TableField("userNo")
    private String userNo;
    @TableField("fileType")
    private String fileType;
    @TableField("objNo")
    private String objNo;

    public IeDocFileHttpEntity() {
    }


    @Override
    public String toString() {
        return "IeDocFileHttpEntity{" +
            "pkId=" + pkId +
            ", uuid='" + uuid + '\'' +
            ", objectNo='" + objectNo + '\'' +
            ", flag=" + flag +
            ", fileUrl='" + fileUrl + '\'' +
            ", filePath='" + filePath + '\'' +
            ", fileName='" + fileName + '\'' +
            ", fileDate=" + fileDate +
            '}';
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getObjectNo() {
        return objectNo;
    }

    public void setObjectNo(String objectNo) {
        this.objectNo = objectNo;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Date getFileDate() {
        return fileDate;
    }

    public void setFileDate(Date fileDate) {
        this.fileDate = fileDate;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public String getObjNo() {
        return objNo;
    }

    public void setObjNo(String objNo) {
        this.objNo = objNo;
    }
}
