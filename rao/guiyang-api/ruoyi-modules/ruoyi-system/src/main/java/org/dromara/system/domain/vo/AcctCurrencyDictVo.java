package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.AcctCurrencyDict;

import java.io.Serial;
import java.io.Serializable;





/**
 * 币种字典视图对象 acct_currency_dict
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AcctCurrencyDict.class)
public class AcctCurrencyDictVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 货币代码（如USD、CNY）
     */
    @ExcelProperty(value = "货币代码", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如=USD、CNY")
    //@JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 货币名称（如美元、人民币）
     */
    @ExcelProperty(value = "货币名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如=美元、人民币")
    //@JsonProperty("currency_name")
    private String currencyName;

    /**
     * 发行国家/地区
     */
    @ExcelProperty(value = "发行国家/地区")
    //@JsonProperty("country")
    private String country;

    /**
     * 货币符号（如$、¥）
     */
    @ExcelProperty(value = "货币符号", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "如=$、¥")
    //@JsonProperty("currency_symbol")
    private String currencySymbol;

    /**
     * 汇率单位（默认100外币）
     */
    @ExcelProperty(value = "汇率单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "默=认100外币")
    //@JsonProperty("unit")
    private Long unit;

    /**
     * 是否活跃（1-是，0-否）
     */
    @ExcelProperty(value = "是否活跃", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "1=-是，0-否")
    //@JsonProperty("is_active")
    private Long isActive;

    /**
     * 货币英文名称
     */
    @ExcelProperty(value = "货币英文名称")
    //@JsonProperty("currency_english_name")
    private String currencyEnglishName;


}
