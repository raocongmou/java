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
 * 信用证资料对象 hhyw_criditletter
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_criditletter")
public class HhywCriditletter extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 信用证金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 申请日期
     */
    @TableField("issuedate")
    private Date issuedate;

    /**
     * 信用证有效日期
     */
    @TableField("expireddate")
    private Date expireddate;

    /**
     * 信用证天数
     */
    @TableField("paydaysdesc")
    private String paydaysdesc;

    /**
     * 开证银行
     */
    @TableField("appbank")
    private String appbank;

    /**
     * 申请人账号
     */
    @TableField("amountno")
    private String amountno;

    /**
     * 通知银行
     */
    @TableField("advisingbank")
    private String advisingbank;

    /**
     * 议付银行
     */
    @TableField("negobank")
    private String negobank;

    /**
     * 信用证号
     */
    @TableField("creditno")
    private String creditno;

    /**
     * 开证日期
     */
    @TableField("criditdate")
    private Date criditdate;

    /**
     * 执行状态
     */
    @TableField("status")
    private String status;

    /**
     * 商品有关描述
     */
    @TableField("apptext")
    private String apptext;

    /**
     * 所需单据描述
     */
    @TableField("apptext1")
    private String apptext1;

    /**
     * 信用证其他描述
     */
    @TableField("criditdesc")
    private String criditdesc;

    /**
     * 外键：关联主表记录ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;
    /**
     * 开证银行代码
     */
    @TableField("bankcode")
    private String bankcode;

    /**
     * 主键 ID（自增）
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;


}
