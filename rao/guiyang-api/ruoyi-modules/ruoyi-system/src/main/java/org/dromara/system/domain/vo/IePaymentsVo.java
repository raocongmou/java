package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IePayments;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 付款单视图对象 IE_PaymentS
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePayments.class)
public class IePaymentsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 平台流水号
     */
    @ExcelProperty(value = "平台流水号")
    @JsonProperty("webNo")
    private String webNo;

    /**
     * 人民币汇率
     */
    private BigDecimal exchRate;

    /**
     * 币种
     */
    private String currencyCode;

    /**
     * 制单人用户id
     */
    private Long empid1;

    /**
     * 制单人姓名
     */
    private String empid1Str;


    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditStatus")
    private String auditStatus;


    @ExcelProperty(value = "付款单号")
    @JsonProperty("payNo")
    private String payNo;


    /**
     * 制单日期
     */
    private Date billDate;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("coNameJc")
    private String coNameJc;

    /**
     * 收款单位
     */
    @ExcelProperty(value = "收款单位")
    @JsonProperty("rcvCoName")
    private String rcvCoName;

    /**
     * 应付金额
     */
    @ExcelProperty(value = "应付本位币金额")
    @JsonProperty("dueAmount")
    private Double dueAmount;

    /**
     * 应付金额
     */
    @ExcelProperty(value = "应付本位币金额")
    @JsonProperty("dueAmountS")
    private Double dueAmountS;


    /**
     * 开户行
     */
    @ExcelProperty(value = "付款日期")
    @JsonProperty("duePayDate")
    private Date duePayDate;

    /**
     * 帐号
     */
    @ExcelProperty(value = "实付金额")
    @JsonProperty("amounts")
    private Double amounts;

    /**
     * 税号
     */
    @ExcelProperty(value = "实付日期")
    @JsonProperty("accPayDate")
    private Date accPayDate;

    /**
     * 经手人
     */
    @ExcelProperty(value = "经手人")
    @JsonProperty("personName")
    private String personName;

    /**
     * 币种
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeeName")
    private String employeeName;

    private Long employeeId;

    @ExcelProperty(value = "业务员编号")
    @JsonProperty("employeeNo")
    private String employeeNo;

    @ExcelProperty(value = "委托方级别")
    @JsonProperty("bankListNo")
    private String bankListNo;


    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptName")
    private String deptName;

    @ExcelProperty(value = "所属团队")
    @JsonProperty("teamName")
    private String teamName;


    @ExcelProperty(value = "单证员")
    @JsonProperty("emp1Name")
    private String emp1Name;

    @ExcelProperty(value = "制证标识")
    @JsonProperty("accountAnt")
    private String accountAnt;


    @ExcelProperty(value = "付款单后补")
    @JsonProperty("flag1")
    private String flag1;

    @ExcelProperty(value = "发票后补")
    @JsonProperty("flag2")
    private String flag2;


    @ExcelProperty(value = "付款账号")
    @JsonProperty("accountNo1")
    private String accountNo1;

    @ExcelProperty(value = "付款银行")
    @JsonProperty("bankName1")
    private String bankName1;

    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;


    /**
     * 远期结汇id
     */
    @ExcelProperty(value = "远期结汇id")
    @JsonProperty("docid")
    private Long docid;

    /**
     * 远期结汇编码
     */
    @ExcelProperty(value = "远期结汇编码")
    @JsonProperty("docno")
    private String docno;

    @ExcelProperty(value = "提交")
    @JsonProperty("tjzt")
    private String tjzt;

    @ExcelProperty(value = "受理状态")
    @JsonProperty("slzt")
    private String slzt;


    @ExcelProperty(value = "提交时间")
    @JsonProperty("auditDate")
    private Date auditDate;





    @ExcelProperty(value = "退回不予受理原因")
    @JsonProperty("applyRemark")
    private String applyRemark;


    @ExcelProperty(value = "受理时间")
    @JsonProperty("accAudDate")
    private Date accAudDate;

}
