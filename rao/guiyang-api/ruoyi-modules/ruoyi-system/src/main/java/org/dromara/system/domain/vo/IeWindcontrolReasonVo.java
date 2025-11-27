package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeWindcontrolReason;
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
import java.util.List;


/**
 * 风控事由视图对象 ie_windcontrol_reason
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeWindcontrolReason.class)
public class IeWindcontrolReasonVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 风控事由id 主键（sequencename = ‘ie_wind_reasonid’）
     */
    @ExcelProperty(value = "风控事由id 主键", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "s=equencename,==,‘=ie_wind_reasonid’")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 风控单ID
     */
    @ExcelProperty(value = "风控单ID")
    @JsonProperty("fpkid")
    private Long fpkid;

    /**
     * 风控事由代码
     */
    @ExcelProperty(value = "风控事由代码")
    @JsonProperty("windcode")
    private String windcode;

    /**
     * 风控事由代码
     */
    @ExcelProperty(value = "风控事由代码")
    @JsonProperty("windreason")
    private String windreason;

    /**
     * 新建时的系统日期
     */
    @ExcelProperty(value = "新建时的系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


    List<IeWindcontrolReasonDetailVo> ieWindcontrolReasonDetails;


}
