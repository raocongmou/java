package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IeAuditgroup;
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
 * 审批组视图对象 IE_AuditGroup
 *
 * @author Xsx
 * @date 2025-02-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeAuditgroup.class)
public class IeAuditgroupVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("AuditGroupID")
    private Long AuditGroupID;

    /**
     * 审批组编号
     */
    @ExcelProperty(value = "审批组编号")
    @JsonProperty("AuditGroupNo")
    private String AuditGroupNo;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    @JsonProperty("DeptID")
    private Long DeptID;

    @JsonProperty("deptName")
    private String deptName;


    /**
     * 单据编号
     */
    @ExcelProperty(value = "单据编号")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     * AuditClass
     */
    @ExcelProperty(value = "AuditClass")
    @JsonProperty("AuditClass")
    private Long AuditClass;

    /**
     * Contral
     */
    @ExcelProperty(value = "Contral")
    @JsonProperty("Contral")
    private String Contral;

    /**
     * 审批类型
     */
    @ExcelProperty(value = "审批类型")
    @JsonProperty("audittype")
    private Long audittype;

    /**
     * ConditionFlag
     */
    @ExcelProperty(value = "ConditionFlag")
    @JsonProperty("ConditionFlag")
    private Long ConditionFlag;


    private String auditdesc;


}
