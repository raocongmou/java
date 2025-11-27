package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.BankRemittanceRec;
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
 * 【请填写功能名称】视图对象 bank_remittance_rec
 *
 * @author Xsx
 * @date 2025-02-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = BankRemittanceRec.class)
public class BankRemittanceRecVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String ORISEQ;

    /**
     * 本方单位
     */
    @ExcelProperty(value = "本方单位")
    @JsonProperty("ACTNAM")
    private String ACTNAM;

    /**
     * 本方账号
     */
    @ExcelProperty(value = "本方账号")
    @JsonProperty("ACTNBR")
    private String ACTNBR;

    /**
     * 银行流水号
     */
    @ExcelProperty(value = "银行流水号")
    @JsonProperty("BNKFLW")
    private String BNKFLW;

    /**
     * 交易日期
     */
    @ExcelProperty(value = "交易日期")
    @JsonProperty("BNKTIM")
    private Date BNKTIM;

    /**
     * 对方账号
     */
    @ExcelProperty(value = "对方账号")
    @JsonProperty("OTHACT")
    private String OTHACT;

    /**
     * 对方单位
     */
    @ExcelProperty(value = "对方单位")
    @JsonProperty("OTHNAM")
    private String OTHNAM;

    /**
     * 对方开户行
     */
    @ExcelProperty(value = "对方开户行")
    @JsonProperty("OTHOPN")
    private String OTHOPN;

    /**
     * 收汇金额
     */
    @ExcelProperty(value = "收汇金额")
    @JsonProperty("TRSBAL")
    private BigDecimal TRSBAL;

    /**
     * 用途
     */
    @ExcelProperty(value = "用途")
    @JsonProperty("NUSAGE")
    private String NUSAGE;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("CCYNBR")
    private String CCYNBR;

    /**
     * 单据类型
     */
    @ExcelProperty(value = "单据类型")
    @JsonProperty("doctype")
    private String doctype;

    /**
     * 收汇水单号
     */
    @ExcelProperty(value = "收汇水单号")
    @JsonProperty("setno")
    private String setno;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;


}
