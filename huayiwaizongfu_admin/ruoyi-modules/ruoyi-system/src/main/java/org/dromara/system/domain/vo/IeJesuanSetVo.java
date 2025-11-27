package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeJesuanSet;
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
 * 出口结算单收汇信息视图对象 ie_jesuan_set
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeJesuanSet.class)
public class IeJesuanSetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("MID")
    private Long MID;

    /**
     * 关联主表主键
     */
    @ExcelProperty(value = "关联主表主键")
    @JsonProperty("SID")
    private Long SID;

    /**
     * 关联的收汇水单明细主键
     */
    @ExcelProperty(value = "关联的收汇水单明细主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 关联的收汇水单主键
     */
    @ExcelProperty(value = "关联的收汇水单主键")
    @JsonProperty("fpkid")
    private Long fpkid;

    /**
     * 收汇单号
     */
    @ExcelProperty(value = "收汇单号")
    @JsonProperty("settlementno")
    private String settlementno;

    /**
     * 结汇日期
     */
    @ExcelProperty(value = "结汇日期")
    @JsonProperty("settlementdate")
    private Date settlementdate;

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
    @JsonProperty("exchangerate")
    private BigDecimal exchangerate;

    /**
     * 入账金额(原币)
     */
    @ExcelProperty(value = "入账金额(原币)")
    @JsonProperty("settlementmoney")
    private BigDecimal settlementmoney;

    /**
     * 折USD汇率
     */
    @ExcelProperty(value = "折USD汇率")
    @JsonProperty("abroadcharge")
    private BigDecimal abroadcharge;

    /**
     * 结算金额(原币)
     */
    @ExcelProperty(value = "结算金额(原币)")
    @JsonProperty("setybamount")
    private BigDecimal setybamount;

    /**
     * 结算金额(USD)
     */
    @ExcelProperty(value = "结算金额(USD)")
    @JsonProperty("setusdamount")
    private BigDecimal setusdamount;

    /**
     * 结算金额(人民币)
     */
    @ExcelProperty(value = "结算金额(人民币)")
    @JsonProperty("setrmbamount")
    private BigDecimal setrmbamount;

    /**
     * 摘要
     */
    @ExcelProperty(value = "摘要")
    @JsonProperty("note")
    private String note;
    /**
     * 付款公司
     */
    @ExcelProperty(value = "付款公司")
    @JsonProperty("cmpid")
    private String cmpid;
    /**
     * 国别
     */
    @ExcelProperty(value = "国别")
    @JsonProperty("countryname")
    private String countryname;




}
