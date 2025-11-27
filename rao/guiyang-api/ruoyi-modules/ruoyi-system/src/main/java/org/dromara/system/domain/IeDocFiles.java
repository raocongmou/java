package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @TableName ie_doc_files
 */
@TableName(value ="ie_doc_files")
@Data
@DS("kingbase")
public class IeDocFiles implements Serializable {
    /**
     *
     */
    @TableId(value = "pkid",type= IdType.AUTO)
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
    private Object fileinfo;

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


}
