package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 匹配分析商品表对象 dec_match_m
 *
 * @author Xsx
 * @date 2025-01-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("dec_match_m")
public class DecMatchM extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("pkid")
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 统一编号
     */
    @TableField("seq_no")
    private String seqNo;

    /**
     * 报关单号
     */
    @TableField("entry_id")
    private String entryId;

    /**
     * 1
     */
    @TableField("invno")
    private String invno;

    /**
     * 1
     */
    @TableField("invmid")
    private Long invmid;

    /**
     * 1
     */
    @TableField("g_no")
    private Long gNo;

    /**
     * 1
     */
    @TableField("CODE_TS")
    private String codeTs;

    /**
     * 1
     */
    @TableField("hscode")
    private String hscode;

    /**
     * 1
     */
    @TableField("G_NAME")
    private String gName;

    /**
     * 1
     */
    @TableField("spname_inv")
    private String spnameInv;

    /**
     * 1
     */
    @TableField("inspectioncode")
    private String inspectioncode;

    /**
     * 1
     */
    @TableField("inspectioncode_inv")
    private String inspectioncodeInv;

    /**
     * 1
     */
    /*@TableField("G_MODEL")
    @JsonProperty("G_MODEL")
    private String gModel;*/

    /**
     * 1
     */
    @TableField("UNIT_1s")
    private String unit1s;

    /**
     * 1
     */
    @TableField("qty_1")
    private BigDecimal qty1;

    /**
     * 1
     */
    @TableField("UNIT_2s")
    private String unit2s;

    /**
     * 1
     */
    @TableField("QTY_2")
    private BigDecimal qty2;

    /**
     * 1
     */
    @TableField("G_UNITs")
    private String gUnits;

    /**
     * 1
     */
    @TableField("G_QTY")
    private BigDecimal gQty;

    /**
     * 1
     */
    @TableField("unit_inv")
    private String unitInv;

    /**
     * 1
     */
    @TableField("qty_inv")
    private BigDecimal qtyInv;

    /**
     * 1
     */
    @TableField("weightunits_inv")
    private String weightunitsInv;

    /**
     * 1
     */
    @TableField("netweight_inv")
    private BigDecimal netweightInv;

    /**
     * 1
     */
    @TableField("DECL_PRICE")
    private BigDecimal declPrice;

    /**
     * 1
     */
    @TableField("inv_price")
    private BigDecimal invPrice;

    /**
     * 1
     */
    @TableField("DECL_TOTAL")
    private BigDecimal declTotal;

    /**
     * 1
     */
    @TableField("inv_total")
    private BigDecimal invTotal;

    /**
     * 1
     */
    @TableField("sbys")
    private String sbys;

    /**
     * 1
     */
    @TableField("ORIGIN_COUNTRY")
    private String originCountry;

    /**
     * 1
     */
    @TableField("ORIGIN_COUNTRY_inv")
    private String originCountryInv;

    /**
     * 1
     */
    @TableField("trade_country")
    private String tradeCountry;

    /**
     * 1
     */
    @TableField("trade_country_inv")
    private String tradeCountryInv;

    /**
     * 1
     */
    @TableField("origin_source")
    private String originSource;

    /**
     * 1
     */
    @TableField("origin_source_inv")
    private String originSourceInv;

    /**
     * 1
     */
    @TableField("matchflag")
    private Long matchflag;

    /**
     * 1
     */
    @TableField("code_ts1")
    private String codeTs1;

    /**
     * 1
     */
    @TableField("hscode1")
    private String hscode1;

    /**
     * 1
     */
    @TableField("gmodel")
    @JsonProperty("gmodel")
    private String gmodel;

    /**
     * 1
     */
    @TableField("gmodel_inv")
    private String gmodelInv;

    /**
     * 1
     */
    @TableField("matchround")
    private Long matchround;

    /**
     * 1
     */
    @TableField("matchstatus")
    private String matchstatus;

    /**
     * 1
     */
    @TableField("origin_source_process")
    private String originSourceProcess;

    /**
     * 1
     */
    @TableField("origin_source_processdate")
    private Date originSourceProcessdate;


}
