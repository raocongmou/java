package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 收汇水单对象 ie_settlements
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_settlements")
public class IeSettlements extends MyBaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId
    private Long pkid;

    private String settlementno;

    private Date settlementdate;

    private String settlementbank;

    private String cmpid;

    private String currencycode;

    private BigDecimal totalmoney;

    private BigDecimal totalmoneystat;

    private BigDecimal settlementmoney;

    private BigDecimal settlementmoneystat;

    private BigDecimal exchangerate;

    private BigDecimal exchangeratestat;

    private BigDecimal abroadcharge;

    private BigDecimal commision;

    private BigDecimal abroadbankcharge;

    private BigDecimal foreigncurrencypostage;

    private BigDecimal bankcharge;

    private BigDecimal postage;

    private BigDecimal othercharge;

    private Long negotiatingdays;

    private BigDecimal negotiatingrate;

    private BigDecimal negotiatinginterest;

    private BigDecimal enteraccountmoney;

    private String applyno;

    private String verifyno;

    private Long deptid;

    private Long groupid;

    private Long empid;

    private String summary;

    private Long control1;

    private Long control2;

    private Long control3;

    private BigDecimal borrowm;

    private Date inputdate;

    private String Rectype;

    private String Pingzz;

    private Long Pingzh;

    private String Acctmon;

    private String Control10;

    private String conamejc;

    @TableField("isAudit")
    private Long isAudit;

    @TableField("AuditDate")
    private Date AuditDate;

    @TableField("AuditMan")
    private Long AuditMan;

    @TableField("AuditDes")
    private String AuditDes;

    private String countrycode;

    private String countryzjm;

    private String countryname;

    private String accountno;

    private Long flag1;

    private Long flag2;

    private Long flag3;

    private String senno;

    private String senmatter;

    private String sencomment;

    private Long employeeid;

    private String employeeno;

    private String serialno;

    @TableField(updateStrategy = FieldStrategy.ALWAYS)
    private Date exchangedate;

    private Long docid;

    private String docno;

    private BigDecimal relamount;

    private String accountno1;

    private String refno1;

    private String refno2;

    private String refno3;

    private Long flag4;

    private Long flag5;

    private Long flag6;

}
