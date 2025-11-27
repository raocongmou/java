package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IeProducttaxrate;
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
 * 商品库税率表视图对象 ie_producttaxrate
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeProducttaxrate.class)
public class IeProducttaxrateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pdtrid")
    private Long pdtrid;

    /**
     * 商品ID
     */
    @ExcelProperty(value = "商品ID")
    @JsonProperty("pdtid")
    private Long pdtid;

    /**
     * 增值税退税率
     */
    @ExcelProperty(value = "增值税退税率")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * 消费税退税率
     */
    @ExcelProperty(value = "消费税退税率")
    @JsonProperty("dtrc")
    private BigDecimal dtrc;

    /**
     * 增值税征税率
     */
    @ExcelProperty(value = "增值税征税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 消费税征税率
     */
    @ExcelProperty(value = "消费税征税率")
    @JsonProperty("trc")
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @ExcelProperty(value = "关税税率")
    @JsonProperty("trcst")
    private BigDecimal trcst;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("contrl1")
    private String contrl1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("contrl2")
    private String contrl2;


}
