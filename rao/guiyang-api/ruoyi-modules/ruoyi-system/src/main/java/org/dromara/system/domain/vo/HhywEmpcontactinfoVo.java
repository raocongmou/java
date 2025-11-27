package org.dromara.system.domain.vo;

import org.dromara.system.domain.HhywEmpcontactinfo;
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
 * 联系信息视图对象 hhyw_empcontactinfo
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywEmpcontactinfo.class)
public class HhywEmpcontactinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkId")
    private Long pkId;

    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @JsonProperty("coName")
    private String coName;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("coAddr")
    private String coAddr;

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
    @JsonProperty("zipCode")
    private String zipCode;

    /**
     * 关联主表ID
     */
    @ExcelProperty(value = "关联主表ID")
    @JsonProperty("empOrderSid")
    private Long empOrderSid;

    /**
     * 联系信息表ID
     */
    @ExcelProperty(value = "联系信息表ID")
    @JsonProperty("continfoId")
    private Long continfoId;

    /**
     * 记录类型，B 公司 C 客户 A 委托方
     */
    @ExcelProperty(value = "记录类型，B 公司 C 客户 A 委托方")
    @JsonProperty("controla")
    private String controla;


}
