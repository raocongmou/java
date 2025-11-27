package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeTable3x;

import java.io.Serial;
import java.io.Serializable;



/**
 * SQLservice数据字典视图对象 IE_Table3X
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeTable3x.class)
public class IeTable3xVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @ExcelProperty(value = "主键id")
    @JsonProperty("RefID")
    private Long RefID;

    /**
     * 字典类型
     */
    @ExcelProperty(value = "字典类型")
    @JsonProperty("RefObj")
    private String RefObj;

    /**
     * 字典类型编码
     */
    @ExcelProperty(value = "字典类型编码")
    @JsonProperty("refValueCode")
    private String RefValueCode;

    /**
     * 字典类型英文值
     */
    @ExcelProperty(value = "字典类型英文值")
    @JsonProperty("refvalueE")
    private String refvalueE;

    /**
     * 字典类型中文值
     */
    @ExcelProperty(value = "字典类型中文值")
    @JsonProperty("refValue")
    private String RefValue;

    @JsonProperty("uoms")
    private String UOMs;
    @JsonProperty("AcceleKey")
    private String AcceleKey;
    @JsonProperty("OccurTimes")
    private Long OccurTimes;
    @JsonProperty("AcctCode")
    private String AcctCode;
}
