package org.dromara.system.domain.vo;

import java.math.BigDecimal;

import org.dromara.system.domain.IeInvoicempending;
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
 * 单证受理商品视图对象 IE_INVOICEMpending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoicempending.class)
public class IeInvoicempendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)

    @JsonProperty("InvoiceMId")
    private Long InvoiceMId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Invoiceno")
    private String Invoiceno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtId")
    private Long PdtId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtNo1")
    private String PdtNo1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtNo")
    private String PdtNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("RefNo")
    private String RefNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtName")
    private String PdtName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PdtNameE")
    private String PdtNameE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UOM")
    private String UOM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UOM1")
    private String UOM1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UnitPrice")
    private BigDecimal UnitPrice;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UnitPriceA")
    private BigDecimal UnitPriceA;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Quatity")
    private BigDecimal Quatity;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Pieces")
    private BigDecimal Pieces;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SubPrice")
    private BigDecimal SubPrice;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SubPriceA")
    private BigDecimal SubPriceA;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("VOLUME")
    private BigDecimal VOLUME;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("VOLUME_UOM")
    private String volumeUom;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("NetWeigh")
    private BigDecimal NetWeigh;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("GrossWeigh")
    private BigDecimal GrossWeigh;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("WeighUOM")
    private String WeighUOM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Contrla")
    private String Contrla;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OriginCriterion")
    private String OriginCriterion;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UOMS")
    private String UOMS;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("UOMS1")
    private String UOMS1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("VolumeUOMS")
    private String VolumeUOMS;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("WeighUOMS")
    private String WeighUOMS;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("VolumeSum")
    private BigDecimal VolumeSum;


    public BigDecimal getVolumeSum() {
        //如果BigDecimal 是0 则返回null
        if (VolumeSum == null || VolumeSum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return VolumeSum;
    }

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("NetWeighSum")
    private BigDecimal NetWeighSum;


    public BigDecimal getNetWeighSum() {
        //如果BigDecimal 是0 则返回null
        if (NetWeighSum == null || NetWeighSum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return NetWeighSum;
    }

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("GrossWeighSum")
    private BigDecimal GrossWeighSum;

    public BigDecimal getGrossWeighSum() {
        //如果BigDecimal 是0 则返回null
        if (GrossWeighSum == null || GrossWeighSum.compareTo(BigDecimal.ZERO) == 0) {
            return null;
        }
        return GrossWeighSum;
    }

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("decelements")
    private String decelements;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("uniqueid")
    private String uniqueid;

    /**
     * 申报要素查询
     */
    @ExcelProperty(value = "申报要素查询")
    @JsonProperty("decelementsprint")
    private String decelementsprint;

    @JsonProperty("PdtCodeC")
    private String PdtCodeC;

    /**
     * 增值税率
     */
    private BigDecimal atr;

    /**
     * 退税率
     */
    private BigDecimal dtra;


    private String dalei;


}
