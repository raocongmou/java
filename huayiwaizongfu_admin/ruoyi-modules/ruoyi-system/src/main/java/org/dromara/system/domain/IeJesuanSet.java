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
 * 出口结算单收汇信息对象 ie_jesuan_set
 *
 * @author Xsx
 * @date 2025-01-23
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_jesuan_set")
public class IeJesuanSet extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "MID",type = IdType.AUTO)
    private Long MID;

    /**
     * 关联主表主键
     */
    @TableField("SID")
    private Long SID;

    /**
     * 关联的收汇水单明细主键
     */
    @TableField("pkid")
    private Long pkid;

    /**
     * 关联的收汇水单主键
     */
    @TableField("fpkid")
    private Long fpkid;

    /**
     * 收汇单号
     */
    @TableField("settlementno")
    private String settlementno;

    /**
     * 结汇日期
     */
    @TableField("settlementdate")
    private Date settlementdate;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 折RMB汇率
     */
    @TableField("exchangerate")
    private BigDecimal exchangerate;

    /**
     * 入账金额(原币)
     */
    @TableField("settlementmoney")
    private BigDecimal settlementmoney;

    /**
     * 折USD汇率
     */
    @TableField("abroadcharge")
    private BigDecimal abroadcharge;

    /**
     * 结算金额(原币)
     */
    @TableField("setybamount")
    private BigDecimal setybamount;

    /**
     * 结算金额(USD)
     */
    @TableField("setusdamount")
    private BigDecimal setusdamount;

    /**
     * 结算金额(人民币)
     */
    @TableField("setrmbamount")
    private BigDecimal setrmbamount;

    /**
     * 摘要
     */
    @TableField("note")
    private String note;

    /**
     * 付款公司
     */
    @TableField("cmpid")
    private String cmpid;

    /**
     * 国别
     */
    @TableField("countryname")
    private String countryname;

}
