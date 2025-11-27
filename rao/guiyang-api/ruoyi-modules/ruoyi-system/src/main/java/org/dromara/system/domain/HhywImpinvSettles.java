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
 * 代理进口结算单主表对象 hhyw_impinv_settles
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impinv_settles")
public class HhywImpinvSettles extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 结算单号
     */
    @TableField("settleno")
    private String settleno;

    /**
     * 结算日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 部门ID
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 合作方ID
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 业务员ID
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 制单人ID
     */
    @TableField("empid")
    private Long empid;

    /**
     * 合作协议号
     */
    @TableField("protocolno")
    private String protocolno;

    /**
     * 供货商编码
     */
    @TableField("vendorno")
    private String vendorno;

    /**
     * 供货商名称
     */
    @TableField("vendorname")
    private String vendorname;

    /**
     * 贸易类型编码
     */
    @TableField("ordertypeno")
    private String ordertypeno;

    /**
     * 贸易类型名称
     */
    @TableField("ordertype")
    private String ordertype;

    /**
     * 币别
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 开证兑CNY汇率
     */
    @TableField("exchrate1")
    private BigDecimal exchrate1;

    /**
     * 预留
     */
    @TableField("exchrate2")
    private BigDecimal exchrate2;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 审批人ID
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 进口定单金额（原币）
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 开证金额（原币）合计
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 到单金额（原币）合计
     */
    @TableField("amount3")
    private BigDecimal amount3;

    /**
     * 付汇金额（原币）合计
     */
    @TableField("amount4")
    private BigDecimal amount4;

    /**
     * 付汇金额CNY合计
     */
    @TableField("amount5")
    private BigDecimal amount5;

    /**
     * 收款金额
     */
    @TableField("amount6")
    private BigDecimal amount6;

    /**
     * 手续费金额
     */
    @TableField("amount7")
    private BigDecimal amount7;

    /**
     * 需支付金额
     */
    @TableField("amount8")
    private BigDecimal amount8;

    /**
     * 预留
     */
    @TableField("amount9")
    private BigDecimal amount9;

    /**
     * 预留
     */
    @TableField("amount10")
    private BigDecimal amount10;

    /**
     * 预留
     */
    @TableField("amount11")
    private BigDecimal amount11;

    /**
     * 预留
     */
    @TableField("amount12")
    private BigDecimal amount12;

    /**
     * 进口增值税
     */
    @TableField("taxamount1")
    private BigDecimal taxamount1;

    /**
     * 进口关税
     */
    @TableField("taxamount2")
    private BigDecimal taxamount2;

    /**
     * 消费税
     */
    @TableField("taxamount3")
    private BigDecimal taxamount3;

    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 预留
     */
    @TableField("accounttype")
    private String accounttype;

    /**
     * 手续费率
     */
    @TableField("feerate")
    private BigDecimal feerate;

    /**
     * 备注
     */
    @TableField("memo")
    private String memo;

    /**
     * 进口定单号
     */
    @TableField("docid")
    private Long docid;

    /**
     * 进口定单ID
     */
    @TableField("docno")
    private String docno;

    /**
     * 开票方式
     */
    @TableField("basetype")
    private String basetype;

    /**
     * 外商合同号
     */
    @TableField("refno1")
    private String refno1;

    /**
     * 预留
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 制单日期
     */
    @TableField("setdate")
    private Date setdate;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 已付金额
     */
    @TableField("feeamount")
    private BigDecimal feeamount;

    /**
     * 结算金额
     */
    @TableField("jsamount")
    private BigDecimal jsamount;


    /**
     *费用合计
     */
    @TableField("fyamount")
    private BigDecimal fyamount;


    /**
     * 应收金额
     */
    @TableField("ysje")
    private BigDecimal ysje;



    /**
     * 付款金额
     */
    @TableField("fkje")
    private BigDecimal fkje;

    /**
     * 租户ID
     */
    @TableField("tenant_id")
    private String tenantId;






}
