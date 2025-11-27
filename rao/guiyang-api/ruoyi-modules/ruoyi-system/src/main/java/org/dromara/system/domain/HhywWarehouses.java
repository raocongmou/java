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
 * 仓库业务主对象 hhyw_warehouses
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_warehouses")
public class HhywWarehouses extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
    @TableId(value = "WareHsId", type = IdType.AUTO)
    private Long WareHsId;

    /**
     * 关联的单据ID
     */
    @TableField("WareHsId1")
    private Long WareHsId1;

    /**
     * 单据字
     */
    @TableField("WareHsW")
    private String WareHsW;

    /**
     * 单据号
     */
    @TableField("WareHsNo")
    private Long WareHsNo;

    /**
     * 单据分类
     */
    @TableField("WareHsType")
    private Long WareHsType;

    /**
     * 单据类型编码
     */
    @TableField("WareHscode")
    private String WareHscode;

    /**
     * 单据类型名称
     */
    @TableField("WareHsClss")
    private String WareHsClss;

    /**
     * 制单日期
     */
    @TableField("WareDate")
    private Date WareDate;

    /**
     * 通知到货日期
     */
    @TableField("GetDate")
    private Date GetDate;

    /**
     * 验收日期
     */
    @TableField("RecieveDate")
    private Date RecieveDate;

    /**
     * 仓库编码
     */
    @TableField("WareLocNo")
    private String WareLocNo;

    /**
     * 仓库名称
     */
    @TableField("WareLoc")
    private String WareLoc;

    /**
     * 关联单据号
     */
    @TableField("WareHsNo1")
    private Long WareHsNo1;

    /**
     * 运费支付
     */
    @TableField("RcvPrt")
    private String RcvPrt;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 内采合同号/进口发票号
     */
    @TableField("PurchaseNo")
    private String PurchaseNo;

    /**
     * 供货商编码
     */
    @TableField("VendorNo")
    private String VendorNo;

    /**
     * 供货商名称
     */
    @TableField("VendorName")
    private String VendorName;

    /**
     * 客户编码
     */
    @TableField("CustNo")
    private String CustNo;

    /**
     * 客户名称
     */
    @TableField("custname")
    private String custname;

    /**
     * 币别
     */
    @TableField("CurrencyCode")
    private String CurrencyCode;

    /**
     * 折CNY汇率
     */
    @TableField("ExchangRt")
    private BigDecimal ExchangRt;

    /**
     * 运费
     */
    @TableField("TransFee")
    private BigDecimal TransFee;

    /**
     * 审批状态
     */
    @TableField("auditStatus")
    private String auditStatus;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 审批人
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 验收人
     */
    @TableField("Custodian")
    private Long Custodian;

    /**
     * 合作方ID
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * 部门ID
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     * 业务员
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 出/入库含税金额
     */
    @TableField("AmntRmb")
    private BigDecimal AmntRmb;

    /**
     * 出/入库无税金额
     */
    @TableField("AmntRmbNT")
    private BigDecimal AmntRmbNT;

    /**
     * 进口到单ID
     */
    @TableField("ExpNoticsId")
    private Long ExpNoticsId;

    /**
     * 销售合同号/进口发票号
     */
    @TableField("ExpNoticNo")
    private String ExpNoticNo;

    /**
     * 应收/应付金额
     */
    @TableField("RPAmount")
    private BigDecimal RPAmount;

    /**
     * 应收/应付日期
     */
    @TableField("RPDate")
    private Date RPDate;

    /**
     * 供货/客户合同号
     */
    @TableField("RefNo")
    private String RefNo;

    /**
     * 发货日期
     */
    @TableField("RRDate")
    private Date RRDate;

    /**
     * 提货方式
     */
    @TableField("OutType")
    private String OutType;

    /**
     * 仓库名称(打印)
     */
    @TableField("WareLoc1")
    private String WareLoc1;

    /**
     * 客户名称(打印)
     */
    @TableField("CustName1")
    private String CustName1;

    /**
     * 出仓费用
     */
    @TableField("feepayer")
    private String feepayer;

    /**
     * 有效日期
     */
    @TableField("validate")
    private Date validate;

    /**
     * 验收标志
     */
    @TableField("ys_flag")
    private Long ysFlag;

    /**
     * 开票标志
     */
    @TableField("kp_flag")
    private Long kpFlag;

    /**
     * 开票金额
     */
    @TableField("kp_amount")
    private BigDecimal kpAmount;

    /**
     * 放货标志
     */
    @TableField("fh_flag")
    private Long fhFlag;

    /**
     * 放货日期
     */
    @TableField("fh_date")
    private Date fhDate;

    /**
     * 运输公司编码
     */
    @TableField("transcono")
    private String transcono;

    /**
     * 运输公司名称
     */
    @TableField("transco")
    private String transco;

    /**
     * 应入库/应出库数量
     */
    @TableField("inqnttypiece")
    private BigDecimal inqnttypiece;

    /**
     * 实入库/实出库数量
     */
    @TableField("recqnttypiece")
    private BigDecimal recqnttypiece;

    /**
     * 入库日期
     */
    @TableField("indate")
    private Date indate;

    /**
     * 出库日期
     */
    @TableField("outdate")
    private Date outdate;

    /**
     * 仓储费
     */
    @TableField("storecharge")
    private BigDecimal storecharge;

    /**
     * 运杂费
     */
    @TableField("Incidental")
    private BigDecimal Incidental;

    /**
     * 附加费
     */
    @TableField("extracharge")
    private BigDecimal extracharge;

    /**
     * 运杂费合计
     */
    @TableField("Incidentalamt")
    private BigDecimal Incidentalamt;

    /**
     * 无明确备注说明
     */
    @TableField("sotype")
    private Long sotype;

    /**
     * 打印标志
     */
    @TableField("printflag")
    private Long printflag;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 制单人
     */
    @TableField("empid")
    private Long empid;

    /**
     * 运输说明
     */
    @TableField("shipmemo")
    private String shipmemo;

    /**
     * 全部入库标记
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 核算本位币
     */
    @TableField("currencycode1")
    private String currencycode1;

    /**
     * 贸易方式
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 有仓单标志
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
     * 出库类型
     */
    @TableField("fhtype")
    private String fhtype;

    /**
     * 合同类型
     */
    @TableField("objectno3")
    private String objectno3;

    /**
     * 提单号
     */
    @TableField("refno1")
    private String refno1;

    /**
     * 进仓单号
     */
    @TableField("ware_entryno")
    private String wareEntryno;

    /**
     * 默认系统日期
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 租户ID
     */
    @TableField("tenant_id")
    private String tenantId;


}
