package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 进项发票视图对象 ie_po_inv_net
 *
 * @author Xsx
 * @date 2025-02-25
 */
@Data
@ExcelIgnoreUnannotated
//@AutoMapper(target = IePoInvNet.class)
public class IePoInvNetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 1
     */
    @ExcelProperty(value = "主键ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 1
     */
    @ExcelProperty(value = "核销状态")
    @JsonProperty("flagLy")
    private String flagLy;

    /**
     * 1
     */
    @ExcelProperty(value = "认证状态")
    @JsonProperty("rzFlag")
    private String rzFlag;

    /**
     * 1
     */
    @ExcelProperty(value = "发票类型")
    @JsonProperty("poInvType")
    private String poInvType;

    /**
     * 1
     */
    @ExcelProperty(value = "发票代码")
    @JsonProperty("poInvoiceCode")
    private String poInvoiceCode;

    /**
     * 1
     */
    @ExcelProperty(value = "发票号码")
    @JsonProperty("poInvoiceNo")
    private String poInvoiceNo;

    /**
     * 1
     */
    @ExcelProperty(value = "发票分类")
    @JsonProperty("erpInvClass")
    private String erpInvClass;

    /**
     * 1
     */
    @ExcelProperty(value = "货物发票类型")
    @JsonProperty("erpInvType")
    private String erpInvType;

    /**
     * 1
     */
    @ExcelProperty(value = "付款单标记")
    @JsonProperty("erpInvPay")
    private Long erpInvPay;


    /**
     * 1
     */
    @ExcelProperty(value = "发票日期")
    @JsonProperty("poInvoiceDate")
    private Date poInvoiceDate;

    /**
     * 1
     */
    @ExcelProperty(value = "购方简称")
    @JsonProperty("orgCoNo")
    private String orgCoNo;

    /**
     * 1
     */
    @ExcelProperty(value = "销方名称")
    @JsonProperty("salerName1")
    private String salerName1;

    /**
     * 1
     */
    @ExcelProperty(value = "往来单位编码")
    @JsonProperty("salerVendorNo")
    private String salerVendorNo;


    /**
     * 1
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 1
     */
    @ExcelProperty(value = "税额")
    @JsonProperty("amountTax")
    private BigDecimal amountTax;


    /**
     * 1
     */
    @ExcelProperty(value = "开票备注")
    @JsonProperty("remark")
    private String remark;


    /**
     * 1
     */
    @ExcelProperty(value = "认领时间")
    @JsonProperty("rlDatetime")
    private Date rlDatetime;

    /**
     * 1
     */
    @ExcelProperty(value = "销售方税号")
    @JsonProperty("salerTaxNo")
    private String salerTaxNo;


    /**
     * 1
     */
    @ExcelProperty(value = "购买方名称")
    @JsonProperty("buyerName")
    private String buyerName;


    /**
     * 1
     */
    @ExcelProperty(value = "认领部门")
    @JsonProperty("orgNo")
    private String orgNo;


    /**
     * 1
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("employeeNo")
    private String employeeNo;


    /**
     * 1
     */
    @ExcelProperty(value = "认领人")
    @JsonProperty("empNo")
    private String empNo;


    /**
     * 1
     */
    @ExcelProperty(value = "认证类型")
    @JsonProperty("rzType")
    private String rzType;

    /**
     * 1
     */
    @ExcelProperty(value = "认证所属期")
    @JsonProperty("rzBelongTime")
    private String rzBelongTime;


    /**
     * 1
     */
    @ExcelProperty(value = "发票总数量")
    @JsonProperty("qtySum")
    private BigDecimal qtySum;


    /**
     * 1
     */
    @ExcelProperty(value = "核销总数量")
    @JsonProperty("qtySumGx")
    private BigDecimal qtySumGx;


}
