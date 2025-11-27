package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeJesuanPay;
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
 * 出口结算单付款信息视图对象 ie_jesuan_pay
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeJesuanPay.class)
public class IeJesuanPayVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("MID")
    private Long MID;

    /**
     * 主表主键
     */
    @ExcelProperty(value = "主表主键")
    @JsonProperty("SID")
    private Long SID;

    /**
     * 付款明细id
     */
    @ExcelProperty(value = "付款明细id")
    @JsonProperty("PaymentMID")
    private Long PaymentMID;

    /**
     * 付款单号
     */
    @ExcelProperty(value = "付款单号")
    @JsonProperty("payno")
    private String payno;

    /**
     * 付款日期
     */
    @ExcelProperty(value = "付款日期")
    @JsonProperty("duepaydate")
    private Date duepaydate;

    /**
     * 收款单位
     */
    @ExcelProperty(value = "收款单位")
    @JsonProperty("rcvconame")
    private String rcvconame;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 折RMB汇率
     */
    @ExcelProperty(value = "折RMB汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("dueamount")
    private BigDecimal dueamount;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("payybamount")
    private BigDecimal payybamount;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("payrmbamount")
    private BigDecimal payrmbamount;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("note")
    private String note;
    /**
     * 往来编码
     */
    @ExcelProperty(value = "往来编码")
    @JsonProperty("companyno")
    private String companyno;


}
