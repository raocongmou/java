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
 * 【请填写功能名称】对象 bank_remittance_rec
 *
 * @author Xsx
 * @date 2025-02-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("bank_remittance_rec")
public class BankRemittanceRec extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableField("ORISEQ")
    private String ORISEQ;

    /**
     * 本方单位
     */
    @TableField("ACTNAM")
    private String ACTNAM;

    /**
     * 本方账号
     */
    @TableField("ACTNBR")
    private String ACTNBR;

    /**
     * 银行流水号
     */
    @TableField("BNKFLW")
    private String BNKFLW;

    /**
     * 交易日期
     */
    @TableField("BNKTIM")
    private Date BNKTIM;

    /**
     * 对方账号
     */
    @TableField("OTHACT")
    private String OTHACT;

    /**
     * 对方单位
     */
    @TableField("OTHNAM")
    private String OTHNAM;

    /**
     * 对方开户行
     */
    @TableField("OTHOPN")
    private String OTHOPN;

    /**
     * 收汇金额
     */
    @TableField("TRSBAL")
    private BigDecimal TRSBAL;

    /**
     * 用途
     */
    @TableField("NUSAGE")
    private String NUSAGE;

    /**
     * 币种
     */
    @TableField("CCYNBR")
    private String CCYNBR;

    /**
     * 单据类型
     */
    @TableField("doctype")
    private String doctype;

    /**
     * 收汇水单号
     */
    @TableField("setno")
    private String setno;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    @TableField("ITMDIR")
    private Integer ITMDIR;


}
