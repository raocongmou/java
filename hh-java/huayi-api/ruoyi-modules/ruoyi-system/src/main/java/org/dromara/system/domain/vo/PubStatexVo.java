package org.dromara.system.domain.vo;

import org.dromara.system.domain.PubStatex;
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
 * 公共州/省视图对象 Pub_StateX
 *
 * @author Xsx
 * @date 2025-03-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = PubStatex.class)
public class PubStatexVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 州/省id
     */
    @ExcelProperty(value = "州/省id")
    @JsonProperty("StateID")
    private Long StateID;

    /**
     * 州/省名称
     */
    @ExcelProperty(value = "州/省名称")
    @JsonProperty("StateName")
    private String StateName;

    /**
     * 州/省英文名称
     */
    @ExcelProperty(value = "州/省英文名称")
    @JsonProperty("StateName_e")
    private String statenameE;

    /**
     * 国家id
     */
    @ExcelProperty(value = "国家id")
    @JsonProperty("CountryID")
    private Long CountryID;

    /**
     * 洲id
     */
    @ExcelProperty(value = "洲id")
    @JsonProperty("ContinentID")
    private Long ContinentID;

    /**
     * 状态码
     */
    @ExcelProperty(value = "状态码")
    @JsonProperty("Statecode")
    private String Statecode;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("control")
    private String control;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;


}
