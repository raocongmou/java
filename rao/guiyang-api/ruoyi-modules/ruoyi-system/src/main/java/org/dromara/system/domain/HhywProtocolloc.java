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
 * 协议相关信息存储对象 hhyw_protocolloc
 *
 * @author Xsx
 * @date 2025-08-14
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_protocolloc")
public class HhywProtocolloc extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 协议号
     */
    @TableField("protocolno")
    private String protocolno;

    /**
     * 公司简称，下拉选择框，有统一调用窗口
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 保证金率
     */
    @TableField("bzrate")
    private BigDecimal bzrate;

    /**
     * 生效起始日期
     */
    @TableField("validdate1")
    private Date validdate1;

    /**
     * 部门，根据选择的合作方返回对应的部门，不可编辑
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 单据生成日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 审批人
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 扩展字段
     */
    @TableField("refno1")
    private String refno1;

    /**
     * 扩展字段
     */
    @TableField("refno2")
    private String refno2;

    /**
     * 扩展字段
     */
    @TableField("refno3")
    private String refno3;

    /**
     * 扩展字段
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展字段
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 扩展字段
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * 协议币种，下拉币种选择框，默认USD
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 合作方编码，下拉选择框，有统一调用接口
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 手续费方式，0 表示费率，1 表示金额
     */
    @TableField("feetype")
    private Long feetype;

    /**
     * 手续费率
     */
    @TableField("feerate")
    private BigDecimal feerate;

    /**
     * 手续费金额
     */
    @TableField("fee")
    private BigDecimal fee;

    /**
     * 生效终止日期
     */
    @TableField("validdate2")
    private Date validdate2;

    /**
     * 业务员，根据选择的合作方返回对应的业务员，不可编辑
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 制单人，默认当前登录人不可编辑
     */
    @TableField("empid")
    private Long empid;

    /**
     * 制单日期，默认当前日期不可编辑
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     * 协议金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * 签约日期，默认当前日期可编辑
     */
    @TableField("signdate")
    private Date signdate;

    /**
     * 签约地点
     */
    @TableField("signsite")
    private String signsite;

    /**
     * 审批状态，不可编辑，新建默认D，即未申请审批
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 主要商品
     */
    @TableField("mainproduct")
    private String mainproduct;
    /**
     * 当前时间
     */
    @TableField("currentDate")
    private Date currentDate;
}
