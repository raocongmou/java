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
@DS("kingbase")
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
     *
     */
    @TableField("WareHsId")
    private Long WareHsId;

    /**
     *
     */
    @TableField("WareHsNo")
    private Long WareHsNo;

    /**
     *
     */
    @TableField("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     *
     */
    @TableField("Postateflag")
    private Long Postateflag;

    /**
     * invoiceno
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     *
     */
    @TableField("confirmno")
    private String confirmno;

    /**
     *
     */
    @TableField("consignid")
    private Long consignid;

    /**
     *
     */
    @TableField("pdtname")
    private String pdtname;

    /**
     * pdtcodec
     */
    @TableField("pdtcodec")
    private String pdtcodec;

    /**
     *
     */
    @TableField("notequantity")
    private BigDecimal notequantity;

    /**
     *
     */
    @TableField("noteuom")
    private String noteuom;

    /**
     * noteamount
     */
    @TableField("noteamount")
    private BigDecimal noteamount;

    /**
     *
     */
    @TableField("appquantity")
    private BigDecimal appquantity;

    /**
     *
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
     *
     */
    @TableField("jsamount")
    private BigDecimal jsamount;

    /**
     *
     */
    @TableField("seamount")
    private BigDecimal seamount;

    /**
     *
     */
    @TableField("dzflag")
    private Long dzflag;

    /**
     *
     */
    @TableField("invmid")
    private Long invmid;

    /**
     *
     */
    @TableField("serverflag")
    private Long serverflag;

    /**
     *
     */
    @TableField("fp_dm")
    private String fpDm;

    /**
     *
     */
    @TableField("fp_hm")
    private String fpHm;

    /**
     *
     */
    @TableField("detailno")
    private Long detailno;

    /**
     *
     */
    @TableField("gno")
    private Long gno;

    /**
     *
     */
    @TableField("entryid")
    private String entryid;

    /**
     *
     */
    @TableField("poinvm_pkid")
    private Long poinvmPkid;

    /**
     *
     */
    @TableField("taxflag")
    private Long taxflag;

    /**
     *
     */
    @TableField("taxcode")
    private String taxcode;




}
