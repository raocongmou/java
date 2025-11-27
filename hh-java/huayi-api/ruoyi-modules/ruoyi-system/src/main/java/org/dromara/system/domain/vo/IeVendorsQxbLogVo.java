package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsQxbLog;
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
 * 变更记录视图对象 ie_vendors_qxb_log
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsQxbLog.class)
public class IeVendorsQxbLogVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("logid")
    private Long logid;

    /**
     * 所属运输公司名称（中）
     */
    @ExcelProperty(value = "所属运输公司名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("name")
    private String name;

    /**
     * 变更时间
     */
    @ExcelProperty(value = "变更时间")
    @JsonProperty("changeDate")
    private Date changeDate;

    /**
     * 变更类型
     */
    @ExcelProperty(value = "变更类型")
    @JsonProperty("changeType")
    private String changeType;

    /**
     * 监控维度
     */
    @ExcelProperty(value = "监控维度")
    @JsonProperty("changeTablename")
    private String changeTablename;

    /**
     * 变更字段
     */
    @ExcelProperty(value = "变更字段")
    @JsonProperty("changeFields")
    private String changeFields;

    /**
     * 变更前内容
     */
    @ExcelProperty(value = "变更前内容")
    @JsonProperty("changeBefore")
    private String changeBefore;

    /**
     * 变更后内容
     */
    @ExcelProperty(value = "变更后内容")
    @JsonProperty("changeAfter")
    private String changeAfter;

    /**
     * 创建时间
     */
    @ExcelProperty(value = "创建时间")
    @JsonProperty("insertDate")
    private Date insertDate;

    /**
     * 已阅标识
     */
    @ExcelProperty(value = "已阅标识")
    @JsonProperty("readflag")
    private Long readflag;

    /**
     * 阅读时间
     */
    @ExcelProperty(value = "阅读时间")
    @JsonProperty("readdate")
    private Date readdate;

    /**
     * 阅读人
     */
    @ExcelProperty(value = "阅读人")
    @JsonProperty("readman")
    private Long readman;


    @ExcelProperty(value = "eid")
    @JsonProperty("eid")
    private String eid;


}
