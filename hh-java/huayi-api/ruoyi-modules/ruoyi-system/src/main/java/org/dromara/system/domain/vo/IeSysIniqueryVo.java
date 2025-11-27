package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeSysIniquery;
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
 * IE_sys_IniQuery查询拼接语句视图对象 IE_sys_IniQuery
 *
 * @author Xsx
 * @date 2025-01-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeSysIniquery.class)
public class IeSysIniqueryVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ObjectNo
     */
    @ExcelProperty(value = "ObjectNo")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     * WinType
     */
    @ExcelProperty(value = "WinType")
    @JsonProperty("WinType")
    private String WinType;

    /**
     * Syntax1
     */
    @ExcelProperty(value = "Syntax1")
    @JsonProperty("Syntax1")
    private String Syntax1;

    /**
     * Syntax2
     */
    @ExcelProperty(value = "Syntax2")
    @JsonProperty("Syntax2")
    private String Syntax2;

    /**
     * UseFlag
     */
    @ExcelProperty(value = "UseFlag")
    @JsonProperty("UseFlag")
    private String UseFlag;

    /**
     * Contral
     */
    @ExcelProperty(value = "Contral")
    @JsonProperty("Contral")
    private String Contral;


}
