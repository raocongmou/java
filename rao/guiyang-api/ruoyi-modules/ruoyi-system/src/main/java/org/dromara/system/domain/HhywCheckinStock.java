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
 * 入库单辅助对象 hhyw_checkin_stock
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_checkin_stock")
public class HhywCheckinStock extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 入库单ID
     */
    @TableField("warehsid")
    private Long warehsid;

    /**
     * 入库单明细ID
     */
    @TableField("warehsmid")
    private Long warehsmid;

    /**
     * 入库单号
     */
    @TableField("warehsno")
    private Long warehsno;

    /**
     * 入库单类型
     */
    @TableField("warehscode")
    private String warehscode;

    /**
     * 仓库编码
     */
    @TableField("warelocno")
    private String warelocno;

    /**
     * 商品ID
     */
    @TableField("pdtid")
    private Long pdtid;

    /**
     * 商品编码
     */
    @TableField("pdtno1")
    private String pdtno1;

    /**
     * 批次号
     */
    @TableField("lotno")
    private String lotno;

    /**
     * 入库标识
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 验收标识
     */
    @TableField("ys_flag")
    private Long ysFlag;

    /**
     * 验收日期
     */
    @TableField("ys_date")
    private Date ysDate;

    /**
     * 采购合同类型
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 采购商品识别码
     */
    @TableField("ordermid")
    private Long ordermid;

    /**
     * 内采合同/进口定单号(hhyw_purchaseorders.pono / hhyw_impcontracts.orderno)
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 进口定单ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 进口发票号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 进口发票ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;

    /**
     * 进口商品ID
     */
    @TableField("impnoticmid")
    private Long impnoticmid;

    /**
     * 部门id
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 制单人id
     */
    @TableField("empid")
    private Long empid;

    /**
     * 单位转换比
     */
    @TableField("uomrate")
    private BigDecimal uomrate;

    /**
     * 含税成本价
     */
    @TableField("cbj")
    private BigDecimal cbj;

    /**
     * 不含税成本价
     */
    @TableField("bhscbj")
    private BigDecimal bhscbj;

    /**
     * 采购单位
     */
    @TableField("uom")
    private String uom;

    /**
     * 装箱率
     */
    @TableField("amountps")
    private BigDecimal amountps;

    /**
     * 应入库数量
     */
    @TableField("yrk_sl")
    private BigDecimal yrkSl;

    /**
     * 应入库件数
     */
    @TableField("yrk_js")
    private BigDecimal yrkJs;

    /**
     * 实入库数量
     */
    @TableField("srk_sl")
    private BigDecimal srkSl;

    /**
     * 实入库件数
     */
    @TableField("srk_js")
    private BigDecimal srkJs;

    /**
     * 外币金额	(amountfin1)
     */
    @TableField("pk_sl")
    private BigDecimal pkSl;

    /**
     * 含税金额(RMB)
     */
    @TableField("pk_js")
    private BigDecimal pkJs;

    /**
     * 不含税金额(RMB)
     */
    @TableField("pk_sl1")
    private BigDecimal pkSl1;

    /**
     * 增值税（atramount）
     */
    @TableField("pk_js1")
    private BigDecimal pkJs1;

    /**
     * 出库验收数量
     */
    @TableField("ckys_sl")
    private BigDecimal ckysSl;

    /**
     * 出库验收件数
     */
    @TableField("ckys_js")
    private BigDecimal ckysJs;

    /**
     * 出库验收未确认数量
     */
    @TableField("ckys_sl1")
    private BigDecimal ckysSl1;

    /**
     * 出库验收未确认件数
     */
    @TableField("ckys_js1")
    private BigDecimal ckysJs1;

    /**
     * 结余数量
     */
    @TableField("jy_sl")
    private BigDecimal jySl;

    /**
     * 结余件数
     */
    @TableField("jy_js")
    private BigDecimal jyJs;

    /**
     * 预定数量
     */
    @TableField("yd_sl")
    private BigDecimal ydSl;

    /**
     * 预定件数
     */
    @TableField("yd_js")
    private BigDecimal ydJs;

    /**
     * 预定未确认数量
     */
    @TableField("yd_sl1")
    private BigDecimal ydSl1;

    /**
     * 预定未确认件数
     */
    @TableField("yd_js1")
    private BigDecimal ydJs1;

    /**
     * 可预定数量
     */
    @TableField("kyd_sl")
    private BigDecimal kydSl;

    /**
     * 可预定件数
     */
    @TableField("kyd_js")
    private BigDecimal kydJs;

    /**
     * 仓库名称
     */
    @TableField("wareloc")
    private String wareloc;

    /**
     * 原始入库单ID
     */
    @TableField("originalsid")
    private Long originalsid;

    /**
     * 原始入库单明细ID
     */
    @TableField("originalid")
    private Long originalid;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 入库币别
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 核算本位币
     */
    @TableField("currencycode1")
    private String currencycode1;

    /**
     * 汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 开票数量
     */
    @TableField("kp_sl")
    private BigDecimal kpSl;

    /**
     * 开票金额
     */
    @TableField("kp_amount")
    private BigDecimal kpAmount;

    /**
     * 费用金额
     */
    @TableField("fee")
    private BigDecimal fee;

    /**
     * 贸易方式
     */
    @TableField("tradetype")
    private String tradetype;

    /**
     * 预留
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 开票核销标记（0：未开票核销；1：部分开票核销；2：全部开票核销）
     */
    @TableField("flag6")
    private Long flag6;

    /**
     * 最后一次操作时间(用户获取期初库存比较)
     */
    @TableField("finishdate")
    private Date finishdate;

    /**
     * 开票核销数量
     */
    @TableField("kphx_sl")
    private BigDecimal kphxSl;

    /**
     * 开票核销含税金额
     */
    @TableField("kphx_amount")
    private BigDecimal kphxAmount;

    /**
     * 开票核销无税金额
     */
    @TableField("kphx_amountnt")
    private BigDecimal kphxAmountnt;

    /**
     * 开票核销税额
     */
    @TableField("kphx_taxamount")
    private BigDecimal kphxTaxamount;

    /**
     * 入库日期
     */
    @TableField("rkdate")
    private Date rkdate;

    /**
     * 销售开票数量
     */
    @TableField("xskp_sl")
    private BigDecimal xskpSl;

    /**
     * 销售开票含税金额
     */
    @TableField("xskp_amount")
    private BigDecimal xskpAmount;

    /**
     * 销售开票无税金额
     */
    @TableField("xskp_amountnt")
    private BigDecimal xskpAmountnt;

    /**
     * 原始单据类型
     */
    @TableField("source_objectno")
    private String sourceObjectno;

    /**
     * 原始单据ID
     */
    @TableField("source_objid")
    private Long sourceObjid;

    /**
     * 原始单据编码
     */
    @TableField("source_objno")
    private String sourceObjno;

    /**
     * 原始单据明细ID
     */
    @TableField("source_objmid")
    private Long sourceObjmid;

    /**
     * 采购发票号
     */
    @TableField("poinvno")
    private String poinvno;

    /**
     * 默认系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
