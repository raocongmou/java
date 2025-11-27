package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IeInsurratet;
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
 * 保险公司保险费率视图对象 IE_InsurRateT
 *
 * @author skype
 * @date 2025-03-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInsurratet.class)
public class IeInsurratetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
//    @JsonProperty("InsurRateID")
    private Long insurRateID;

    /**
     * 保险公司号
     */
    @ExcelProperty(value = "保险公司号")
//    @JsonProperty("InsurCoNo")
    private String insurCoNo;

    /**
     * 保险险种
     */
    @ExcelProperty(value = "保险险种")
//    @JsonProperty("InsurType")
    private String insurType;

    /**
     * 保险地区
     */
    @ExcelProperty(value = "保险地区")
//    @JsonProperty("InsurRegion")
    private String insurRegion;

    /**
     * 被保货物
     */
    @ExcelProperty(value = "被保货物")
//    @JsonProperty("InsurGoods")
    private String insurGoods;

    /**
     * 保险费率
     */
    @ExcelProperty(value = "保险费率")
//    @JsonProperty("InsurRate")
    private BigDecimal insurRate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
//    @JsonProperty("CompensateRate")
    private BigDecimal compensateRate;

    /**
     * 保险条款
     */
    @ExcelProperty(value = "保险条款")
//    @JsonProperty("InsurTerm")
    private String insurTerm;

    /**
     * 备忘录
     */
    @ExcelProperty(value = "备忘录")
//    @JsonProperty("remark")
    private String remark;


}
