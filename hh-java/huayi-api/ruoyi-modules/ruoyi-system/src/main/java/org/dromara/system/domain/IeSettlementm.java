package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 【请填写功能名称】对象 ie_settlementM
 *
 * @author Xsx
 * @date 2025-01-21
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_settlementM")
public class IeSettlementm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    private Long pkid;

    private Long fpkid;

    private String invoiceno;

    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    private BigDecimal settlementmoney;

    private BigDecimal settlementmoneystat;

    private BigDecimal abroadcharge;

    private BigDecimal commision;

    private BigDecimal abroadbankcharge;

    private BigDecimal foreigncurrencypostage;

    private BigDecimal bankcharge;

    private BigDecimal postage;

    private BigDecimal othercharge;

    private BigDecimal negotiatinginterest;

    private BigDecimal enteraccountmoney;

    @TableField("DeptId")
    private Long DeptId;

    private Long groupid;

    private Long empid;
    @TableField("Verifyno")
    private String Verifyno;
    @TableField("Pingzz")
    private String Pingzz;
    @TableField("Pingzh")
    private Long Pingzh;
    @TableField("Acctmon")
    private String Acctmon;
    @TableField("Control10")
    private String Control10;

    private String objectno;
    @TableField("OrderNo")
    private String OrderNo;
    @TableField("ContractNo")
    private String ContractNo;

    private Date confdate;

    private Long empid1;

    private Long jzflag;

    private BigDecimal jzamountrmb;

    private BigDecimal jzamountyb;

    private BigDecimal exchrate;

    private Long teamid;

}
