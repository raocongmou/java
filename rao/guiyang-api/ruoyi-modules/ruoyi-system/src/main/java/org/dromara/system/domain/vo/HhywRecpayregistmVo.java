package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywRecpayregistm;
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
 * 收款登记明细视图对象 hhyw_recpayregistm
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywRecpayregistm.class)
public class HhywRecpayregistmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 分类
     */
    @ExcelProperty(value = "分类")
    @JsonProperty("control")
    private String control;

    /**
     * 收款项目
     */
    @ExcelProperty(value = "收款项目")
    @JsonProperty("itemtype")
    private String itemtype;

    /**
     * 收款金额
     */
    @ExcelProperty(value = "收款金额")
    @JsonProperty("amntfeesum")
    private BigDecimal amntfeesum;

    /**
     * 进口订单号
     */
    @ExcelProperty(value = "进口订单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 合作方编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("wt_code")
    private String wtCode;

    /**
     * 合作方名称
     */
    @ExcelProperty(value = "合作方名称")
    @JsonProperty("wt_name")
    private String wtName;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 确认日期
     */
    @ExcelProperty(value = "确认日期")
    @JsonProperty("condate")
    private Date condate;

    /**
     * 确认人
     */
    @ExcelProperty(value = "确认人")
    @JsonProperty("conperson")
    private Long conperson;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("recmid")
    private Long recmid;

    /**
     * 主表记录ID
     */
    @ExcelProperty(value = "主表记录ID")
    @JsonProperty("docentry")
    private Long docentry;

    /**
     * 收款单号
     */
    @ExcelProperty(value = "收款单号")
    @JsonProperty("rano")
    private String rano;

    /**
     * 业务单据类型
     */
    @ExcelProperty(value = "业务单据类型")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("ordersid")
    private Long ordersid;

    /**
     * 收款金额CNY
     */
    @ExcelProperty(value = "收款金额CNY")
    @JsonProperty("amntfeeasum")
    private Long amntfeeasum;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("comment")
    private String comment;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Integer saleperson;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展标记
     */
    @ExcelProperty(value = "扩展标记")
    @JsonProperty("flag3")
    private Long flag3;

    /**
     * 扩展字符
     */
    @ExcelProperty(value = "扩展字符	")
    @JsonProperty("refno1")
    private String refno1;

    /**
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


    /**
     * 合作方编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeNo")
    private String employeeNo;

    /**
     * 合作方ID
     */
    @ExcelProperty(value = "合作方ID")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 合作方名称
     */
    @ExcelProperty(value = "合作方名称")
    @JsonProperty("employeeName")
    private String employeeName;

    /**
     * 录入人名称
     */
    @ExcelProperty(value = "录入人名称")
    @JsonProperty("empname")
    private String empname;

    /**
     * 业务员姓名
     */
    @ExcelProperty(value = "业务员姓名")
    @JsonProperty("salespersonName")
    private String salespersonName;

    /**
     * 业务员编号
     */
    @ExcelProperty(value = "业务员编号")
    @JsonProperty("salespersonNo")
    private String salespersonNo;

    /**
     * 部门名称
     */
    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptName")
    private String deptName;

    private String ImpNoticNo;



}
