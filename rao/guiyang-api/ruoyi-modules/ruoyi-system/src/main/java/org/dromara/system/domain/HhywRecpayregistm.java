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
 * 收款登记明细对象 hhyw_recpayregistm
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_recpayregistm")
public class HhywRecpayregistm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 分类
     */
    @TableField("control")
    private String control;

    /**
     * 收款项目
     */
    @TableField("itemtype")
    private String itemtype;

    /**
     * 收款金额
     */
    @TableField("amntfeesum")
    private BigDecimal amntfeesum;

    /**
     * 进口订单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 预留
     */
    @TableField("wt_code")
    private String wtCode;

    /**
     * 预留
     */
    @TableField("wt_name")
    private String wtName;

    /**
     * 录入人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 确认日期
     */
    @TableField("condate")
    private Date condate;

    /**
     * 确认人
     */
    @TableField("conperson")
    private Long conperson;

    /**
     * 行记录ID
     */
    @TableId(value = "recmid", type = IdType.AUTO)
    private Long recmid;

    /**
     * 主表记录ID
     */
    @TableField("docentry")
    private Long docentry;

    /**
     * 收款单号
     */
    @TableField("rano")
    private String rano;

    /**
     * 业务单据类型
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 进口定单ID
     */
    @TableField("ordersid")
    private Long ordersid;

    /**
     * 收款金额CNY
     */
    @TableField("amntfeeasum")
    private Long amntfeeasum;

    /**
     * 备注
     */
    @TableField("comment")
    private String comment;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 业务员
     */
    @TableField("saleperson")
    private Integer saleperson;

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
     * 扩展标记
     */
    @TableField("flag3")
    private Long flag3;

    /**
     * 扩展字符
     */
    @TableField("refno1")
    private String refno1;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /** 合作方编码，数据库存值 */
    @TableField("employeeid")
    private Integer employeeid;

    /** 合作方名称，根据 employeeid 显示，不入库 */
    @TableField(exist = false)
    private String employeeName;




}
