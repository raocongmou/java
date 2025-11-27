package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 审批流程对象 ie_fileprocess
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_fileprocess")
public class IeFileprocess extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "processid",type = IdType.AUTO)
    private Long processid;

    /**
     * 单据id
     */
    @TableField("objid")
    private Long objid;

    /**
     * 单据号
     */
    @TableField("objno")
    private String objno;

    /**
     * 单据编号
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 单据名
     */
    @TableField("objname")
    private String objname;

    /**
     * objpriority
     */
    @TableField("objpriority")
    private Long objpriority;

    /**
     * 用户id
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 部门id
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 提交时间
     */
    @TableField("objdate")
    private Date objdate;

    /**
     * 最后审批时间
     */
    @TableField("lastauditdate")
    private Date lastauditdate;

    /**
     * 审批内容
     */
    @TableField("ProposerCmnt")
    private String ProposerCmnt;

    /**
     * employeeid1
     */
    @TableField("employeeid1")
    private Long employeeid1;

    /**
     * 审批组编号
     */
    @TableField("auditgroupno")
    private String auditgroupno;

    /**
     * 审批时间
     */
    @TableField("objdate1")
    private Date objdate1;

    /**
     * 审批状态
     */
    @TableField("statusflag")
    private String statusflag;

    /**
     * undoflag
     */
    @TableField("undoflag")
    private String undoflag;

    /**
     * undodate
     */
    @TableField("undodate")
    private Date undodate;

    /**
     * control1
     */
    @TableField("control1")
    private String control1;

    /**
     * control2
     */
    @TableField("control2")
    private String control2;

    /**
     * 审批层级
     */
    @TableField("AuditClass")
    private Long AuditClass;

    /**
     * contral
     */
    @TableField("contral")
    private String contral;

    /**
     * employeeid2
     */
    @TableField("employeeid2")
    private Long employeeid2;

    /**
     * applytype
     */
    @TableField("applytype")
    private Long applytype;

    /**
     * tableid
     */
    @TableField("tableid")
    private Long tableid;

    /**
     * objdate2
     */
    @TableField("objdate2")
    private Date objdate2;

    /**
     * undomemo
     */
    @TableField("undomemo")
    private String undomemo;




}
