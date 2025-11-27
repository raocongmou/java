package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

@TableName("ie_doc_files_http_down_log")
public class IeDocFileHttpDownEntity {
    @TableId
    private Long pkid;
    private String downUid;
    private Integer flag;
    private String filePath;
    private String fileUrl;
    private Long refFilePkId;

    public IeDocFileHttpDownEntity() {
    }

    @Override
    public String toString() {
        return "IeDocFileHttpDownEntity{" +
            "pkid=" + pkid +
            ", downUid='" + downUid + '\'' +
            ", flag=" + flag +
            ", filePath='" + filePath + '\'' +
            ", fileUrl='" + fileUrl + '\'' +
            '}';
    }

    public Long getPkid() {
        return pkid;
    }

    public void setPkid(Long pkid) {
        this.pkid = pkid;
    }

    public String getDownUid() {
        return downUid;
    }

    public void setDownUid(String downUid) {
        this.downUid = downUid;
    }

    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public Long getRefFilePkId() {
        return refFilePkId;
    }

    public void setRefFilePkId(Long refFilePkId) {
        this.refFilePkId = refFilePkId;
    }
}
