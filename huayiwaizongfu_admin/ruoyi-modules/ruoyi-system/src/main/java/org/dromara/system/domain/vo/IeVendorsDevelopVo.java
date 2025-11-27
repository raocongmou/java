package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsDevelop;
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
 * 启信宝对外投资视图对象 ie_vendors_develop
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsDevelop.class)
public class IeVendorsDevelopVo implements Serializable {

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
     * 插入时间
     */
    @ExcelProperty(value = "插入时间")
    @JsonProperty("insertDate")
    private Date insertDate;

    /**
     * 许可文件编号
     */
    @ExcelProperty(value = "许可文件编号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 许可文件名称
     */
    @ExcelProperty(value = "许可文件名称")
    @JsonProperty("ordername")
    private String ordername;

    /**
     * 有效期开始
     */
    @ExcelProperty(value = "有效期开始")
    @JsonProperty("startDate")
    private Date startDate;

    /**
     * 有效期结束
     */
    @ExcelProperty(value = "有效期结束")
    @JsonProperty("endDate")
    private Date endDate;

    /**
     * 许可机关/本轮投资人
     */
    @ExcelProperty(value = "许可机关/本轮投资人")
    @JsonProperty("department")
    private String department;

    /**
     * 对外投资信息/许可内容/融资金额
     */
    @ExcelProperty(value = "对外投资信息/许可内容/融资金额")
    @JsonProperty("content")
    private String content;

    /**
     * 状态/融资轮次
     */
    @ExcelProperty(value = "状态/融资轮次")
    @JsonProperty("status")
    private String status;

    /**
     * 标题
     */
    @ExcelProperty(value = "标题")
    @JsonProperty("title")
    private String title;

    /**
     * 角色
     */
    @ExcelProperty(value = "角色")
    @JsonProperty("role")
    private String role;

    /**
     * 地区名称
     */
    @ExcelProperty(value = "地区名称")
    @JsonProperty("areaName")
    private String areaName;

    /**
     * 发布时间/融资日期
     */
    @ExcelProperty(value = "发布时间/融资日期")
    @JsonProperty("date1")
    private Date date1;


}
