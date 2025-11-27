package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsQxbItemLog;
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
 * 变更记录子视图对象 ie_vendors_qxb_item_log
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsQxbItemLog.class)
public class IeVendorsQxbItemLogVo implements Serializable {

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
     * 监控表
     */
    @ExcelProperty(value = "监控表")
    @JsonProperty("changeTablename")
    private String changeTablename;

    /**
     * 变更字段
     */
    @ExcelProperty(value = "变更字段")
    @JsonProperty("changeField")
    private String changeField;

    /**
     * 字段内容-更新前
     */
    @ExcelProperty(value = "字段内容-更新前")
    @JsonProperty("changeBefore")
    private String changeBefore;

    /**
     * 字段内容-更新后
     */
    @ExcelProperty(value = "字段内容-更新后")
    @JsonProperty("changeAfter")
    private String changeAfter;

    /**
     * 变更id
     */
    @ExcelProperty(value = "变更id")
    @JsonProperty("changeId")
    private String changeId;


    @ExcelProperty(value = "eid")
    @JsonProperty("eid")
    private String eid;


}
