package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.TCodes;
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
 * 海关基础数据详情视图对象 t_codes
 *
 * @author Xsx
 * @date 2025-01-09
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TCodes.class)
public class TCodesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 编码分类
     */
    @ExcelProperty(value = "编码分类")
    @JsonProperty("codeobj")
    private String codeobj;

    /**
     * 编码分类中文备注
     */
    @ExcelProperty(value = "编码分类中文备注")
    @JsonProperty("codeobjdesc")
    private String codeobjdesc;

    /**
     * 编码值
     */
    @ExcelProperty(value = "编码值")
    @JsonProperty("code")
    private String code;

    /**
     * 中文名称
     */
    @ExcelProperty(value = "中文名称")
    @JsonProperty("namec")
    private String namec;

    /**
     * 英文名称
     */
    @ExcelProperty(value = "英文名称")
    @JsonProperty("namee")
    private String namee;

    /**
     * 简称
     */
    @ExcelProperty(value = "简称")
    @JsonProperty("abbr")
    private String abbr;

    /**
     * 编码值1
     */
    @ExcelProperty(value = "编码值1")
    @JsonProperty("code1")
    private String code1;

    /**
     * 中文名称1
     */
    @ExcelProperty(value = "中文名称1")
    @JsonProperty("namec1")
    private String namec1;

    /**
     * 英文名称1
     */
    @ExcelProperty(value = "英文名称1")
    @JsonProperty("namee1")
    private String namee1;

    /**
     * 简称1
     */
    @ExcelProperty(value = "简称1")
    @JsonProperty("abbr1")
    private String abbr1;

    /**
     * 转换率
     */
    @ExcelProperty(value = "转换率")
    @JsonProperty("rate")
    private BigDecimal rate;

    /**
     * 使用标识符（0废弃，1使用）
     */
    @ExcelProperty(value = "使用标识符", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=废弃，1使用")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 地区
     */
    @ExcelProperty(value = "地区")
    @JsonProperty("attr1")
    private String attr1;


}
