package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeTransportcot;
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
import java.util.List;


/**
 * 运输公司资料视图对象 IE_TransportCoT
 *
 * @author Xsx
 * @date 2025-02-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeTransportcot.class)
public class IeTransportcotVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 运输公司名称（英）
     */
    @ExcelProperty(value = "运输公司名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=")
    @JsonProperty("coNameE")
    private String CoNameE;

    /**
     * 运输公司名称（中）
     */
    @ExcelProperty(value = "运输公司名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("coNameC")
    private String CoNameC;

    /**
     * 地址（英）
     */
    @ExcelProperty(value = "地址", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=")
    @JsonProperty("coAddrE")
    private String CoAddrE;

    /**
     * 地址（中）
     */
    @ExcelProperty(value = "地址", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("coAddrC")
    private String CoAddrC;

    /**
     * 城市（英）
     */
    @ExcelProperty(value = "城市", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=")
    @JsonProperty("cityE")
    private String CityE;

    /**
     * 城市（中）
     */
    @ExcelProperty(value = "城市", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("cityC")
    private String CityC;

    /**
     * 州/省（英）
     */
    @ExcelProperty(value = "州/省", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=")
    @JsonProperty("stateE")
    private String StateE;

    /**
     * 州/省（中）
     */
    @ExcelProperty(value = "州/省", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("stateC")
    private String StateC;

    /**
     * 国家/地区（英）
     */
    @ExcelProperty(value = "国家/地区", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "英=")
    @JsonProperty("countryE")
    private String CountryE;

    /**
     * 国家/地区（中）
     */
    @ExcelProperty(value = "国家/地区", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "中=")
    @JsonProperty("countryC")
    private String CountryC;

    /**
     * 电话
     */
    @ExcelProperty(value = "电话")
    @JsonProperty("phone")
    private String Phone;

    /**
     * 传真
     */
    @ExcelProperty(value = "传真")
    @JsonProperty("fax")
    private String Fax;

    /**
     * 电子邮件
     */
    @ExcelProperty(value = "电子邮件")
    @JsonProperty("email")
    private String Email;

    /**
     * web地址
     */
    @ExcelProperty(value = "web地址")
    @JsonProperty("WWW")
    private String WWW;

    /**
     * 邮政编码
     */
    @ExcelProperty(value = "邮政编码")
    @JsonProperty("zipCode")
    private String ZipCode;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名")
    @JsonProperty("contact")
    private String Contact;

    /**
     * 经营性质
     */
    @ExcelProperty(value = "经营性质")
    @JsonProperty("transCoType")
    private String TransCoType;

    /**
     * 运输方式
     */
    @ExcelProperty(value = "运输方式")
    @JsonProperty("shipVia")
    private String ShipVia;

    /**
     * 计费重量单位
     */
    @ExcelProperty(value = "计费重量单位")
    @JsonProperty("weightUOM")
    private String WeightUOM;

    /**
     * 计费体积单位
     */
    @ExcelProperty(value = "计费体积单位")
    @JsonProperty("volumeUOM")
    private String VolumeUOM;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 联行号
     */
    @ExcelProperty(value = "联行号")
    @JsonProperty("control2")
    private String Control2;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("comshortening")
    private String Comshortening;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    @JsonProperty("bankName")
    private String BankName;

    /**
     * 账号
     */
    @ExcelProperty(value = "账号")
    @JsonProperty("accountNo")
    private String AccountNo;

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
     * 启信宝flag1：1 是 0 否 int
     */
    @ExcelProperty(value = "启信宝flag1：1 是 0 否 int")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 启信宝类型flag2：2 固定 1 变动 0 无 int
     */
    @ExcelProperty(value = "启信宝类型flag2：2 固定 1 变动 0 无 int")
    @JsonProperty("flag2")
    private Long flag2;

    @ExcelProperty(value = "运输公司编号")
    @JsonProperty("transCoNo")
    private String transCoNo;

    @ExcelProperty(value = "eid")
    @JsonProperty("eid")
    private String eid;

    List<IeBanksVo> accountNoList;

}
