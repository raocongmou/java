package org.dromara.system.domain.vo;

import org.dromara.system.domain.HrTable3x;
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
 * 用户属性视图对象 HR_Table3X
 *
 * @author Xsx
 * @date 2025-02-26
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HrTable3x.class)
public class HrTable3xVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("RefID")
    private Long RefID;

    /**
     * 分类
     */
    @ExcelProperty(value = "分类")
    @JsonProperty("RefObj")
    private String RefObj;

    /**
     * 编码值
     */
    @ExcelProperty(value = "编码值")
    @JsonProperty("RefValueCode")
    private String RefValueCode;

    /**
     * 英文
     */
    @ExcelProperty(value = "英文")
    @JsonProperty("RefValue_e")
    private String refvalueE;

    /**
     * 中文
     */
    @ExcelProperty(value = "中文")
    @JsonProperty("RefValue")
    private String RefValue;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AcceleKey")
    private String AcceleKey;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("OccurTimes")
    private Long OccurTimes;

    /**
     * 是否使用
     */
    @ExcelProperty(value = "是否使用")
    @JsonProperty("used")
    private Long used;


}
