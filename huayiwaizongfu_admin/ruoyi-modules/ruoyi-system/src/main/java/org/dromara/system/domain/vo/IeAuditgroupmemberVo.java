package org.dromara.system.domain.vo;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.IeAuditgroupmember;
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
 * 审批组详情视图对象 ie_auditgroupmember
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeAuditgroupmember.class)
public class IeAuditgroupmemberVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 审批组编号
     */
    @ExcelProperty(value = "审批组编号")
    @JsonProperty("auditgroupno")
    private String auditgroupno;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 单据编号
     */
    @ExcelProperty(value = "单据编号")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * auditclass
     */
    @ExcelProperty(value = "auditclass")
    @JsonProperty("auditclass")
    private Long auditclass;

    /**
     * audittype
     */
    @ExcelProperty(value = "audittype")
    @JsonProperty("audittype")
    private Long audittype;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * auditcomm
     */
    @ExcelProperty(value = "auditcomm")
    @JsonProperty("auditcomm")
    private String auditcomm;

    /**
     * deptid1
     */
    @ExcelProperty(value = "deptid1")
    @JsonProperty("deptid1")
    private Long deptid1;

    /**
     * contral
     */
    @ExcelProperty(value = "contral")
    @JsonProperty("contral")
    private String contral;

    @ExcelProperty(value = "EmployeeName")
    @JsonProperty("EmployeeName")
    private String EmployeeName;

    @ExcelProperty(value = "DeptName")
    @JsonProperty("DeptName")
    private String DeptName;


}
