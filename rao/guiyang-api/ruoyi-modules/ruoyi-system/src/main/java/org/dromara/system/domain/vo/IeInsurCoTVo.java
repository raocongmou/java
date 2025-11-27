package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeInsurCoT;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;


/**
 * 保险公司视图对象 IE_InsurCoT
 *
 * @author skype
 * @date 2025-02-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInsurCoT.class)
public class IeInsurCoTVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 保险公司号
     */
    @ExcelProperty(value = "保险公司号")
//    @JsonProperty("InsurCoNo")
    private String insurCoNo;

    /**
     * 公司英文名称
     */
    @ExcelProperty(value = "公司英文名称")
//    @JsonProperty("CoNameE")
    private String coNameE;

    /**
     * 公司中文名称
     */
    @ExcelProperty(value = "公司中文名称")
//    @JsonProperty("CoNameC")
    private String coNameC;

    /**
     * 英文地址
     */
    @ExcelProperty(value = "英文地址")
//    @JsonProperty("CoAddrE")
    private String coAddrE;

    /**
     * 中文地址
     */
    @ExcelProperty(value = "中文地址")
//    @JsonProperty("CoAddrC")
    private String coAddrC;

    /**
     * 城市英文
     */
    @ExcelProperty(value = "城市英文")
//    @JsonProperty("CityE")
    private String cityE;

    /**
     * 城市中文
     */
    @ExcelProperty(value = "城市中文")
//    @JsonProperty("CityC")
    private String cityC;

    /**
     * 州/省英文
     */
    @ExcelProperty(value = "州/省英文")
//    @JsonProperty("StateE")
    private String stateE;

    /**
     * 州/省中文
     */
    @ExcelProperty(value = "州/省中文")
//    @JsonProperty("StateC")
    private String stateC;

    /**
     * 国家/地区英文
     */
    @ExcelProperty(value = "国家/地区英文")
//    @JsonProperty("CountryE")
    private String countryE;

    /**
     * 国家/地区中文
     */
    @ExcelProperty(value = "国家/地区中文")
//    @JsonProperty("CountryC")
    private String countryC;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
//    @JsonProperty("Phone")
    private String phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
//    @JsonProperty("Fax")
    private String fax;

    /**
     * 邮箱
     */
    @ExcelProperty(value = "邮箱")
//    @JsonProperty("Email")
    private String email;

    /**
     * 网址
     */
    @ExcelProperty(value = "网址")
//    @JsonProperty("WWW")
    private String WWW;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
//    @JsonProperty("ZipCode")
    private String zipCode;

    /**
     * 公司类型
     */
    @ExcelProperty(value = "公司类型")
//    @JsonProperty("InsurCoType")
    private String insurCoType;

    private String insurCoTypeName;

    /**
     * 保险范围
     */
    @ExcelProperty(value = "保险范围")
//    @JsonProperty("InsurCoverage")
    private String insurCoverage;

    /**
     * 状态
     */
    @ExcelProperty(value = "状态")
//    @JsonProperty("Status")
    private String status;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
//    @JsonProperty("Control1")
    private String control1;

    /**
     * 联行号
     */
    @ExcelProperty(value = "联行号")
//    @JsonProperty("Control2")
    private String control2;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 账号
     */
    @ExcelProperty(value = "账号")
//    @JsonProperty("AccountNo")
    private String accountNo;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
//    @JsonProperty("BankName")
    private String bankName;

    /**
     * 税号
     */
    @ExcelProperty(value = "税号")
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 所属银行
     */
    @ExcelProperty(value = "所属银行")
    @JsonProperty("ownbank")
    private String ownbank;

    /**
     * 联系人
     */
    List<IeInsurcocontacttVo> contactList;

    /**
     * 保险费率
     */
    List<IeInsurratetVo> rateList;


    List<IeBanksVo> accountNoList;


}
