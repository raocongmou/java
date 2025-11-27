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
 * 远期结汇对象 ie_forwardsets
 *
 * @author Xsx
 * @date 2025-01-20
 */
@Data
@DS("sqlserverdb")
@TableName("ie_forwardsets")
public class IeForwardsets {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 远结编号
     */
    @TableField("docno")
    private String docno;

    /**
     * 交割状态
     */
    @TableField("setstatus")
    private String setstatus;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 锁汇日期
     */
    @TableField("lockdate")
    private Date lockdate;

    /**
     * 锁汇币种
     */
    @TableField("lockcurrencycode")
    private String lockcurrencycode;

    /**
     * 锁汇金额
     */
    @TableField("lockamount")
    private BigDecimal lockamount;

    /**
     * 锁汇汇率
     */
    @TableField("lockexchrate")
    private BigDecimal lockexchrate;

    /**
     * 保证金比例
     */
    @TableField("marginrate")
    private BigDecimal marginrate;

    /**
     * 保证金金额
     */
    @TableField("marginamount")
    private BigDecimal marginamount;

    /**
     * 到期类型
     */
    @TableField("settype")
    private String settype;

    /**
     * 到期起始日
     */
    @TableField("sdate")
    private Date sdate;

    /**
     * 到期终止日
     */
    @TableField("edate")
    private Date edate;

    /**
     * 远结类型
     */
    @TableField("fartype")
    private String fartype;

    /**
     * 已交割金额
     */
    @TableField("payamount")
    private BigDecimal payamount;

    /**
     * 已释放保证金金额
     */
    @TableField("marginrelamt")
    private BigDecimal marginrelamt;

    /**
     * 团队
     */
    @TableField("teamid")
    private Long teamid;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 业务员编码
     */
    @TableField("employeeno")
    private String employeeno;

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


    /**
     * 公司简称
     */
    @TableField("refno1")
    private String refno1;


}
