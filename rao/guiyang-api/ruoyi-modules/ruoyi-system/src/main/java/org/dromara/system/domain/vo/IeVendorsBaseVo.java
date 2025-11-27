package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsBase;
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
 * 启信宝经营信息视图对象 ie_vendors_base
 *
 * @author Xsx
 * @date 2025-03-05
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsBase.class)
public class IeVendorsBaseVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("infoid")
    private Long infoid;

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
     * eid关联
     */
    @ExcelProperty(value = "eid关联")
    @JsonProperty("eid")
    private String eid;

    /**
     * 公告号
     */
    @ExcelProperty(value = "公告号")
    @JsonProperty("number")
    private String number;

    /**
     * 专利名称
     */
    @ExcelProperty(value = "专利名称")
    @JsonProperty("name")
    private String name;

    /**
     * 描述
     */
    @ExcelProperty(value = "描述")
    @JsonProperty("brief")
    private String brief;

    /**
     * 公告日期
     */
    @ExcelProperty(value = "公告日期")
    @JsonProperty("date1")
    private Date date1;

    /**
     * 专利类型
     */
    @ExcelProperty(value = "专利类型")
    @JsonProperty("type_name1")
    private String typeName1;

    @JsonProperty("status1")
    private String status1;


}
