package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeWindcontrolAttention;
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
 * 持续关注视图对象 ie_windcontrol_attention
 *
 * @author Xsx
 * @date 2025-03-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeWindcontrolAttention.class)
public class IeWindcontrolAttentionVo implements Serializable {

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
     * 项目
     */
    @ExcelProperty(value = "项目")
    @JsonProperty("attitem")
    private String attitem;

    /**
     * 勾选（0/1)，默认0
     */
    @ExcelProperty(value = "勾选", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "勾选（0/1)，默认0")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 默认0
     */
    @ExcelProperty(value = "默认0")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 新建时的系统日期
     */
    @ExcelProperty(value = "新建时的系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


}
