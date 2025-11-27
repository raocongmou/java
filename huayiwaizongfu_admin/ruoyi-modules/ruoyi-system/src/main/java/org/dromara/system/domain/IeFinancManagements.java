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
 * 融资管理主对象 ie_financ_managements
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@DS("sqlserverdb")
@TableName("ie_financ_managements")
public class IeFinancManagements {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 融资编号
     */
    @TableField("docno")
    private String docno;

    /**
     * 还款状态（0：未还款；1：部分还款；2：全部还款）
     */
    @TableField("paystatus")
    private String paystatus;

    /**
     * 融资类型（XYZ：信用证融资；XB：信保融资；XY：信用融资）
     */
    @TableField("finatype")
    private String finatype;

    /**
     * 融资日期
     */
    @TableField("startdate")
    private Date startdate;

    /**
     * 到期日期
     */
    @TableField("enddate")
    private Date enddate;

    /**
     * 融资金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 融资月利率
     */
    @TableField("finamonrate")
    private BigDecimal finamonrate;

    /**
     * 融资利息
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 还款金额
     */
    @TableField("payamount")
    private BigDecimal payamount;

    /**
     * 还款利息
     */
    @TableField("payamtrest")
    private BigDecimal payamtrest;

    /**
     * 年化利率
     */
    @TableField("finayearrate")
    private BigDecimal finayearrate;

    /**
     * 资金成本
     */
    @TableField("amount3")
    private BigDecimal amount3;

    /**
     * 实际融资收益
     */
    @TableField("amount4")
    private BigDecimal amount4;

    /**
     * 业务员编码
     */
    @TableField("employeeno")
    private String employeeno;

    /**
     * 业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 所属团队
     */
    @TableField("teamid")
    private Long teamid;

    /**
     * 录入人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 制单日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 审批人
     */
    @TableField("auditman")
    private Long auditman;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;




}
