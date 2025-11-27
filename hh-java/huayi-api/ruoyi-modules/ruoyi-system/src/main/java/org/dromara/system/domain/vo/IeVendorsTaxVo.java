package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsTax;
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
 * 启信宝税务信息视图对象 ie_vendors_tax
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsTax.class)
public class IeVendorsTaxVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("infoid")
    private Long infoid;

    /**
     * eid关联
     */
    @ExcelProperty(value = "eid关联")
    @JsonProperty("eid")
    private String eid;

    /**
     * 是否具有一般纳税人资格
     */
    @ExcelProperty(value = "是否具有一般纳税人资格")
    @JsonProperty("has_qualific")
    private String hasQualific;

    /**
     * 纳税人资格认定日期
     */
    @ExcelProperty(value = "纳税人资格认定日期")
    @JsonProperty("judge_date")
    private Date judgeDate;

    /**
     * 主管税务机关
     */
    @ExcelProperty(value = "主管税务机关")
    @JsonProperty("manage_organ")
    private String manageOrgan;

    /**
     * 纳税人资格
     */
    @ExcelProperty(value = "纳税人资格")
    @JsonProperty("qualification")
    private String qualification;

    /**
     * A级纳税人评定年份
     */
    @ExcelProperty(value = "A级纳税人评定年份")
    @JsonProperty("year1")
    private String year1;

    /**
     * 维度
     */
    @ExcelProperty(value = "维度")
    @JsonProperty("changeTablename")
    private String changeTablename;

    /**
     * 记录类型（新增）
     */
    @ExcelProperty(value = "记录类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "新=增")
    @JsonProperty("changeType")
    private String changeType;


}
