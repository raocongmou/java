package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywRecpayregists;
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
import java.util.List;


/**
 * 收款登记视图对象 hhyw_recpayregists
 *
 * @author Xsx
 * @date 2025-08-19
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywRecpayregists.class)
public class HhywRecpayregistsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 收款编号
     */
    @ExcelProperty(value = "收款编号")
    @JsonProperty("rano")
    private String rano;

    /**
     * 付款公司编号
     */
    @ExcelProperty(value = "付款公司编号")
    @JsonProperty("paymentcono")
    private String paymentcono;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("docentry")
    private Long docentry;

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
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 财务确认标记
     */
    @ExcelProperty(value = "财务确认标记")
    @JsonProperty("comform")
    private String comform;

    /**
     * 财务确认日期
     */
    @ExcelProperty(value = "财务确认日期")
    @JsonProperty("recdate")
    private Date recdate;

    /**
     * 确认人ID
     */
    @ExcelProperty(value = "确认人ID")
    @JsonProperty("acctorid")
    private Long acctorid;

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
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    /**
     * 付款公司名
     */
    @ExcelProperty(value = "付款公司名")
    @JsonProperty("paymentco")
    private String paymentco;

    /**
     * 收款类型
     */
    @ExcelProperty(value = "收款类型")
    @JsonProperty("raclass")
    private String raclass;

    /**
     * 收款日期
     */
    @ExcelProperty(value = "收款日期")
    @JsonProperty("recievedate")
    private Date recievedate;

    /**
     * 原币金额
     */
    @ExcelProperty(value = "原币金额")
    @JsonProperty("amntfeesum")
    private BigDecimal amntfeesum;

    /**
     * 收款方式
     */
    @ExcelProperty(value = "收款方式")
    @JsonProperty("paymode")
    private String paymode;

    /**
     * 收款银行
     */
    @ExcelProperty(value = "收款银行")
    @JsonProperty("bankname1")
    private String bankname1;

    /**
     * 折RMB汇率
     */
    @ExcelProperty(value = "折RMB汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 收款账号
     */
    @ExcelProperty(value = "收款账号")
    @JsonProperty("acountno1")
    private String acountno1;

    /**
     * 金额CNY
     */
    @ExcelProperty(value = "金额CNY")
    @JsonProperty("amntfeeasum")
    private BigDecimal amntfeeasum;

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期")
    @JsonProperty("issuedate")
    private Date issuedate;

    /**
     * 收款项目
     */
    private List<HhywRecpayregistmVo> details = Collections.emptyList();

    /**
     * 录入人编号
     */
    private String empno;
    /**
     * 录入人名
     */
    private String empname;

    /**
     * 合作方
     */
    private String employeeno;
    private String employeename;

    private String salepersonno;
    private String salepersonname;


    private String ImpNoticNo;

    /**
     * 业务员
     */
    private  String saleperson;

    @JsonProperty("acctorname")
    @TableField(exist = false)
    private String acctorname;

    @ExcelProperty(value = "业务员部门名称")
    @JsonProperty("salepersonDeptName")
    private String salepersonDeptName;


}
