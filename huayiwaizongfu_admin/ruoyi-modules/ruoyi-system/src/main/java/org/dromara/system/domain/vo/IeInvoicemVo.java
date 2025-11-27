package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeInvoicem;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;



/**
 * 出口单证商品明细视图对象 IE_INVOICEM
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoicem.class)
public class IeInvoicemVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    private String auom;
    private String auoms1;
    private String auom1;
    private String auoms;
    /**
     * 项号 或者 序号 打印或者排序用
     */
    private String xianghao;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("InvoiceMId")
    private Long InvoiceMId;

    /**
     * 明细类型
     */
    @ExcelProperty(value = "明细类型")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     * 出口单证号
     */
    @ExcelProperty(value = "出口单证号")
    @JsonProperty("Invoiceno")
    private String Invoiceno;

    /**
     * 商品编码
     */
    @ExcelProperty(value = "商品编码")
    @JsonProperty("PdtNo1")
    private String PdtNo1;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    @JsonProperty("RefNo")
    private String RefNo;

    /**
     * 商品名称(中文)
     */
    @ExcelProperty(value = "商品名称(中文)")
    @JsonProperty("PdtName")
    private String PdtName;

    /**
     * 商品名称(英文)
     */
    @ExcelProperty(value = "商品名称(英文)")
    @JsonProperty("PdtNameE")
    private String PdtNameE;

    /**
     * 海关编码
     */
    @ExcelProperty(value = "海关编码")
    @JsonProperty("PdtCodeC")
    private String PdtCodeC;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    @JsonProperty("UOM")
    private String UOM;

    /**
     * 包装单位
     */
    @ExcelProperty(value = "包装单位")
    @JsonProperty("UOM1")
    private String UOM1;

    /**
     * 单价
     */
    @ExcelProperty(value = "单价")
    @JsonProperty("UnitPrice")
    private BigDecimal UnitPrice;

    /**
     * 美元单价
     */
    @ExcelProperty(value = "美元单价")
    @JsonProperty("UnitPriceA")
    private BigDecimal UnitPriceA;

    /**
     * 商品数量
     */
    @ExcelProperty(value = "商品数量")
    @JsonProperty("Quatity")
    private BigDecimal Quatity;

    /**
     * 件数
     */
    @ExcelProperty(value = "件数")
    @JsonProperty("Pieces")
    private BigDecimal Pieces;

    /**
     * 金额合计(原币)
     */
    @ExcelProperty(value = "金额合计(原币)")
    @JsonProperty("SubPrice")
    private BigDecimal SubPrice;

    /**
     * 金额合计(美元)
     */
    @ExcelProperty(value = "金额合计(美元)")
    @JsonProperty("SubPriceA")
    private BigDecimal SubPriceA;

    /**
     * 体积单位
     */
    @ExcelProperty(value = "体积单位")
    @JsonProperty("VOLUME_UOM")
    private String volumeUom;

    /**
     * 重量单位
     */
    @ExcelProperty(value = "重量单位")
    @JsonProperty("WeighUOM")
    private String WeighUOM;

    /**
     * 序号
     */
    @ExcelProperty(value = "序号")
    @JsonProperty("Contrla")
    private String Contrla;

    /**
     * 货源地
     */
    @ExcelProperty(value = "货源地")
    @JsonProperty("OriginCriterion")
    private String OriginCriterion;

    /**
     * 单位复数
     */
    @ExcelProperty(value = "单位复数")
    @JsonProperty("UOMS")
    private String UOMS;

    /**
     * 包装单位复数
     */
    @ExcelProperty(value = "包装单位复数")
    @JsonProperty("UOMS1")
    private String UOMS1;

    /**
     * 长
     */
    @ExcelProperty(value = "长")
    @JsonProperty("Length")
    private BigDecimal Length;

    /**
     * 宽
     */
    @ExcelProperty(value = "宽")
    @JsonProperty("Width")
    private BigDecimal Width;

    /**
     * 高
     */
    @ExcelProperty(value = "高")
    @JsonProperty("Height")
    private BigDecimal Height;

    /**
     * 商检码
     */
    @ExcelProperty(value = "商检码")
    @JsonProperty("Licensclass")
    private String Licensclass;

    /**
     * 总体积
     */
    @ExcelProperty(value = "总体积")
    @JsonProperty("VolumeSum")
    private BigDecimal VolumeSum;

    /**
     * 总净重
     */
    @ExcelProperty(value = "总净重")
    @JsonProperty("NetWeighSum")
    private BigDecimal NetWeighSum;

    /**
     * 总毛重
     */
    @ExcelProperty(value = "总毛重")
    @JsonProperty("GrossWeighSum")
    private BigDecimal GrossWeighSum;

    /**
     * 申报要素
     */
    @ExcelProperty(value = "申报要素")
    @JsonProperty("decelements")
    private String decelements;

    /**
     * 申报要素打印
     */
    @ExcelProperty(value = "申报要素打印")
    @JsonProperty("decelementsprint")
    private String decelementsprint;

    /**
     * 主表主键
     */
    @ExcelProperty(value = "主表主键")
    @JsonProperty("uniqueid")
    private Long uniqueid;


    /**
     * 商品大类
     */
    @JsonProperty("RefNo3")
    private String RefNo3;

    /**
     * 商品Id
     */
    @JsonProperty("PdtId")
    private Integer PdtId;


    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @ExcelProperty(value = "退税率")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * 商品大类中文名
     */
    @ExcelProperty(value = "商品大类中文名")
    @JsonProperty("dalei")
    private String dalei;

    /**
     * 体积复数单位
     */
    @ExcelProperty(value = "体积复数单位")
    @JsonProperty("VolumeUOMS")
    private String VolumeUOMS;



}
