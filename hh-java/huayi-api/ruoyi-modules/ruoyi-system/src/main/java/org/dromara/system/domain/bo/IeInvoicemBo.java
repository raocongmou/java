package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeInvoicem;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 出口单证商品明细业务对象 IE_INVOICEM
 *
 * @author Xsx
 * @date 2025-01-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@AutoMapper(target = IeInvoicem.class, reverseConvertGenerate = false)
public class IeInvoicemBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 主键
     */
    private Long InvoiceMId;

    /**
     * 明细类型
     */
    private String ObjectNo;

    /**
     * 出口单证号
     */
    private String Invoiceno;

    /**
     * 商品编码
     */
    private String PdtNo1;

    /**
     * 序号
     */
    @NotNull(message = "序号号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNo;

    /**
     * 商品名称(中文)
     */
    private String PdtName;

    /**
     * 商品名称(英文)
     */
    private String PdtNameE;

    /**
     * 增值税率
     */
    private BigDecimal atr;

    /**
     * 退税率
     */
    private BigDecimal dtra;

    /**
     * 海关编码
     */
    private String PdtCodeC;

    /**
     * 单位
     */
    private String UOM;

    /**
     * 包装单位
     */
    private String UOM1;

    /**
     * 单价
     */
    private BigDecimal UnitPrice;

    /**
     * 美元单价
     */
    private BigDecimal UnitPriceA;

    /**
     * 商品数量
     */
    private BigDecimal Quatity;

    /**
     * 件数
     */
    private BigDecimal Pieces;

    /**
     * 金额合计(原币)
     */
    private BigDecimal SubPrice;

    /**
     * 金额合计(美元)
     */
    private BigDecimal SubPriceA;

    /**
     * 体积单位
     */
    private String volumeUom;


    /**
     * 体积单位复数
     */
    private String VolumeUOMS;
    /**
     * 重量单位
     */
    private String WeighUOM;
    /**
     * 重量单位复数
     */
    private String WeighUOMS;

    /**
     * 序号
     */
    private String Contrla;

    /**
     * 货源地
     */
    private String OriginCriterion;

    /**
     * 单位复数
     */
    private String UOMS;

    /**
     * 包装单位复数
     */
    private String UOMS1;

    /**
     * 长
     */
    private BigDecimal Length;

    /**
     * 宽
     */
    private BigDecimal Width;

    /**
     * 高
     */
    private BigDecimal Height;

    /**
     * 商检码
     */
    private String Licensclass;

    /**
     * 总体积
     */
    private BigDecimal VolumeSum;

    /**
     * 总净重
     */
    private BigDecimal NetWeighSum;

    /**
     * 总毛重
     */
    private BigDecimal GrossWeighSum;

    /**
     * 申报要素
     */
    private String decelements;

    /**
     * 申报要素打印
     */
    private String decelementsprint;

    /**
     * 主表主键
     */
    private Long uniqueid;


    /**
     * 商品大类
     */
    private String RefNo3;



    private Integer PdtId;


    private String PdtNameC;

    /**
     * 涉及军民两用物资 '1' 是 '0' 否
     */
    private String LicensUOM;
}
