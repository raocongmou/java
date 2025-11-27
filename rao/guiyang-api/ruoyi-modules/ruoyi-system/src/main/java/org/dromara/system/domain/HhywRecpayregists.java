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
 * 收款登记对象 hhyw_recpayregists
 *
 * @author Xsx
 * @date 2025-08-19
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_recpayregists")
public class HhywRecpayregists extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 收款编号
     */
    @TableField("rano")
    private String rano;

    /**
     * 付款公司编号
     */
    @TableField("paymentcono")
    private String paymentcono;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 行记录ID
     */
   @TableId(value = "docentry", type = IdType.INPUT)
    private Long docentry;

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
     * 财务确认标记
     */
    @TableField("comform")
    private String comform;

    /**
     * 财务确认日期
     */
    @TableField("recdate")
    private Date recdate;

    /**
     * 确认人ID
     */
    @TableField("acctorid")
    private Long acctorid;

    /**
     * 扩展标记
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 付款公司名
     */
    @TableField("paymentco")
    private String paymentco;

    /**
     * 收款类型
     */
    @TableField("raclass")
    private String raclass;

    /**
     * 收款日期
     */
    @TableField("recievedate")
    private Date recievedate;

    /**
     * 原币金额
     */
    @TableField("amntfeesum")
    private BigDecimal amntfeesum;

    /**
     * 收款方式
     */
    @TableField("paymode")
    private String paymode;

    /**
     * 收款银行
     */
    @TableField("bankname1")
    private String bankname1;

    /**
     * 折RMB汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 收款账号
     */
    @TableField("acountno1")
    private String acountno1;

    /**
     * 金额CNY
     */
    @TableField("amntfeeasum")
    private BigDecimal amntfeeasum;

    /**
     * 制作日期
     */
    @TableField("issuedate")
    private Date issuedate;


    /** 业务员ID（取进口定单的业务员） */
    @TableField("saleperson")
    private Integer saleperson;

    @TableField(exist = false)
    private String acctorname;





}
