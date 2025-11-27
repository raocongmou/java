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
 * 采购发票商品表对象 IE_PoinvoiceM1
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_PoinvoiceM1")
public class IePoinvoicem1 extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * POMId
     */
//    @TableField("POMId")
    @TableId(value = "POMId", type = IdType.AUTO)
    private Long POMId;

    /**
     * POInvoiceNo
     */
    @TableField("POInvoiceNo")
    private String POInvoiceNo;

    /**
     * PONo
     */
    @TableField("PONo")
    private String PONo;

    /**
     * $column.columnComment
     */
    @TableField("WareHsId")
    private Long WareHsId;

    /**
     * $column.columnComment
     */
    @TableField("WareHsNo")
    private Long WareHsNo;

    /**
     * $column.columnComment
     */
    @TableField("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     * $column.columnComment
     */
    @TableField("Postateflag")
    private Long Postateflag;

    /**
     * invoiceno
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * $column.columnComment
     */
    @TableField("confirmno")
    private String confirmno;

    /**
     * $column.columnComment
     */
    @TableField("consignid")
    private Long consignid;

    /**
     * $column.columnComment
     */
    @TableField("pdtname")
    private String pdtname;

    /**
     * pdtcodec
     */
    @TableField("pdtcodec")
    private String pdtcodec;

    /**
     * $column.columnComment
     */
    @TableField("notequantity")
    private BigDecimal notequantity;

    /**
     * $column.columnComment
     */
    @TableField("noteuom")
    private String noteuom;

    /**
     * noteamount
     */
    @TableField("noteamount")
    private BigDecimal noteamount;

    /**
     * $column.columnComment
     */
    @TableField("appquantity")
    private BigDecimal appquantity;

    /**
     * $column.columnComment
     */
    @TableField("appuom")
    private String appuom;

    /**
     * dtra
     */
    @TableField("dtra")
    private BigDecimal dtra;

    /**
     * atr
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * $column.columnComment
     */
    @TableField("jsamount")
    private BigDecimal jsamount;

    /**
     * $column.columnComment
     */
    @TableField("seamount")
    private BigDecimal seamount;

    /**
     * $column.columnComment
     */
    @TableField("dzflag")
    private Long dzflag;

    /**
     * $column.columnComment
     */
    @TableField("invmid")
    private Long invmid;

    /**
     * $column.columnComment
     */
    @TableField("serverflag")
    private Long serverflag;

    /**
     * $column.columnComment
     */
    @TableField("fp_dm")
    private String fpDm;

    /**
     * $column.columnComment
     */
    @TableField("fp_hm")
    private String fpHm;

    /**
     * $column.columnComment
     */
    @TableField("detailno")
    private Long detailno;

    /**
     * $column.columnComment
     */
    @TableField("gno")
    private Long gno;

    /**
     * $column.columnComment
     */
    @TableField("entryid")
    private String entryid;

    /**
     * $column.columnComment
     */
    @TableField("poinvm_pkid")
    private Long poinvmPkid;

    /**
     * $column.columnComment
     */
    @TableField("taxflag")
    private Long taxflag;

    /**
     * $column.columnComment
     */
    @TableField("taxcode")
    private String taxcode;




}
