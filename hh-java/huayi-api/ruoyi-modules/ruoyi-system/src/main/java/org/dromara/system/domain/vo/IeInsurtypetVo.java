package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IeInsurtypet;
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
 * 保险险种管理视图对象 IE_InsurTypeT
 *
 * @author skype
 * @date 2025-03-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInsurtypet.class)
public class IeInsurtypetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险险种
     */
    @ExcelProperty(value = "保险险种")
//    // @JsonProperty("InsurType")
    private String insurType;

    /**
     * 中文名称
     */
    @ExcelProperty(value = "中文名称")
    // @JsonProperty("InsurTypNameC")
    private String insurTypNameC;

    /**
     * 英文名称
     */
    @ExcelProperty(value = "英文名称")
    // @JsonProperty("InsurTypNameE")
    private String insurTypNameE;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    // @JsonProperty("Insurgoodrate")
    private BigDecimal insurgoodrate;

    /**
     * 保险条款说明中文
     */
    @ExcelProperty(value = "保险条款说明中文")
    // @JsonProperty("InsurTermC")
    private String insurTermC;

    /**
     * 保险条款说明英文
     */
    @ExcelProperty(value = "保险条款说明英文")
    // @JsonProperty("InsurTermE")
    private String insurTermE;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    // @JsonProperty("contrla")
    private String contrla;


}
