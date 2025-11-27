package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IePolicyRegForms;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 保单登记视图对象 ie_policy_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePolicyRegForms.class)
public class IePolicyRegFormsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelIgnore
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 保险公司
     */
    @ExcelProperty(value = "保险公司")
    @JsonProperty("custno")
    private String custno;

    /**
     * 保险公司名称
     */
    @ExcelProperty(value = "保险公司名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 保单发票号码
     */
    @ExcelProperty(value = "保单发票号码")
    @JsonProperty("poinvno")
    private String poinvno;

    /**
     * 发票号码
     */
    @ExcelProperty(value = "发票号码")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 保单号
     */
    @ExcelProperty(value = "保单号")
    @JsonProperty("pono")
    private String pono;

    /**
     * 投保币种
     */
    @ExcelProperty(value = "投保币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 投保金额
     */
    @ExcelProperty(value = "投保金额")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * 最终扣费
     */
    @ExcelProperty(value = "最终扣费")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 单证员
     */
    @ExcelIgnore
    @JsonProperty("empid")
    private Long empid;

    /**
     * 扣费日期
     */
    @ExcelIgnore
    @JsonProperty("feedate")
    private Date feedate;

    @ExcelProperty(value = "扣费日期")
    private String feeDateStr;

    /**
     * 制单日期
     */
    @ExcelIgnore
    @JsonProperty("docdate")
    private Date docdate;

    @ExcelProperty(value = "制单日期")
    private String docDateStr;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 单证员姓名
     */
    @ExcelProperty(value = "单证员")
    @JsonProperty("empname")
    private String empname;
}
