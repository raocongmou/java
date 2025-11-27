package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeWindcontrolPdt;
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
 * 风控商品大类视图对象 ie_windcontrol_pdt
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeWindcontrolPdt.class)
public class IeWindcontrolPdtVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 风控单ID
     */
    @ExcelProperty(value = "风控单ID")
    @JsonProperty("fpkid")
    private Long fpkid;

    /**
     * 商品大类编码
     */
    @ExcelProperty(value = "商品大类编码")
    @JsonProperty("pdtclass")
    private String pdtclass;

    /**
     * 商品大类名称（中文）
     */
    @ExcelProperty(value = "商品大类名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=文")
    @JsonProperty("pdtnamec")
    private String pdtnamec;

    /**
     * 商品大类名称（英文）
     */
    @ExcelProperty(value = "商品大类名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=文")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 新建时的系统日期
     */
    @ExcelProperty(value = "新建时的系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


}
