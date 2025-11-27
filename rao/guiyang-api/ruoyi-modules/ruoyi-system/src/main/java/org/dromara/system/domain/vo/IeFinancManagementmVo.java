package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Digits;
import org.dromara.system.domain.IeFinancManagementm;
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
 * 还款明细视图对象 ie_financ_managementm
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeFinancManagementm.class)
public class IeFinancManagementmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 融资管理id
     */
    @ExcelProperty(value = "融资管理id")
    @JsonProperty("fpkid")
    private Long fpkid;

    /**
     * 融资编号
     */
    @ExcelProperty(value = "融资编号")
    @JsonProperty("docno")
    private String docno;

    /**
     * 实际还款日
     */
    @ExcelProperty(value = "实际还款日")
    @JsonProperty("paydate")
    private Date paydate;

    /**
     * 还款金额
     */
    @ExcelProperty(value = "还款金额")
    @JsonProperty("payamount")
    private BigDecimal payamount;

    /**
     * 还款利息
     */
    @ExcelProperty(value = "还款利息")
    @JsonProperty("payamtrest")
    private BigDecimal payamtrest;

    /**
     * 资金成本
     */
    @ExcelProperty(value = "资金成本")
    @JsonProperty("costamt")
    private BigDecimal costamt;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 付款单id
     */
    @ExcelProperty(value = "付款单id")
    @JsonProperty("paysid")
    private Long paysid;

    /**
     * 付款单号
     */
    @ExcelProperty(value = "付款单号")
    @JsonProperty("payno")
    private String payno;


    /**
     * 还款本加息
     */
    @ExcelProperty(value = "还款本加息")
    @JsonProperty("payamountInterest")
    private BigDecimal payamountInterest;


    /**
     * 实际融资收益
     */
    @ExcelProperty(value = "实际融资收益")
    @JsonProperty("incomeFinancing")
    @Digits(integer = 10, fraction = 6)
    private BigDecimal incomeFinancing;


}
