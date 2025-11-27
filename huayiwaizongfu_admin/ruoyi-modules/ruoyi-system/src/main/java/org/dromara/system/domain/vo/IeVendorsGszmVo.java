package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVendorsGszm;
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
 * 启信宝主视图对象 ie_vendors_gszm
 *
 * @author Xsx
 * @date 2025-03-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeVendorsGszm.class)
public class IeVendorsGszmVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 企业EID
     */
    @ExcelProperty(value = "企业EID")
    @JsonProperty("eid")
    private String eid;

    /**
     * 注册号
     */
    @ExcelProperty(value = "注册号")
    @JsonProperty("regNo")
    private String regNo;

    /**
     * 社会信用代码
     */
    @ExcelProperty(value = "社会信用代码")
    @JsonProperty("creditNo")
    private String creditNo;

    /**
     * 公司名称
     */
    @ExcelProperty(value = "公司名称")
    @JsonProperty("name")
    private String name;

    /**
     * 企业类型
     */
    @ExcelProperty(value = "企业类型")
    @JsonProperty("econKind")
    private String econKind;

    /**
     * 经营范围
     */
    @ExcelProperty(value = "经营范围")
    @JsonProperty("scope")
    private String scope;

    /**
     * 经营期限起始日期
     */
    @ExcelProperty(value = "经营期限起始日期")
    @JsonProperty("termStart")
    private Date termStart;

    /**
     * 经营期限结束日期
     */
    @ExcelProperty(value = "经营期限结束日期")
    @JsonProperty("termEnd")
    private Date termEnd;

    /**
     * 法定代表人
     */
    @ExcelProperty(value = "法定代表人")
    @JsonProperty("operName")
    private String operName;

    /**
     * 成立日期
     */
    @ExcelProperty(value = "成立日期")
    @JsonProperty("startDate")
    private Date startDate;

    /**
     * 注册资本(新)
     */
    @ExcelProperty(value = "注册资本(新)")
    @JsonProperty("registCapiNew")
    private String registCapiNew;

    /**
     * 货币单位
     */
    @ExcelProperty(value = "货币单位")
    @JsonProperty("currencyUnit")
    private String currencyUnit;

    /**
     * 企业状态码
     */
    @ExcelProperty(value = "企业状态码")
    @JsonProperty("newStatusCode")
    private String newStatusCode;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("address")
    private String address;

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
     * 网址
     */
    @ExcelProperty(value = "网址")
    @JsonProperty("webUrl")
    private String webUrl;

    /**
     * 域名
     */
    @ExcelProperty(value = "域名")
    @JsonProperty("domain")
    private String domain;

    /**
     * 分支机构
     */
    @ExcelProperty(value = "分支机构")
    @JsonProperty("subsidiaryName")
    private String subsidiaryName;


}
