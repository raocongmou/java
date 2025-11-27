package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.DecMatchM;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 匹配分析商品表视图对象 dec_match_m
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = DecMatchM.class)
public class DecMatchMVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 统一编号
     */
    @ExcelProperty(value = "统一编号")
    @JsonProperty("seq_no")
    private String seqNo;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("entry_id")
    private String entryId;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("invno")
    private String invno;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("invmid")
    private Long invmid;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("g_no")
    private Long gNo;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("CODE_TS")
    private String codeTs;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("hscode")
    private String hscode;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("G_NAME")
    private String gName;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("spname_inv")
    private String spnameInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("inspectioncode")
    private String inspectioncode;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("inspectioncode_inv")
    private String inspectioncodeInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("G_MODEL")
    private String gModel;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("UNIT_1s")
    private String unit1s;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("qty_1")
    private BigDecimal qty1;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("UNIT_2s")
    private String unit2s;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("QTY_2")
    private BigDecimal qty2;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("G_UNITs")
    private String gUnits;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("G_QTY")
    private BigDecimal gQty;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("unit_inv")
    private String unitInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("qty_inv")
    private BigDecimal qtyInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("weightunits_inv")
    private String weightunitsInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("netweight_inv")
    private BigDecimal netweightInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("DECL_PRICE")
    private BigDecimal declPrice;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("inv_price")
    private BigDecimal invPrice;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("DECL_TOTAL")
    private BigDecimal declTotal;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("inv_total")
    private BigDecimal invTotal;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("sbys")
    private String sbys;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("ORIGIN_COUNTRY")
    private String originCountry;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("ORIGIN_COUNTRY_inv")
    private String originCountryInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("trade_country")
    private String tradeCountry;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("trade_country_inv")
    private String tradeCountryInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("origin_source")
    private String originSource;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("origin_source_inv")
    private String originSourceInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("matchflag")
    private Long matchflag;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("code_ts1")
    private String codeTs1;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("hscode1")
    private String hscode1;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("gmodel")
    private String gmodel;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("gmodel_inv")
    private String gmodelInv;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("matchround")
    private Long matchround;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("matchstatus")
    private String matchstatus;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("origin_source_process")
    private String originSourceProcess;

    /**
     * 1
     */
    @ExcelProperty(value = "1")
    @JsonProperty("origin_source_processdate")
    private Date originSourceProcessdate;


}
