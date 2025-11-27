package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 单证受理商品对象 IE_INVOICEMpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_INVOICEMpending")
public class IeInvoicempending extends MyBaseEntity{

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
     *
     */
    @TableField("PdtId")
    private Long PdtId;

    /**
     * 商品编码
     */
    @TableField("PdtNo1")
    private String PdtNo1;

    /**
     *
     */
    @TableField("PdtNo")
    private String PdtNo;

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
     *
     */
    @TableField("VOLUME")
    private BigDecimal VOLUME;

    /**
     * 体积单位
     */
    @TableField("VOLUME_UOM")
    private String volumeUom;

    /**
     *
     */
    @TableField("NetWeigh")
    private BigDecimal NetWeigh;

    /**
     *
     */
    @TableField("GrossWeigh")
    private BigDecimal GrossWeigh;

    /**
     * 重量单位
     */
    @TableField("WeighUOM")
    private String WeighUOM;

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
     * 体积单位复数
     */
    @TableField("VolumeUOMS")
    private String VolumeUOMS;

    /**
     * 重量单位复数
     */
    @TableField("WeighUOMS")
    private String WeighUOMS;

    /**
     * 商检码
     */
    @TableField("Licensclass")
    private String Licensclass;

    /**
     * 总体积
     */
    @TableField("VolumeSum")
    private Double VolumeSum;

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
     * 主表主键
     */
    @TableField("uniqueid")
    private Long uniqueid;

    /**
     * 申报要素打印
     */
    @TableField("decelementsprint")
    private String decelementsprint;

    /**
     * 海关编码
     */
    @TableField("PdtCodeC")
    private String PdtCodeC;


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


}
