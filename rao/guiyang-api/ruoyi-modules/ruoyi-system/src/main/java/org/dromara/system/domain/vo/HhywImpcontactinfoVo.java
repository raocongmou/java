package org.dromara.system.domain.vo;

import org.dromara.system.domain.HhywImpcontactinfo;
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
 * 联系信息明细视图对象 hhyw_impcontactinfo
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpcontactinfo.class)
public class HhywImpcontactinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @JsonProperty("coname")
    private String coname;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("coaddr")
    private String coaddr;

    /**
     * 国家
     */
    @ExcelProperty(value = "国家")
    @JsonProperty("country")
    private String country;

    /**
     * 州/省
     */
    @ExcelProperty(value = "州/省")
    @JsonProperty("state")
    private String state;

    /**
     * 城市
     */
    @ExcelProperty(value = "城市")
    @JsonProperty("city")
    private String city;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("contact")
    private String contact;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
    @JsonProperty("email")
    private String email;

    /**
     * 邮编
     */
    @ExcelProperty(value = "邮编")
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 关联主表ID
     */
    @ExcelProperty(value = "关联主表ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 联系信息表ID
     */
    @ExcelProperty(value = "联系信息表ID")
    @JsonProperty("continfoid")
    private Long continfoid;

    /**
     * 记录类型，B 公司 C 客户 A 委托方
     */
    @ExcelProperty(value = "记录类型，B 公司 C 客户 A 委托方")
    @JsonProperty("controla")
    private String controla;


}
