package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeCrmCustomers;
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
 * 客户资料视图对象 ie_crm_customers
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeCrmCustomers.class)
public class IeCrmCustomersVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 客户号
     */
    @ExcelProperty(value = "客户号")
    @JsonProperty("custno")
    private String custno;

    /**
     * 简称
     */
    @ExcelProperty(value = "简称")
    @JsonProperty("abbr")
    private String abbr;

    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @JsonProperty("conamec")
    private String conamec;

    /**
     * 英文名
     */
    @ExcelProperty(value = "英文名")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("protect")
    private Long protect;

    /**
     * 关联业务员
     */
    @ExcelProperty(value = "关联业务员")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 来源
     */
    @ExcelProperty(value = "来源")
    @JsonProperty("source")
    private String source;

    /**
     * 注册时间
     */
    @ExcelProperty(value = "注册时间")
    @JsonProperty("registerdate")
    private Date registerdate;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
    @JsonProperty("status")
    private String status;

    /**
     * 贸易类型
     */
    @ExcelProperty(value = "贸易类型")
    @JsonProperty("tradetype")
    private String tradetype;

    /**
     * 地区
     */
    @ExcelProperty(value = "地区")
    @JsonProperty("region")
    private String region;

    /**
     * 国家
     */
    @ExcelProperty(value = "国家")
    @JsonProperty("country")
    private String country;

    /**
     * 城市
     */
    @ExcelProperty(value = "城市")
    @JsonProperty("city")
    private String city;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("addr")
    private String addr;

    /**
     * 邮编
     */
    @ExcelProperty(value = "邮编")
    @JsonProperty("zipcode")
    private String zipcode;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    @JsonProperty("phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String fax;

    /**
     * 公司网站
     */
    @ExcelProperty(value = "公司网站")
    @JsonProperty("website")
    private String website;

    /**
     * 电子邮箱
     */
    @ExcelProperty(value = "电子邮箱")
    @JsonProperty("email")
    private String email;

    /**
     * 主营业务
     */
    @ExcelProperty(value = "主营业务")
    @JsonProperty("businessscope")
    private String businessscope;

    /**
     * 市场覆盖
     */
    @ExcelProperty(value = "市场覆盖")
    @JsonProperty("marketcoverage")
    private String marketcoverage;

    /**
     * 注册资金
     */
    @ExcelProperty(value = "注册资金")
    @JsonProperty("registercapital")
    private BigDecimal registercapital;

    /**
     * 营业执照
     */
    @ExcelProperty(value = "营业执照")
    @JsonProperty("businesslicense")
    private String businesslicense;

    /**
     * 税号
     */
    @ExcelProperty(value = "税号")
    @JsonProperty("taxregistration")
    private String taxregistration;

    /**
     * 年销售额
     */
    @ExcelProperty(value = "年销售额")
    @JsonProperty("annualsales")
    private BigDecimal annualsales;

    /**
     * 年采购额
     */
    @ExcelProperty(value = "年采购额")
    @JsonProperty("annualpurchase")
    private BigDecimal annualpurchase;

    /**
     * 市场渠道
     */
    @ExcelProperty(value = "市场渠道")
    @JsonProperty("marketchannel")
    private String marketchannel;

    /**
     * 市场定位
     */
    @ExcelProperty(value = "市场定位")
    @JsonProperty("marketposition")
    private String marketposition;

    /**
     * 产品质量
     */
    @ExcelProperty(value = "产品质量")
    @JsonProperty("qualityrequirement")
    private String qualityrequirement;

    /**
     * 竞争情况
     */
    @ExcelProperty(value = "竞争情况")
    @JsonProperty("competitor")
    private String competitor;

    /**
     * 主要客户
     */
    @ExcelProperty(value = "主要客户")
    @JsonProperty("majorcustomers")
    private String majorcustomers;

    /**
     * 主要供应商
     */
    @ExcelProperty(value = "主要供应商")
    @JsonProperty("majorvendor")
    private String majorvendor;

    /**
     * 其他
     */
    @ExcelProperty(value = "其他")
    @JsonProperty("otherequire")
    private String otherequire;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("memo")
    private String memo;

    /**
     * 联系人
     */
    @ExcelProperty(value = "联系人")
    @JsonProperty("contacts")
    private String contacts;

    /**
     * 职位
     */
    @ExcelProperty(value = "职位")
    @JsonProperty("duty")
    private String duty;

    /**
     * 验证时间
     */
    @ExcelProperty(value = "验证时间")
    @JsonProperty("validdate")
    private Date validdate;

    /**
     * 所属公司
     */
    @ExcelProperty(value = "所属公司")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 制单人编号
     */
    @ExcelProperty(value = "制单人编号")
    @JsonProperty("empno")
    private String empno;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("prepay")
    private String prepay;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("prereport")
    private String prereport;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("offenline")
    private String offenline;


}
