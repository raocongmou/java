package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 保单登记对象 ie_policy_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Data
@DS("sqlserverdb")
@TableName("ie_policy_reg_forms")
public class IePolicyRegForms {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 单据号
     */
    @TableField("docno")
    private String docno;

    /**
     * 保险公司
     */
    @TableField("custno")
    private String custno;

    /**
     * 保险公司名称
     */
    @TableField("custname")
    private String custname;

    /**
     * 保单发票号码
     */
    @TableField("poinvno")
    private String poinvno;

    /**
     * 发票号码
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 保单号
     */
    @TableField("pono")
    private String pono;

    /**
     * 投保币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 投保金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 最终扣费
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 单证员
     */
    @TableField("empid")
    private Long empid;

    /**
     * 扣费日期
     */
    @TableField("feedate")
    private Date feedate;

    /**
     * 制单日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;



}
