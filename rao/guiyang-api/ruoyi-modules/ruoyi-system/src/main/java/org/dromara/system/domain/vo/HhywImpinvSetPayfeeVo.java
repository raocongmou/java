package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpinvSetPayfee;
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
 * 结算单付款费用信息视图对象 hhyw_impinv_set_payfee
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpinvSetPayfee.class)
public class HhywImpinvSetPayfeeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 主表ID
     */
    @ExcelProperty(value = "主表ID")
    @JsonProperty("settleid")
    private Long settleid;

    /**
     * 主表结算单号
     */
    @ExcelProperty(value = "主表结算单号")
    @JsonProperty("settleno")
    private String settleno;

    /**
     * 付款单号
     */
    @ExcelProperty(value = "付款单号")
    @JsonProperty("payno")
    private String payno;

    /**
     * 付款单明细ID
     */
    @ExcelProperty(value = "付款单明细ID")
    @JsonProperty("paymentmid")
    private Long paymentmid;

    /**
     * 原币金额
     */
    @ExcelProperty(value = "原币金额")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @ExcelProperty(value = "CNY金额")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 单据类型
     */
    @ExcelProperty(value = "单据类型")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 付款项目
     */
    @ExcelProperty(value = "付款项目")
    @JsonProperty("payitem")
    private String payitem;

    /**
     * 付款日期
     */
    @ExcelProperty(value = "付款日期")
    @JsonProperty("paydate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date paydate;

    /**
     * 付款方式
     */
    @ExcelProperty(value = "付款方式")
    @JsonProperty("paymode")
    private String paymode;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 费用货款标识 0 费用 1 货款
     */
    @ExcelProperty(value = "费用货款标识 0 费用 1 货款")
    @JsonProperty("acctcode")
    private String acctcode;

    /**
     * 收款单位编码
     */
    @ExcelProperty(value = "收款单位编码")
    @JsonProperty("custno")
    private String custno;

    /**
     * 收款单位名称
     */
    @ExcelProperty(value = "收款单位名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("refno")
    private String refno;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;


}
