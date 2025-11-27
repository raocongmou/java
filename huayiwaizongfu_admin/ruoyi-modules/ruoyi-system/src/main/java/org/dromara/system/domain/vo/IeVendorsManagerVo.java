package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeVendorsManager;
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
 * 启信宝主要人员视图对象 ie_vendors_manager
 *
 * @author Xsx
 * @date 2025-03-04
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsManager.class)
public class IeVendorsManagerVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("infoid")
    private Long infoid;

    /**
     * eid关联
     */
    @ExcelProperty(value = "eid关联")
    @JsonProperty("eid")
    private String eid;

    /**
     * 维度
     */
    @ExcelProperty(value = "维度")
    @JsonProperty("changeTablename")
    private String changeTablename;

    /**
     * 类型
     */
    @ExcelProperty(value = "类型")
    @JsonProperty("changeType")
    private String changeType;

    /**
     * 是否历史人员（1是，0否）
     */
    @ExcelProperty(value = "是否历史人员", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "1=是，0否")
    @JsonProperty("isHistory")
    private String isHistory;

    /**
     * 职位
     */
    @ExcelProperty(value = "职位")
    @JsonProperty("jobTitle")
    private String jobTitle;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    @JsonProperty("name")
    private String name;

    /**
     * 股东出资比例
     */
    @ExcelProperty(value = "股东出资比例")
    @JsonProperty("percent1")
    private String percent1;

    /**
     * 股东类型
     */
    @ExcelProperty(value = "股东类型")
    @JsonProperty("stockType")
    private String stockType;

    /**
     * 股东总认缴数
     */
    @ExcelProperty(value = "股东总认缴数")
    @JsonProperty("totalShouldCapiNew")
    private String totalShouldCapiNew;

    /**
     * 股东总实缴币种
     */
    @ExcelProperty(value = "股东总实缴币种")
    @JsonProperty("shouldCurrencyUnit")
    private String shouldCurrencyUnit;


}
