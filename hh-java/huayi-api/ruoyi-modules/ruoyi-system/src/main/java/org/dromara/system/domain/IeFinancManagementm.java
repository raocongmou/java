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
 * 还款明细对象 ie_financ_managementm
 *
 * @author Xsx
 * @date 2025-01-24
 */
@Data
@DS("sqlserverdb")
@TableName("ie_financ_managementm")
public class IeFinancManagementm {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 融资管理id
     */
    @TableField("fpkid")
    private Long fpkid;

    /**
     * 融资编号
     */
    @TableField("docno")
    private String docno;

    /**
     * 实际还款日
     */
    @TableField("paydate")
    private Date paydate;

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
     * 资金成本
     */
    @TableField("costamt")
    private BigDecimal costamt;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 付款单id
     */
    @TableField("paysid")
    private Long paysid;

    /**
     * 付款单号
     */
    @TableField("payno")
    private String payno;




}
