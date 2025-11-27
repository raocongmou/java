package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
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
 * 国际快递登记对象 ie_express_reg_forms
 *
 * @author Xsx
 * @date 2025-02-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_express_reg_forms")
public class IeExpressRegForms extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 单据号
     */
    @TableField("docno")
    private String docno;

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
     * 寄单日期
     */
    @TableField("expressdate")
    private Date expressdate;

    /**
     * 快递单号
     */
    @TableField("expressno")
    private String expressno;

    /**
     * 目的国编码
     */
    @TableField("countrycode")
    private String countrycode;

    /**
     * 目的国名称
     */
    @TableField("countrynamee")
    private String countrynamee;

    /**
     * 所寄物品
     */
    @TableField("sendtype")
    private String sendtype;

    /**
     * 收件人信息
     */
    @TableField("recinfo")
    private String recinfo;

    /**
     * 支付方式
     */
    @TableField("paytype")
    private String paytype;

    /**
     * 是否收取服务费
     */
    @TableField("feeflag")
    private Long feeflag;

    /**
     * 服务费承担方式
     */
    @TableField("feepayer")
    private String feepayer;

    /**
     * 付款日
     */
    @TableField("feedate")
    private Date feedate;

    /**
     * 费用
     */
    @TableField("fee1")
    private BigDecimal fee1;

    /**
     * 寄件渠道
     */
    @TableField("expchannel")
    private String expchannel;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 客户
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 业务员
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 业务员编码
     */
    @TableField("employeeno")
    private String employeeno;

    /**
     * 单证员
     */
    @TableField("empid")
    private Long empid;

    /**
     * 制单日期
     */
    @TableField("docdate")
    private Date docdate;

}
