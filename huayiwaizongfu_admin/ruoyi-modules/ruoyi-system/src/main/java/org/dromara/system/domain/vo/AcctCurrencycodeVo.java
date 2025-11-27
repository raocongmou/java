package org.dromara.system.domain.vo;

import org.dromara.system.domain.AcctCurrencycode;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;



/**
 * 币种视图对象 Acct_CurrencyCode
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AcctCurrencycode.class)
public class AcctCurrencycodeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 币符
     */
    @ExcelProperty(value = "币符")
    private String currencycode;

    /**
     * 符号
     */
    @ExcelProperty(value = "符号")
    private String currencysym;

    /**
     * 中文名称
     */
    @ExcelProperty(value = "中文名称")
    private String currencyname;

    /**
     * 英文名称
     */
    @ExcelProperty(value = "英文名称")
    private String currencynameE;

    /**
     * 类型（0：普通币种；1：统计比；2：本位币）
     */
    @ExcelProperty(value = "类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=：普通币种；1：统计比；2：本位币")
    private String jiz;

    /**
     * 兑换单位
     */
    @ExcelProperty(value = "兑换单位")
    private String currencyunit;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long intsid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    private String ecomcode;


}
