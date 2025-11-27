package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsChange;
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
 * 更名信息视图对象 ie_vendors_change
 *
 * @author Xsx
 * @date 2025-03-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsChange.class)
public class IeVendorsChangeVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 关联字段
     */
    @ExcelProperty(value = "关联字段")
    @JsonProperty("vendorno")
    private String vendorno;

    /**
     * 更名钱名称
     */
    @ExcelProperty(value = "更名钱名称")
    @JsonProperty("conamec")
    private String conamec;

    /**
     * 更名后名称
     */
    @ExcelProperty(value = "更名后名称")
    @JsonProperty("newname")
    private String newname;

    /**
     * 更名后简称
     */
    @ExcelProperty(value = "更名后简称")
    @JsonProperty("newabb")
    private String newabb;

    /**
     * 更名人
     */
    @ExcelProperty(value = "更名人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 更名人
     */
    @ExcelProperty(value = "更名人")
    @JsonProperty("sysdate")
    private Date sysdate;


}
