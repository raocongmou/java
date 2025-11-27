package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.DecList;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;


/**
 * 报关单商品视图对象 dec_list
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DecList.class)
public class DecListVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 统一编号
     */
    @ExcelProperty(value = "统一编号")
    @JsonProperty("seqno")
    private String seqno;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("entryId")
    private String entryId;

    /**
     * 商品序号
     */
    @ExcelProperty(value = "商品序号")
    @JsonProperty("gNo")
    private Long gNo;

    /**
     * 商品名称
     */
    @ExcelProperty(value = "商品名称")
    @JsonProperty("gName")
    private String gName;

    /**
     * 规格型号
     */
    @ExcelProperty(value = "规格型号")
    @JsonProperty("gModel")
    private String gModel;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("gQty")
    private Long gQty;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    @JsonProperty("gUnit")
    private String gUnit;

    /**
     * 商品编号
     */
    @ExcelProperty(value = "商品编号")
    @JsonProperty("codeTs")
    private String codeTs;

    /**
     * 第一法定数量
     */
    @ExcelProperty(value = "第一法定数量")
    @JsonProperty("firstQty")
    private Long firstQty;

    /**
     * 第一计量单位（法定单位）
     */
    @ExcelProperty(value = "第一计量单位", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "法=定单位")
    @JsonProperty("firstUnit")
    private String firstUnit;

    /**
     * 第二法定数量
     */
    @ExcelProperty(value = "第二法定数量")
    @JsonProperty("secondQty")
    private Long secondQty;

    /**
     * 第二法定单位
     */
    @ExcelProperty(value = "第二法定单位")
    @JsonProperty("secondUnit")
    private String secondUnit;

    /**
     * 成交币制
     */
    @ExcelProperty(value = "成交币制")
    @JsonProperty("tradeCurr")
    private String tradeCurr;

    /**
     * 工缴费
     */
    @ExcelProperty(value = "工缴费")
    @JsonProperty("workUsd")
    private BigDecimal workUsd;

    /**
     * 申报单价
     */
    @ExcelProperty(value = "申报单价")
    @JsonProperty("declPrice")
    private BigDecimal declPrice;

    /**
     * 申报总价
     */
    @ExcelProperty(value = "申报总价")
    @JsonProperty("declTotal")
    private BigDecimal declTotal;

    /**
     * 对于出口报关单，表体的originalCountry需要填目的国，destinationCountry填的是原产国。对于进口报关单，表体的originalCountry需要填原产国，destinationCountry填的是目的国。
     */
    @ExcelProperty(value = "对于出口报关单，表体的originalCountry需要填目的国，destinationCountry填的是原产国。对于进口报关单，表体的originalCountry需要填原产国，destinationCountry填的是目的国。")
    @JsonProperty("originCountry")
    private String originCountry;

    /**
     * 最终目的国（地区）
     */
    @ExcelProperty(value = "最终目的国", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "地=区")
    @JsonProperty("destinationCountry")
    private String destinationCountry;

    /**
     * 征免方式
     */
    @ExcelProperty(value = "征免方式")
    @JsonProperty("dutyMode")
    private String dutyMode;

    /**
     * 归类标志
     */
    @ExcelProperty(value = "归类标志")
    @JsonProperty("classMark")
    private String classMark;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("contrItem")
    private String contrItem;

    /**
     * 货号
     */
    @ExcelProperty(value = "货号")
    @JsonProperty("exgNo")
    private String exgNo;

    /**
     * 版本号
     */
    @ExcelProperty(value = "版本号")
    @JsonProperty("exgVersion")
    private Long exgVersion;

    /**
     * 申报计量单位与法定单位比例因子
     */
    @ExcelProperty(value = "申报计量单位与法定单位比例因子")
    @JsonProperty("factor")
    private Long factor;

    /**
     * 用途/生产厂家
     */
    @ExcelProperty(value = "用途/生产厂家")
    @JsonProperty("useTo")
    private String useTo;

    /**
     * 检验检疫编码
     */
    @ExcelProperty(value = "检验检疫编码")
    @JsonProperty("ciqCode")
    private String ciqCode;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("ciqName")
    private String ciqName;

    /**
     * 商品英文名称
     */
    @ExcelProperty(value = "商品英文名称")
    @JsonProperty("declGoodsEname")
    private String declGoodsEname;

    /**
     * 原产地区代码
     */
    @ExcelProperty(value = "原产地区代码")
    @JsonProperty("origPlaceCode")
    private String origPlaceCode;

    /**
     * 用途代码
     */
    @ExcelProperty(value = "用途代码")
    @JsonProperty("purpose")
    private String purpose;

    /**
     * 产品有效期
     */
    @ExcelProperty(value = "产品有效期")
    @JsonProperty("prodValidDt")
    private String prodValidDt;

    /**
     * 产品保质期【质量保障的月数或天数】
     */
    @ExcelProperty(value = "产品保质期【质量保障的月数或天数】")
    @JsonProperty("prodQgp")
    private String prodQgp;

    /**
     * 货物属性代码【声明本项货物的相关属性】
     */
    @ExcelProperty(value = "货物属性代码【声明本项货物的相关属性】")
    @JsonProperty("goodsAttr")
    private String goodsAttr;

    /**
     * 成份/原料/组份【本项货物含有的成份或者货物原料,或化学品组份】
     */
    @ExcelProperty(value = "成份/原料/组份【本项货物含有的成份或者货物原料,或化学品组份】")
    @JsonProperty("stuff")
    private String stuff;

    /**
     * UN编码【危险品货物对应的《危险化学品目录》中的UN编码】
     */
    @ExcelProperty(value = "UN编码【危险品货物对应的《危险化学品目录》中的UN编码】")
    @JsonProperty("unCode")
    private String unCode;

    /**
     * 目的地代码
     */
    @ExcelProperty(value = "目的地代码")
    @JsonProperty("destCode")
    private String destCode;

    /**
     * 境内目的地/境内货源地(进口指境内目的地，出口指境内货源地)
     */
    @ExcelProperty(value = "境内目的地/境内货源地(进口指境内目的地，出口指境内货源地)")
    @JsonProperty("districtCode")
    private String districtCode;

    /**
     * 生产单位注册号(出口独有)
     */
    @ExcelProperty(value = "生产单位注册号(出口独有)")
    @JsonProperty("mnufctrRegno")
    private String mnufctrRegno;

    /**
     * 生产单位名称（出口独有）
     */
    @ExcelProperty(value = "生产单位名称", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "出=口独有")
    @JsonProperty("mnufctrRegName")
    private String mnufctrRegName;

    /**
     * 非危险化学品
     */
    @ExcelProperty(value = "非危险化学品")
    @JsonProperty("noDangFlag")
    private String noDangFlag;

    /**
     * 危险品名称【危险品货物对应的《危险化学品目录》中的名称】
     */
    @ExcelProperty(value = "危险品名称【危险品货物对应的《危险化学品目录》中的名称】")
    @JsonProperty("dangName")
    private String dangName;

    /**
     * 危包类别
     */
    @ExcelProperty(value = "危包类别")
    @JsonProperty("dangPackType")
    private String dangPackType;

    /**
     * 危包规格
     */
    @ExcelProperty(value = "危包规格")
    @JsonProperty("dangPackSpec")
    private String dangPackSpec;

    /**
     * 境外生产企业名称
     */
    @ExcelProperty(value = "境外生产企业名称")
    @JsonProperty("engManEntCnm")
    private String engManEntCnm;

    /**
     *
     */
    @ExcelProperty(value = " ")
    @JsonProperty("usdPrice")
    private BigDecimal usdPrice;
}
