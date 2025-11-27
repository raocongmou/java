package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeExpressRegForms;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 国际快递登记视图对象 ie_express_reg_forms
 *
 * @author Xsx
 * @date 2025-02-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeExpressRegForms.class)
public class IeExpressRegFormsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 发票号码
     */
    @ExcelProperty(value = "发票号码")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 寄单日期
     */
    @ExcelIgnore
    @JsonProperty("expressdate")
    private Date expressdate;

    @ExcelProperty(value = "寄单日期")
    private String expressDateStr;

    /**
     * 快递单号
     */
    @ExcelProperty(value = "快递单号")
    @JsonProperty("expressno")
    private String expressno;

    /**
     * 目的国编码
     */
    @ExcelProperty(value = "目的国编码")
    @JsonProperty("countrycode")
    private String countrycode;

    /**
     * 目的国名称
     */
    @ExcelProperty(value = "目的国名称")
    @JsonProperty("countrynamee")
    private String countrynamee;

    /**
     * 所寄物品
     */
    @ExcelProperty(value = "所寄物品")
    @JsonProperty("sendtype")
    private String sendtype;

    /**
     * 收件人信息
     */
    @ExcelProperty(value = "收件人信息")
    @JsonProperty("recinfo")
    private String recinfo;

    /**
     * 支付方式
     */
    @ExcelProperty(value = "支付方式")
    @JsonProperty("paytype")
    private String paytype;

    /**
     * 是否收取服务费
     */
    @ExcelProperty(value = "是否收取服务费")
    @JsonProperty("feeflag")
    private String feeflag;

    /**
     * 服务费承担方式
     */
    @ExcelProperty(value = "服务费承担方式")
    @JsonProperty("feepayer")
    private String feepayer;

    /**
     * 付款日
     */
    @ExcelIgnore
    @JsonProperty("feedate")
    private Date feedate;

    @ExcelProperty(value = "付款日")
    private String feeDateStr;

    /**
     * 费用
     */
    @ExcelProperty(value = "费用")
    @JsonProperty("fee1")
    private BigDecimal fee1;

    /**
     * 寄件渠道
     */
    @ExcelProperty(value = "寄件渠道")
    @JsonProperty("expchannel")
    private String expchannel;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 客户
     */
    @ExcelIgnore
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 业务员
     */
    @ExcelIgnore
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 业务员编码
     */
    @ExcelProperty(value = "业务员编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 单证员
     */
    @ExcelIgnore
    @JsonProperty("empid")
    private Long empid;

    /**
     * 制单日期
     */
    @ExcelIgnore
    @JsonProperty("docdate")
    private Date docdate;

    @ExcelProperty(value = "制单日期")
    private String docDateStr;

    /**
     * 业务员名称
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeename")
    private String employeename;
    /**
     * 单证员姓名
     */
    @ExcelProperty(value = "单证员")
    @JsonProperty("empname")
    private String empname;

    /**
     * 客户姓名
     */
    @ExcelProperty(value = "客户")
    @JsonProperty("deptname")
    private String deptname;

//    /**
//     * 合作方
//     */
//    @JsonProperty("kehuname")
//    private String kehuname;
//    /**
//     * 制单人
//     */
//    @JsonProperty("zhidanname")
//    private String zhidanname;
//    /**
//     * 合作方所属部门
//     */
//    @JsonProperty("kehudeptname")
//    private String kehudeptname;
//    /**
//     * 单证员
//     */
//    @JsonProperty("dzname")
//    private String dzname;

}
