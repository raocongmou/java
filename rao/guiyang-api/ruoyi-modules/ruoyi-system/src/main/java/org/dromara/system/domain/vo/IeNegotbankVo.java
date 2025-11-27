package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeNegotbank;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;


/**
 * 【请填写功能名称】视图对象 IE_NegotBank
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeNegotbank.class)
public class IeNegotbankVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 银行简称
     */
    @ExcelProperty(value = "银行简称")
    @JsonProperty("negoBankAbb")
    private String NegoBankAbb;

    @ExcelProperty(value = "使用标志")
    @JsonProperty("usageFlagName")
    private String UsageFlagName;

    @ExcelProperty("币种")
    private String CurrencyCodeName;

    @ExcelProperty(value = "授信许可")
    @JsonProperty("csFlagName")
    private String CSflagName;

    /**
     * 授信额度
     */
    @ExcelProperty(value = "授信额度")
    @JsonProperty("criditSum")
    private BigDecimal CriditSum;

    @ExcelProperty("授信天数")
    @JsonProperty("csDate")
    private Long CSDate;

    /**
     * 银行账号
     */
    @ExcelProperty("银行账号")
    private String accountNo;

    /**
     * 银行中文全称
     */
    @ExcelProperty("银行中文全称")
    private String NegoBankNameC;


    @ExcelProperty("公司简称")
    private String conamejcName;

    /**
     * 银行英文全称
     */
    @ExcelProperty("银行英文全称")
    private String NegoBankNameE;

    /**
     * 银行中文全称
     */
    @ExcelProperty(value = "银行中文全称")
    @JsonProperty("kembm")
    private String Kembm;

    /**
     * 使用标志
     */
    @JsonProperty("usageFlag")
    private String UsageFlag;

    /**
     * 信用贷款可证
     */
    @JsonProperty("csFlag")
    private String CSflag;

    /**
     * 所属银行
     */
    @JsonProperty("ownbank")
    private String ownbank;

    @JsonProperty("currencyCode")
    private String CurrencyCode;

    @JsonProperty("conamejc")
    private String conamejc;

}
