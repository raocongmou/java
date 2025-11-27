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
 * 产地登记对象 ie_cert_origin_reg_forms
 *
 * @author Xsx
 * @date 2025-01-26
 */
@Data
@DS("sqlserverdb")
@TableName("ie_cert_origin_reg_forms")
public class IeCertOriginRegForms {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 单据号
     */
    @TableField("docno")
    private String docno;

    /**
     * 签发日期
     */
    @TableField("signdate")
    private Date signdate;

    private Long employeeid;

    /**
     * 原产地证号
     */
    @TableField("certorino")
    private String certorino;

    /**
     * 证书号
     */
    @TableField("certno")
    private String certno;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 发票号码
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 应付（成本）
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 应收（收入）
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 业务员编码
     */
    @TableField("employeeno")
    private String employeeno;

    /**
     * 单证员
     */
    @TableField("empid1")
    private Long empid1;

    /**
     * 制证人
     */
    @TableField("printman")
    private Long printman;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 业务员姓名
     */
    @TableField("employeename")
    private String employeename;

    /**
     * 单证员姓名
     */
    @TableField("empname1")
    private String empname1;

    /**
     * 制单人姓名
     */
    @TableField("empname")
    private String empname;

    /**
     * 制证人姓名
     */
    @TableField("printmanname")
    private String printmanname;


}
