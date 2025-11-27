package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 出口单证商品明细对象 IE_INVOICEM
 *
 * @author Xsx
 * @date 2025-01-08
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_INVOICEM")
public class IeInvoicem extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "InvoiceMId",type = IdType.INPUT)
    private Long InvoiceMId;

    /**
     * 明细类型
     */
    @TableField("ObjectNo")
    private String ObjectNo;

    /**
     * 出口单证号
     */
    @TableField("Invoiceno")
    private String Invoiceno;

    /**
     * 商品编码
     */
    @TableField("PdtNo1")
    private String PdtNo1;

    /**
     * 序号
     */
    @TableField("RefNo")
    private String RefNo;

    /**
     * 商品名称(中文)
     */
    @TableField("PdtName")
    private String PdtName;

    /**
     * 商品名称(英文)
     */
    @TableField("PdtNameE")
    private String PdtNameE;

    /**
     * 海关编码
     */
    @TableField("PdtCodeC")
    private String PdtCodeC;

    /**
     * 单位
     */
    @TableField("UOM")
    private String UOM;

    /**
     * 包装单位
     */
    @TableField("UOM1")
    private String UOM1;

    /**
     * 单价
     */
    @TableField("UnitPrice")
    private BigDecimal UnitPrice;

    /**
     * 美元单价
     */
    @TableField("UnitPriceA")
    private BigDecimal UnitPriceA;

    /**
     * 商品数量
     */
    @TableField("Quatity")
    private BigDecimal Quatity;

    /**
     * 件数
     */
    @TableField("Pieces")
    private BigDecimal Pieces;

    /**
     * 金额合计(原币)
     */
    @TableField("SubPrice")
    private BigDecimal SubPrice;

    /**
     * 金额合计(美元)
     */
    @TableField("SubPriceA")
    private BigDecimal SubPriceA;

    /**
     * 体积单位
     */
    @TableField("VOLUME_UOM")
    private String volumeUom;


    /**
     * 体积单位复数
     */
    @TableField("VolumeUOMS")
    private String VolumeUOMS;

    /**
     * 重量单位
     */
    @TableField("WeighUOM")
    private String WeighUOM;

    /**
     * 重量单位复数
     */
    @TableField("WeighUOMS")
    private String WeighUOMS;

    /**
     * 序号
     */
    @TableField("Contrla")
    private String Contrla;

    /**
     * 货源地
     */
    @TableField("OriginCriterion")
    private String OriginCriterion;

    /**
     * 单位复数
     */
    @TableField("UOMS")
    private String UOMS;

    /**
     * 包装单位复数
     */
    @TableField("UOMS1")
    private String UOMS1;

    /**
     * 长
     */
    @TableField("Length")
    private BigDecimal Length;

    /**
     * 宽
     */
    @TableField("Width")
    private BigDecimal Width;

    /**
     * 高
     */
    @TableField("Height")
    private BigDecimal Height;

    /**
     * 商检码
     */
    @TableField("Licensclass")
    private String Licensclass;

    /**
     * 总体积
     */
    @TableField("VolumeSum")
    private BigDecimal VolumeSum;

    /**
     * 总净重
     */
    @TableField("NetWeighSum")
    private BigDecimal NetWeighSum;

    /**
     * 总毛重
     */
    @TableField("GrossWeighSum")
    private BigDecimal GrossWeighSum;

    /**
     * 申报要素
     */
    @TableField("decelements")
    private String decelements;

    /**
     * 申报要素打印
     */
    @TableField("decelementsprint")
    private String decelementsprint;

    /**
     * 主表主键
     */
    @TableField("uniqueid")
    private Long uniqueid;

    /**
     * 商品大类
     */
    @TableField("RefNo3")
    private String RefNo3;

    @TableField("PdtId")
    private Integer PdtId;


    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @TableField("dtra")
    private BigDecimal dtra;
    /**
     * 军民两用
     */
    @TableField("LicensUOM")
    private String LicensUOM;
}
