package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import org.dromara.system.domain.HhywProtocolloc;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 协议相关信息存储视图对象 hhyw_protocolloc
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywProtocolloc.class)
public class HhywProtocollocVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 协议号
     */
    @ExcelProperty(value = "协议号")
    @JsonProperty("protocolno")
    private String protocolno;

    /**
     * 公司简称，下拉选择框，有统一调用窗口
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 保证金率
     */
    @ExcelProperty(value = "保证金率")
    @JsonProperty("bzrate")
    private BigDecimal bzrate;

    /**
     * 生效起始日期
     */
    @ExcelProperty(value = "生效起始日期")
    @JsonProperty("validdate1")
    private Date validdate1;

    /**
     * 部门，根据选择的合作方返回对应的部门，不可编辑
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 单据生成日期
     */
    @ExcelProperty(value = "单据生成日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    /**
     * 审批人
     */
    @ExcelProperty(value = "审批人")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("refno1")
    private String refno1;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("refno2")
    private String refno2;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("refno3")
    private String refno3;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展字段
     */
    @ExcelProperty(value = "扩展字段")
    @JsonProperty("flag3")
    private Long flag3;

    /**
     * 协议币种，下拉币种选择框，默认USD
     */
    @ExcelProperty(value = "协议币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 合作方编码，下拉选择框，有统一调用接口
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 手续费方式，0 表示费率，1 表示金额
     */
    @ExcelProperty(value = "手续费方式，0 表示费率，1 表示金额")
    @JsonProperty("feetype")
    private Long feetype;

    /**
     * 手续费率
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 手续费
     */
    @ExcelProperty(value = "手续费")
    @JsonProperty("fee")
    private BigDecimal fee;

    /**
     * 生效终止日期
     */
    @ExcelProperty(value = "生效终止日期")
    @JsonProperty("validdate2")
    private Date validdate2;

    /**
     * 业务员，根据选择的合作方返回对应的业务员，不可编辑
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 制单人，默认当前登录人不可编辑
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 制单日期，默认当前日期不可编辑
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("inputdate")
    private Date inputdate;

    /**
     * 协议金额
     */
    @ExcelProperty(value = "协议金额")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * 签约日期，默认当前日期可编辑
     */
    @ExcelProperty(value = "签约日期")
    @JsonProperty("signdate")
    private Date signdate;

    /**
     * 签约地点
     */
    @ExcelProperty(value = "签约地点")
    @JsonProperty("signsite")
    private String signsite;

    /**
     * 审批状态，不可编辑，新建默认D，即未申请审批
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 主要商品
     */
    @ExcelProperty(value = "主要商品")
    @JsonProperty("mainproduct")
    private String mainproduct;

    /**
     * 业务员姓名
     */
//    @ExcelProperty(value = "合作方名称")
    @JsonProperty("employeename")
    private String employeename;

    /**
     * 合作方编码
     */
//    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 客户级别
     */
//    @ExcelProperty(value = "客户级别")
    @JsonProperty("emp_level")
    private String emp_level;

    /**
     * 客户级别
     */
    @JsonProperty("empLevel")
    private String empLevel;

    /**
     * 部门名称
     */
//    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptname")
    private String deptname;

    /**
     * 业务员名称
     */
//    @ExcelProperty(value = "业务员名称")
    @JsonProperty("salepersonname")
    private String salepersonname;

    /**
     * 当前系统操作员
     */
//    @ExcelProperty(value = "当前系统操作员")
    @JsonProperty("empname")
    private String empname;


}
