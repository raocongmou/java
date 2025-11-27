package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeFileprocess;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 审批流程视图对象 ie_fileprocess
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeFileprocess.class)
public class IeFileprocessVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("processid")
    private Long processid;

    /**
     * 单据id
     */
    @ExcelProperty(value = "单据id")
    @JsonProperty("objid")
    private Long objid;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("objno")
    private String objno;

    /**
     * 单据编号
     */
    @ExcelProperty(value = "单据编号")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 单据名
     */
    @ExcelProperty(value = "单据名")
    @JsonProperty("objname")
    private String objname;

    /**
     * objpriority
     */
    @ExcelProperty(value = "objpriority")
    @JsonProperty("objpriority")
    private Long objpriority;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 提交时间
     */
    @ExcelProperty(value = "提交时间")
    @JsonProperty("objdate")
    private Date objdate;

    /**
     * 最后审批时间
     */
    @ExcelProperty(value = "最后审批时间")
    @JsonProperty("lastauditdate")
    private Date lastauditdate;

    /**
     * 审批内容
     */
    @ExcelProperty(value = "审批内容")
    @JsonProperty("ProposerCmnt")
    private String ProposerCmnt;

    /**
     * employeeid1
     */
    @ExcelProperty(value = "employeeid1")
    @JsonProperty("employeeid1")
    private Long employeeid1;

    /**
     * 审批组编号
     */
    @ExcelProperty(value = "审批组编号")
    @JsonProperty("auditgroupno")
    private String auditgroupno;

    /**
     * objdate1
     */
    @ExcelProperty(value = "objdate1")
    @JsonProperty("objdate1")
    private Date objdate1;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("statusflag")
    private String statusflag;

    /**
     * undoflag
     */
    @ExcelProperty(value = "undoflag")
    @JsonProperty("undoflag")
    private String undoflag;

    /**
     * undodate
     */
    @ExcelProperty(value = "undodate")
    @JsonProperty("undodate")
    private Date undodate;

    /**
     * control1
     */
    @ExcelProperty(value = "control1")
    @JsonProperty("control1")
    private String control1;

    /**
     * control2
     */
    @ExcelProperty(value = "control2")
    @JsonProperty("control2")
    private String control2;

    /**
     * 审批层级
     */
    @ExcelProperty(value = "审批层级")
    @JsonProperty("AuditClass")
    private Long AuditClass;

    /**
     * contral
     */
    @ExcelProperty(value = "contral")
    @JsonProperty("contral")
    private String contral;

    /**
     * employeeid2
     */
    @ExcelProperty(value = "employeeid2")
    @JsonProperty("employeeid2")
    private Long employeeid2;

    /**
     * applytype
     */
    @ExcelProperty(value = "applytype")
    @JsonProperty("applytype")
    private Long applytype;

    /**
     * tableid
     */
    @ExcelProperty(value = "tableid")
    @JsonProperty("tableid")
    private Long tableid;

    /**
     * objdate2
     */
    @ExcelProperty(value = "objdate2")
    @JsonProperty("objdate2")
    private Date objdate2;

    /**
     * undomemo
     */
    @ExcelProperty(value = "undomemo")
    @JsonProperty("undomemo")
    private String undomemo;


    @JsonProperty("employeename")
    private String employeename;

    @JsonProperty("employeename1")
    private String employeename1;


}
