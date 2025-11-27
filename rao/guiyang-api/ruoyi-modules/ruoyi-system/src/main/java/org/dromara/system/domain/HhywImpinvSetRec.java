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
 * 结算单收款信息对象 hhyw_impinv_set_rec
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impinv_set_rec")
public class HhywImpinvSetRec extends MyBaseEntity{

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
     * 收款单号
     */
    @TableField("rano")
    private String rano;

    /**
     * 收款单明细ID
     */
    @TableField("recmid")
    private Integer recmid;

    /**
     * 收款项目
     */
    @TableField("itemtype")
    private String itemtype;

    /**
     * 收款日期
     */
    @TableField("issuedate")
    private Date issuedate;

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
     * 原币金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 人民币金额
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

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
    @TableField("flag1")
    private Long flag1;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;




}
