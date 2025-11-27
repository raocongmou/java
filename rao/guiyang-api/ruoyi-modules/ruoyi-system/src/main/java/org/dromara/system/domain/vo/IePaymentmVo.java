package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IePaymentm;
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
 * 付款单子表视图对象 IE_PaymentM
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePaymentm.class)
public class IePaymentmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("PaymentMID")
    private Long PaymentMID;

    /**
     * 付款单号
     */
    @ExcelProperty(value = "付款单号")
    @JsonProperty("PayNo")
    private String PayNo;

    /**
     * 付款项目（ie_table3x表的refobj = 'costfee')
     */
    @ExcelProperty(value = "付款项目", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "付款项目（ie_table3x表的refobj = 'costfee')")
    @JsonProperty("PayItem")
    private String PayItem;

    /**
     * 付款单据名称
     */
    @ExcelProperty(value = "付款单据名称")
    @JsonProperty("KndDoc")
    private String KndDoc;

    /**
     * 付款单据号
     */
    @ExcelProperty(value = "付款单据号")
    @JsonProperty("DocNo")
    private String DocNo;

    /**
     * 应付款金额
     */
    @ExcelProperty(value = "应付款金额")
    @JsonProperty("DueSum")
    private BigDecimal DueSum;

    /**
     * 实付款金额
     */
    @ExcelProperty(value = "实付款金额")
    @JsonProperty("AccSum")
    private BigDecimal AccSum;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 发票号
     */
    @ExcelProperty(value = "发票号")
    @JsonProperty("InvoicNo")
    private String InvoicNo;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("Deptid")
    private Long Deptid;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("Employeeid")
    private Long Employeeid;

    /**
     * 货款标识（0：费用；1：货款）
     */
    @ExcelProperty(value = "货款标识", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=：费用；1：货款")
    @JsonProperty("AcctCode")
    private String AcctCode;

    /**
     * 付款类型（1：成本支出；0：利润支出）
     */
    @ExcelProperty(value = "付款类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "1=：成本支出；0：利润支出")
    @JsonProperty("paytype")
    private String paytype;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("empid")
    private Long empid;


}
