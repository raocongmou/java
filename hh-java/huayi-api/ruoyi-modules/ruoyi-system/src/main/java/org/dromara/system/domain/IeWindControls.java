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
 * 风控单对象 ie_windcontrols
 *
 * @author skype
 * @date 2025-03-12
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_windcontrols")
public class IeWindControls extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "docid", type = IdType.AUTO)
    private Long docid;

    /**
     * 风控单号
     */
    @TableField("docno")
    private String docno;

    /**
     * 单据来源
     */
    @TableField("sourcetype")
    private String sourcetype;

    /**
     * 发票号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 报关金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 目的国代码
     */
    @TableField("countrycode")
    private String countrycode;

    /**
     * 目的国(中文)
     */
    @TableField("countryname")
    private String countryname;

    /**
     * 目的国(英文)
     */
    @TableField("countrynamee")
    private String countrynamee;

    /**
     * 工厂
     */
    @TableField("vendorname")
    private String vendorname;

    /**
     * 审核结果
     */
    @TableField("auditflag")
    private Long auditflag;

    /**
     * 审核意见
     */
    @TableField("auditopinion")
    private String auditopinion;

    /**
     * 审核日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 业务员编码
     */
    @TableField("employeeno")
    private String employeeno;

    /**
     * 业务员ID
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 部门ID
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 录入人ID
     */
    @TableField("empid")
    private Long empid;

    /**
     * 录入日期
     */
    @TableField("docdate")
    private Date docdate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 标记
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 扩展
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * 扩展
     */
    @TableField("refno1")
    private String refno1;

    /**
     * 扩展
     */
    @TableField("refno2")
    private String refno2;

    /**
     * 扩展
     */
    @TableField("refno3")
    private String refno3;




}
