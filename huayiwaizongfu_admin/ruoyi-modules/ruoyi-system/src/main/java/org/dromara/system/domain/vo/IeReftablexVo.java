package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeReftablex;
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
 * 业务基础数据主视图对象 IE_RefTableX
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeReftablex.class)
public class IeReftablexVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("RefID")
    private Long RefID;

    /**
     * 业务类型
     */
    @ExcelProperty(value = "业务类型")
    @JsonProperty("RefObj")
    private String RefObj;

    /**
     * 业务类型名称
     */
    @ExcelProperty(value = "业务类型名称")
    @JsonProperty("RefValue")
    private String RefValue;

    /**
     * 业务类型英文名
     */
    @ExcelProperty(value = "业务类型英文名")
    @JsonProperty("RefValue_e")
    private String refvalueE;

    /**
     * 业务类型备注
     */
    @ExcelProperty(value = "业务类型备注")
    @JsonProperty("Class")
    private String Classs;


}
