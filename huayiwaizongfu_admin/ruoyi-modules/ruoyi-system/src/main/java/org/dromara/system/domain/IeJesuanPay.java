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
 * 出口结算单付款信息对象 ie_jesuan_pay
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_jesuan_pay")
public class IeJesuanPay extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "MID",type = IdType.AUTO)
    private Long MID;

    /**
     * 主表主键
     */
    @TableField("SID")
    private Long SID;

    /**
     * 付款明细id
     */
    @TableField("PaymentMID")
    private Long PaymentMID;

    /**
     * 付款单号
     */
    @TableField("payno")
    private String payno;

    /**
     * 付款日期
     */
    @TableField("duepaydate")
    private Date duepaydate;

    /**
     * 收款单位
     */
    @TableField("rcvconame")
    private String rcvconame;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 折RMB汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 1
     */
    @TableField("dueamount")
    private BigDecimal dueamount;

    /**
     * 1
     */
    @TableField("payybamount")
    private BigDecimal payybamount;

    /**
     * 1
     */
    @TableField("payrmbamount")
    private BigDecimal payrmbamount;

    /**
     * 1
     */
    @TableField("note")
    private String note;


    /**
     * 往来编码
     */
//    @TableField("companyno")
//    private String companyno;



}
