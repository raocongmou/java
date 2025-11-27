package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HrWorkexperience;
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
 * 合作方资料视图对象 HR_WorkExperience
 *
 * @author Xsx
 * @date 2025-06-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HrWorkexperience.class)
public class HrWorkexperienceVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("WorkExperienceID")
    private Long WorkExperienceID;

    /**
     * 用户id
     */
    @ExcelProperty(value = "用户id")
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    @JsonProperty("StartDate")
    private Date StartDate;

    /**
     * 交接日期
     */
    @ExcelProperty(value = "交接日期")
    @JsonProperty("EndDate")
    private Date EndDate;

    /**
     * 项目
     */
    @ExcelProperty(value = "项目")
    @JsonProperty("WorkUnitName")
    private String WorkUnitName;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WorkAddress")
    private String WorkAddress;

    /**
     * 份数
     */
    @ExcelProperty(value = "份数")
    @JsonProperty("BusinessTypeID")
    private Long BusinessTypeID;

    /**
     * 有无
     */
    @ExcelProperty(value = "有无")
    @JsonProperty("JobTitleID")
    private String JobTitleID;

    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty("JobDutyID")
    private String JobDutyID;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("JobPostID")
    private String JobPostID;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ChangeReason")
    private String ChangeReason;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Income")
    private BigDecimal Income;

    /**
     * 是否交接
     */
    @ExcelProperty(value = "是否交接")
    @JsonProperty("Superior")
    private String Superior;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("SpecialAccomplish")
    private String SpecialAccomplish;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Remarks")
    private String Remarks;
    /**
     * 录入人名字
     */
    @JsonProperty("empname")
    private String empname;
}
