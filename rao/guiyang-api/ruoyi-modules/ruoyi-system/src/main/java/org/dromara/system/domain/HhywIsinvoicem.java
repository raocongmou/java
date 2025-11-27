package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 国内销售开票主表对象 hhyw_isinvoicem
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_isinvoicem")
public class HhywIsinvoicem extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 明细表ID
     */
    @TableId(value = "ISMId", type = IdType.AUTO)
    private Long ISMId;

    /**
     * 关联主表ID
     */
    @TableField("docentry")
    private Long docentry;

    /**
     * 关联主表开票编号
     */
    @TableField("ISInvoiceNo")
    private String ISInvoiceNo;

    /**
     * 商品品名
     */
    @TableField("PdtName")
    private String PdtName;

    /**
     * 数量
     */
    @TableField("Quantity")
    private BigDecimal Quantity;

    /**
     * 含税单价
     */
    @TableField("UnitCost")
    private BigDecimal UnitCost;

    /**
     * 无税单价
     */
    @TableField("UnitCostNt")
    private BigDecimal UnitCostNt;

    /**
     * 无税金额
     */
    @TableField("SubSumValue")
    private BigDecimal SubSumValue;

    /**
     * 税额
     */
    @TableField("TaxtAmount")
    private BigDecimal TaxtAmount;

    /**
     * 税率
     */
    @TableField("taxrate")
    private BigDecimal Taxrate;

    /**
     * 价税合计
     */
    @TableField("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 进口订单号
     */
    @TableField("orderno")
    private String Orderno;

    /**
     * 结算单号
     */
    @TableField("settleno")
    private Long settleno;

    /**
     * 进口订单id
     */
    @TableField("orderid")
    private Integer orderid;




}
