package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeInvcontactinfo;

import java.io.Serial;
import java.io.Serializable;



/**
 * 单证联系信息视图对象 IE_InvContactInfo
 *
 * @author Xsx
 * @date 2025-01-10
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvcontactinfo.class)
public class IeInvcontactinfoVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 联系信息主键
     */
    @ExcelProperty(value = "联系信息主键")
    @JsonProperty("ContactInfoID")
    private Long ContactInfoID;

    /**
     * 单证编号
     */
    @ExcelProperty(value = "单证编号")
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    /**
     * 公司信息表id
     */
    @ExcelProperty(value = "公司信息表id")
    @JsonProperty("ContInfoId")
    private Long ContInfoId;

    /**
     * 公司名
     */
    @ExcelProperty(value = "公司名")
    @JsonProperty("CoName")
    private String CoName;

    /**
     * 国别
     */
    @ExcelProperty(value = "国别")
    @JsonProperty("Country")
    private String Country;

    /**
     * 省
     */
    @ExcelProperty(value = "省")
    @JsonProperty("State")
    private String State;

    /**
     * 市
     */
    @ExcelProperty(value = "市")
    @JsonProperty("City")
    private String City;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("Contact")
    private String Contact;

    /**
     * 职位
     */
    @ExcelProperty(value = "职位")
    @JsonProperty("Title")
    private String Title;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    @JsonProperty("ZipCode")
    private String ZipCode;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("Phone")
    private String Phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("Fax")
    private String Fax;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("Addr")
    private String Addr;

    /**
     * 信息类型 C 客户  B 公司
     */
    @ExcelProperty(value = "信息类型 C 客户  B 公司")
    @JsonProperty("Controla")
    private String Controla;

    @JsonProperty("Controlb")
    private String Controlb;

    /**
     * 销售外商
     */
    @ExcelProperty(value = "销售外商")
    @JsonProperty("conamec")
    private String conamec;

    /**
     * 主表主键
     */
    @ExcelProperty(value = "主表主键")
    @JsonProperty("uniqueid")
    private Long uniqueid;

    @JsonProperty("Email")
    private String Email;

    @JsonProperty("BP")
    private String BP;
    @JsonProperty("addrc")
    private String addrc;


}
