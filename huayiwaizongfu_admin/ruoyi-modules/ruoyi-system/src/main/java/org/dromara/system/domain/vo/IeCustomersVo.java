package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeCustomers;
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
 * 境外客户信息视图对象 ie_customers
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCustomers.class)
public class IeCustomersVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 用户编号
     */
    @ExcelProperty(value = "用户编号")
    @JsonProperty("custno")
    private String custno;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 客户简称
     */
    @ExcelProperty(value = "客户简称")
    @JsonProperty("abbreviation")
    private String abbreviation;

    /**
     * 英文地址
     */
    @ExcelProperty(value = "英文地址")
    @JsonProperty("coaddre")
    private String coaddre;

    /**
     * 国家英文
     */
    @ExcelProperty(value = "国家英文")
    @JsonProperty("countrye")
    private String countrye;

    /**
     * 国家中文
     */
    @ExcelProperty(value = "国家中文")
    @JsonProperty("countryc")
    private String countryc;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String fax;

    /**
     * 电子邮件
     */
    @ExcelProperty(value = "电子邮件")
    @JsonProperty("email")
    private String email;

    /**
     * 移动电话
     */
    @ExcelProperty(value = "移动电话")
    @JsonProperty("BP")
    private String BP;


}
