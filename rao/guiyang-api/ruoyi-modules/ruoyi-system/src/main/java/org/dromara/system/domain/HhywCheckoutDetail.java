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
 * 出库单辅助对象 hhyw_checkout_detail
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_checkout_detail")
public class HhywCheckoutDetail extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 库存warehsid
     */
    @TableField("warehsid_i")
    private Long warehsidI;

    /**
     * 库存warehsmid
     */
    @TableField("warehsmid_i")
    private Long warehsmidI;

    /**
     * 库存warehsno
     */
    @TableField("warehsno_i")
    private Long warehsnoI;

    /**
     * 出库单warehsid
     */
    @TableField("warehsid_o")
    private Long warehsidO;

    /**
     * 出库单warehsmid
     */
    @TableField("warehsmid_o")
    private Long warehsmidO;

    /**
     * 出库单warehsno
     */
    @TableField("warehsno_o")
    private Long warehsnoO;

    /**
     * 出库单类型
     */
    @TableField("warehscode")
    private String warehscode;

    /**
     * 出库标记
     */
    @TableField("ck_flag")
    private Long ckFlag;

    /**
     * 验收标志 1 是 0 否
     */
    @TableField("ys_flag")
    private Long ysFlag;

    /**
     * 验收日期
     */
    @TableField("ys_date")
    private Date ysDate;

    /**
     * 放货标识 1 是 0 否
     */
    @TableField("fh_flag")
    private Long fhFlag;

    /**
     * 放货日期
     */
    @TableField("fh_date")
    private Date fhDate;

    /**
     * 单据类型编码
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 采购商品识别码
     */
    @TableField("ordermid")
    private Long ordermid;

    /**
     * 进口定单ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    @TableField("orderno")
    private String orderno;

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
     * 进口商品明细ID
     */
    @TableField("impnoticmid")
    private Long impnoticmid;

    /**
     * 销售合同号
     */
    @TableField("isno")
    private String isno;

    /**
     * 销售合同明细ID
     */
    @TableField("ismid")
    private Long ismid;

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
     * 商品中文名称
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 商品英文名称
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 规格
     */
    @TableField("spec")
    private String spec;

    /**
     * 批次号
     */
    @TableField("lotno")
    private String lotno;

    /**
     * 单位
     */
    @TableField("uom")
    private String uom;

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
     * 无税成本价
     */
    @TableField("bhscbj")
    private BigDecimal bhscbj;

    /**
     * 含税销售单价
     */
    @TableField("hsdj")
    private BigDecimal hsdj;

    /**
     * 无税销售单价
     */
    @TableField("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 装箱率
     */
    @TableField("amountps")
    private BigDecimal amountps;

    /**
     * 应出库数量
     */
    @TableField("yck_sl")
    private BigDecimal yckSl;

    /**
     * 应出库件数
     */
    @TableField("yck_js")
    private BigDecimal yckJs;

    /**
     * 实出库数量
     */
    @TableField("sck_sl")
    private BigDecimal sckSl;

    /**
     * 实出库件数
     */
    @TableField("sck_js")
    private BigDecimal sckJs;

    /**
     * 仓库编码
     */
    @TableField("warelocno")
    private String warelocno;

    /**
     * 仓库名称
     */
    @TableField("wareloc")
    private String wareloc;

    /**
     * 客户编码
     */
    @TableField("custno")
    private String custno;

    /**
     * 客户名称
     */
    @TableField("custname")
    private String custname;

    /**
     * 开票标识 1 开票 0 未开票
     */
    @TableField("kp_flag")
    private Long kpFlag;

    /**
     * 开票数量
     */
    @TableField("kp_sl")
    private BigDecimal kpSl;

    /**
     * 开票冲红数量
     */
    @TableField("kpch_sl")
    private BigDecimal kpchSl;

    /**
     * 制单人ID
     */
    @TableField("empid")
    private Long empid;

    /**
     * 部门ID
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 原始的入库单warehsid
     */
    @TableField("originalid")
    private Long originalid;

    /**
     * 原始的入库单warehsmid
     */
    @TableField("originalsid")
    private Long originalsid;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 入库单据的warehscode
     */
    @TableField("warehscode1")
    private String warehscode1;

    /**
     * 贸易方式
     */
    @TableField("tradetype")
    private String tradetype;

    /**
     * 币别
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 销售金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 开票金额
     */
    @TableField("kpamount")
    private BigDecimal kpamount;

    /**
     * 出口开票数量
     */
    @TableField("ckkp_sl")
    private BigDecimal ckkpSl;

    /**
     * 出口开票金额
     */
    @TableField("ckkp_amount")
    private BigDecimal ckkpAmount;

    /**
     * 出口开票日期
     */
    @TableField("ckdate")
    private Date ckdate;

    /**
     * 原始单据类型编码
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
     * 默认系统日期
     */
    @TableField("sysdate")
    private Date sysdate;



}
