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
 * 客户商品对象 ie_crm_productinfo
 *
 * @author Xsx
 * @date 2025-02-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_crm_productinfo")
public class IeCrmProductinfo extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableField("mid")
    private Long mid;

    /**
     * 客户编号
     */
    @TableField("custno")
    private String custno;

    /**
     * 商品编号 海关编号
     */
    @TableField("pdtcodeno")
    private String pdtcodeno;

    /**
     * 中文名
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 英文名
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 单价
     */
    @TableField("unitprice")
    private BigDecimal unitprice;

    /**
     * 商品大类
     */
    @TableField("pdtclass")
    private String pdtclass;

    /**
     * 审批标识 1是已审批
     */
    @TableField("auditflag")
    private String auditflag;

    /**
     * 审批人
     */
    @TableField("auditman")
    private Long auditman;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 审批结果
     */
    @TableField("auditopinion")
    private String auditopinion;

    /**
     * 1
     */
    @TableField("sbys")
    private String sbys;

    /**
     * 1
     */
    @TableField("checkflag")
    private String checkflag;




}
