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
 * 进口订单主对象 hhyw_impcontracts
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impcontracts")
public class HhywImpcontracts extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 外商合同号
     */
    @TableField("custrefno")
    private String custrefno;

    /**
     * 合作方编码
     */
    @TableField("employeeid")
    private Long employeeid;

    /**
     * 供货商编码
     */
    @TableField("custno")
    private String custno;

    /**
     * 供货商名称
     */
    @TableField("conamee")
    private String conamee;

    /**
     * 贸易国编码
     */
    @TableField("countrycode")
    private String countrycode;

    /**
     * 贸易国名称
     */
    @TableField("countryname")
    private String countryname;

    /**
     * 合作协议
     */
    @TableField("protocolno")
    private String protocolno;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 合作方级别
     */
    @TableField("partnerlevel")
    private String partnerlevel;

    /**
     * 签约日期
     */
    @TableField("signdate")
    private Date signdate;

    /**
     * 签约地点
     */
    @TableField("signsite")
    private String signsite;

    /**
     * 付款方式
     */
    @TableField("payterm")
    private String payterm;

    /**
     * 付款期限
     */
    @TableField("expectdays")
    private String expectdays;

    /**
     * 最晚开证/付款期
     */
    @TableField("lcdate")
    private Date lcdate;

    /**
     * 最晚装船期
     */
    @TableField("lastshipdate")
    private Date lastshipdate;

    /**
     * 价格条款
     */
    @TableField("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @TableField("dlvport")
    private String dlvport;

    /**
     * 提货方式，收款放货、信用放货
     */
    @TableField("contracttype")
    private String contracttype;

    /**
     * 预计到单日期
     */
    @TableField("rcvorddate")
    private Date rcvorddate;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 汇率（美元）
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    @TableField("totalprice")
    private BigDecimal totalprice;

    /**
     * 美元金额，汇率（美元）*合同金额
     */
    @TableField("totalpricea")
    private BigDecimal totalpricea;

    /**
     * 合同数量
     */
    @TableField("totalquantity")
    private BigDecimal totalquantity;

    /**
     * 手续费方式
     */
    @TableField("feetype")
    private Long feetype;

    /**
     * 手续费率%
     */
    @TableField("feerate")
    private BigDecimal feerate;

    /**
     * 手续费金额
     */
    @TableField("fee")
    private BigDecimal fee;

    /**
     * 保证金比例
     */
    @TableField("bzrate")
    private BigDecimal bzrate;

    /**
     * 业务员
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 制作日期
     */
    @TableField("orderdate")
    private Date orderdate;

    /**
     * 执行状态，U 正常 C 执行完毕 S 终止 新增默认C
     */
    @TableField("status")
    private String status;

    /**
     * 开证标记，0 为开证 1 已开证
     */
    @TableField("kz_flag")
    private Long kzFlag;

    /**
     * 到单标记，0 未到单 1 部分到单 2 全部到单
     */
    @TableField("dd_flag")
    private Long ddFlag;

    /**
     * 入库标记，0 未入库 1 部分入库 2 全部入库
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 订单ID
     */
    @TableId(value = "impordersid", type = IdType.AUTO)
    private Long impordersid;

    /**
     * 审批人ID
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 入库数量
     */
    @TableField("rkquantity")
    private BigDecimal rkquantity;

    /**
     * 入库金额
     */
    @TableField("rk_amount")
    private BigDecimal rkAmount;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 分批
     */
    @TableField("partialshipment")
    private String partialshipment;

    /**
     * 转运
     */
    @TableField("transhipment")
    private String transhipment;

    /**
     * 受理订单主键ID
     */
    @TableField("empOrderSid")
    private Long empOrderSid;

    /**
     * 租户id
     */
    @TableField("tenant_id")
    private String tenantId;
}
