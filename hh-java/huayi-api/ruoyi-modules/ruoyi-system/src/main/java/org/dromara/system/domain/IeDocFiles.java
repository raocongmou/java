package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @TableName ie_doc_files
 */
@TableName(value = "ie_doc_files")
@DS("sqlserverdb")
public class IeDocFiles implements Serializable {
    /**
     *
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Integer pkid;

    /**
     *
     */
    @TableField(value = "cono")
    private String cono;

    /**
     *
     */
    @TableField(value = "objectno")
    private String objectno;

    /**
     *
     */
    @TableField(value = "objid")
    private Integer objid;

    /**
     *
     */
    @TableField(value = "objno")
    private String objno;

    /**
     *
     */
    @TableField(value = "type")
    private String type;

    /**
     *
     */
    @TableField(value = "objtype")
    private String objtype;

    /**
     *
     */
    @TableField(value = "filedesc")
    private String filedesc;

    /**
     *
     */
    @TableField(value = "fileinfo")
    private byte[] fileinfo;

    /**
     *
     */
    @TableField(value = "rowid")
    private Integer rowid;

    /**
     *
     */
    @TableField(value = "filename")
    private String filename;

    /**
     *
     */
    @TableField(value = "ftp_path")
    private String ftpPath;

    /**
     *
     */
    @TableField(value = "fileclass")
    private String fileclass;

    /**
     *
     */
    @TableField(value = "empid")
    private Integer empid;

    /**
     *
     */
    @TableField(value = "inputdate")
    private Date inputdate;

    /**
     *
     */
    @TableField(value = "sysdate")
    private Date sysdate;

    /**
     *
     */
    @TableField(value = "flag1")
    private Integer flag1;

    /**
     *
     */
    @TableField(value = "flag2")
    private Integer flag2;

    /**
     *
     */
    @TableField(value = "uploaddate")
    private Date uploaddate;

    /**
     *
     */
    @TableField(value = "remark")
    private String remark;

    /**
     *
     */
    @TableField(value = "conamejc")
    private String conamejc;

    /**
     *
     */
    @TableField(value = "signpic")
    private String signpic;

    /**
     *
     */
    @TableField(value = "signpos")
    private String signpos;

    /**
     *
     */
    @TableField(value = "signtype")
    private String signtype;

    /**
     *  ossid, 非主键
     */
    @TableField(value = "attachmentid")
    private Long attachmentid;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public IeDocFiles() {
    }


    @Override
    public String toString() {
        return "IeDocFiles{" +
            "pkid=" + pkid +
            ", cono='" + cono + '\'' +
            ", objectno='" + objectno + '\'' +
            ", objid=" + objid +
            ", objno='" + objno + '\'' +
            ", type='" + type + '\'' +
            ", objtype='" + objtype + '\'' +
            ", filedesc='" + filedesc + '\'' +
            ", fileinfo=" + fileinfo +
            ", rowid=" + rowid +
            ", filename='" + filename + '\'' +
            ", ftpPath='" + ftpPath + '\'' +
            ", fileclass='" + fileclass + '\'' +
            ", empid=" + empid +
            ", inputdate=" + inputdate +
            ", sysdate=" + sysdate +
            ", flag1=" + flag1 +
            ", flag2=" + flag2 +
            ", uploaddate=" + uploaddate +
            ", remark='" + remark + '\'' +
            ", conamejc='" + conamejc + '\'' +
            ", signpic='" + signpic + '\'' +
            ", signpos='" + signpos + '\'' +
            ", signtype='" + signtype + '\'' +
            ", attachmentid=" + attachmentid +
            '}';
    }

    public Integer getPkid() {
        return pkid;
    }

    public void setPkid(Integer pkid) {
        this.pkid = pkid;
    }

    public String getCono() {
        return cono;
    }

    public void setCono(String cono) {
        this.cono = cono;
    }

    public String getObjectno() {
        return objectno;
    }

    public void setObjectno(String objectno) {
        this.objectno = objectno;
    }

    public Integer getObjid() {
        return objid == null ? 0 : objid;
    }

    public void setObjid(Integer objid) {
        this.objid = objid;
    }

    public String getObjno() {
        return objno;
    }

    public void setObjno(String objno) {
        this.objno = objno;
    }

    public String getType() {
        String s = StringUtils.trimToEmpty(type);
        return s.toLowerCase();
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getObjtype() {
        return objtype;
    }

    public void setObjtype(String objtype) {
        this.objtype = objtype;
    }

    public String getFiledesc() {
        return StringUtils.trimToEmpty(filedesc);
    }

    public void setFiledesc(String filedesc) {
        this.filedesc = filedesc;
    }

    public byte[] getFileinfo() {
        return fileinfo;
    }

    public void setFileinfo(byte[] fileinfo) {
        this.fileinfo = fileinfo;
    }

    public Integer getRowid() {
        return rowid;
    }

    public void setRowid(Integer rowid) {
        this.rowid = rowid;
    }

    public String getFilename() {
        return StringUtils.trim(filename);
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public String getFtpPath() {
        return ftpPath;
    }

    public void setFtpPath(String ftpPath) {
        this.ftpPath = ftpPath;
    }

    public String getFileclass() {
        return fileclass;
    }

    public void setFileclass(String fileclass) {
        this.fileclass = fileclass;
    }

    public Integer getEmpid() {
        return empid;
    }

    public void setEmpid(Integer empid) {
        this.empid = empid;
    }

    public Date getInputdate() {
        return inputdate;
    }

    public void setInputdate(Date inputdate) {
        this.inputdate = inputdate;
    }

    public Date getSysdate() {
        return sysdate;
    }

    public void setSysdate(Date sysdate) {
        this.sysdate = sysdate;
    }

    public Integer getFlag1() {
        return flag1;
    }

    public void setFlag1(Integer flag1) {
        this.flag1 = flag1;
    }

    public Integer getFlag2() {
        return flag2;
    }

    public void setFlag2(Integer flag2) {
        this.flag2 = flag2;
    }

    public Date getUploaddate() {
        return uploaddate;
    }

    public void setUploaddate(Date uploaddate) {
        this.uploaddate = uploaddate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getConamejc() {
        return conamejc;
    }

    public void setConamejc(String conamejc) {
        this.conamejc = conamejc;
    }

    public String getSignpic() {
        return signpic;
    }

    public void setSignpic(String signpic) {
        this.signpic = signpic;
    }

    public String getSignpos() {
        return signpos;
    }

    public void setSignpos(String signpos) {
        this.signpos = signpos;
    }

    public String getSigntype() {
        return signtype;
    }

    public void setSigntype(String signtype) {
        this.signtype = signtype;
    }

    public Long getAttachmentid() {
        return attachmentid;
    }

    public void setAttachmentid(Long attachmentid) {
        this.attachmentid = attachmentid;
    }
}
