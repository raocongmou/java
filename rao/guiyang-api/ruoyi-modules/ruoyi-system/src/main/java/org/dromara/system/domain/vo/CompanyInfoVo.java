package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.CompanyInfo;

import java.io.Serial;
import java.io.Serializable;





/**
 * 【请填写功能名称】视图对象 company_info
 *
 * @author LionLi
 * @date 2025-08-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = CompanyInfo.class)
public class CompanyInfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "")
    //@JsonProperty("id")
    private Long id;

    /**
     * 公司名
     */
    @ExcelProperty(value = "公司名")
    //@JsonProperty("coname")
    private String coname;

    /**
     * 公司名(英)
     */
    @ExcelProperty(value = "公司名(英)")
    //@JsonProperty("conamee")
    private String conamee;

    /**
     * 国家/地区名
     */
    @ExcelProperty(value = "国家/地区名")
    //@JsonProperty("countryname")
    private String countryname;

    /**
     * 省名
     */
    @ExcelProperty(value = "省名")
    //@JsonProperty("statename")
    private String statename;

    /**
     * 国家/地区名(英)
     */
    @ExcelProperty(value = "国家/地区名(英)")
    //@JsonProperty("countrynamee")
    private String countrynamee;

    /**
     * 省名(英)
     */
    @ExcelProperty(value = "省名(英)")
    //@JsonProperty("statenamee")
    private String statenamee;

    /**
     * 城市名
     */
    @ExcelProperty(value = "城市名")
    //@JsonProperty("cityname")
    private String cityname;

    /**
     * 城市名(英)
     */
    @ExcelProperty(value = "城市名(英)")
    //@JsonProperty("citynamee")
    private String citynamee;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    //@JsonProperty("addr")
    private String addr;

    /**
     * 地址(英)
     */
    @ExcelProperty(value = "地址(英)")
    //@JsonProperty("addre")
    private String addre;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    //@JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    //@JsonProperty("fax")
    private String fax;

    /**
     * 邮编
     */
    @ExcelProperty(value = "邮编")
    //@JsonProperty("zipcode")
    private String zipcode;

    /**
     * EMail
     */
    @ExcelProperty(value = "EMail")
    //@JsonProperty("email")
    private String email;

    /**
     * 网址
     */
    @ExcelProperty(value = "网址")
    //@JsonProperty("remark")
    private String remark;

    /**
     * 海关登记号
     */
    @ExcelProperty(value = "海关登记号")
    //@JsonProperty("cocode")
    private String cocode;

    /**
     * 社会信用代码
     */
    @ExcelProperty(value = "社会信用代码")
    //@JsonProperty("taxcode")
    private String taxcode;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    //@JsonProperty("conamejc")
    private String conamejc;

    /**
     * 帐号
     */
    @ExcelProperty(value = "帐号")
    //@JsonProperty("taxno")
    private String taxno;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    //@JsonProperty("bankname")
    private String bankname;


}
