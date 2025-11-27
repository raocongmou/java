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
 * 结算单付款费用信息对象 hhyw_impinv_set_payfee
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impinv_set_payfee")
public class HhywImpinvSetPayfee extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 主表ID
     */
    @TableField("settleid")
    private Long settleid;

    /**
     * 主表结算单号
     */
    @TableField("settleno")
    private String settleno;

    /**
     * 付款单号
     */
    @TableField("payno")
    private String payno;

    /**
     * 付款单明细ID
     */
    @TableField("paymentmid")
    private Integer paymentmid;

    /**
     * 原币金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 单据类型
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 单据号
     */
    @TableField("docno")
    private String docno;

    /**
     * 付款项目
     */
    @TableField("payitem")
    private String payitem;

    /**
     * 付款日期
     */
    @TableField("paydate")
    private Date paydate;

    /**
     * 付款方式
     */
    @TableField("paymode")
    private String paymode;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 费用货款标识 0 费用 1 货款
     */
    @TableField("acctcode")
    private String acctcode;

    /**
     * 收款单位编码
     */
    @TableField("custno")
    private String custno;

    /**
     * 收款单位名称
     */
    @TableField("custname")
    private String custname;

    /**
     * 预留
     */
    @TableField("refno")
    private String refno;

    /**
     * 预留
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;




}
