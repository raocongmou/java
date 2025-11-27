package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywCheckinStock;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 入库单辅助视图对象 hhyw_checkin_stock
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywCheckinStock.class)
public class HhywCheckinStockVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 入库单ID
     */
    @ExcelProperty(value = "入库单ID")
    @JsonProperty("warehsid")
    private Long warehsid;

    /**
     * 入库单明细ID
     */
    @ExcelProperty(value = "入库单明细ID")
    @JsonProperty("warehsmid")
    private Long warehsmid;

    /**
     * 入库单号
     */
    @ExcelProperty(value = "入库单号")
    @JsonProperty("warehsno")
    private Long warehsno;

    /**
     * 入库单类型
     */
    @ExcelProperty(value = "入库单类型")
    @JsonProperty("warehscode")
    private String warehscode;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("warelocno")
    private String warelocno;

    /**
     * 商品ID
     */
    @ExcelProperty(value = "商品ID")
    @JsonProperty("pdtid")
    private Long pdtid;

    /**
     * 商品编码
     */
    @ExcelProperty(value = "商品编码")
    @JsonProperty("pdtno1")
    private String pdtno1;

    /**
     * 批次号
     */
    @ExcelProperty(value = "批次号")
    @JsonProperty("lotno")
    private String lotno;

    /**
     * 入库标识
     */
    @ExcelProperty(value = "入库标识")
    @JsonProperty("rk_flag")
    private Long rkFlag;

    /**
     * 验收标识
     */
    @ExcelProperty(value = "验收标识")
    @JsonProperty("ys_flag")
    private Long ysFlag;

    /**
     * 验收日期
     */
    @ExcelProperty(value = "验收日期")
    @JsonProperty("ys_date")
    private Date ysDate;

    /**
     * 采购合同类型
     */
    @ExcelProperty(value = "采购合同类型")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 采购商品识别码
     */
    @ExcelProperty(value = "采购商品识别码")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 内采合同/进口定单号(hhyw_purchaseorders.pono / hhyw_impcontracts.orderno)
     */
    @ExcelProperty(value = "内采合同/进口定单号(hhyw_purchaseorders.pono / hhyw_impcontracts.orderno)")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 进口发票号
     */
    @ExcelProperty(value = "进口发票号")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 进口发票ID
     */
    @ExcelProperty(value = "进口发票ID")
    @JsonProperty("impnoticsid")
    private Long impnoticsid;

    /**
     * 进口商品ID
     */
    @ExcelProperty(value = "进口商品ID")
    @JsonProperty("impnoticmid")
    private Long impnoticmid;

    /**
     * 部门id
     */
    @ExcelProperty(value = "部门id")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 制单人id
     */
    @ExcelProperty(value = "制单人id")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 单位转换比
     */
    @ExcelProperty(value = "单位转换比")
    @JsonProperty("uomrate")
    private BigDecimal uomrate;

    /**
     * 含税成本价
     */
    @ExcelProperty(value = "含税成本价")
    @JsonProperty("cbj")
    private BigDecimal cbj;

    /**
     * 不含税成本价
     */
    @ExcelProperty(value = "不含税成本价")
    @JsonProperty("bhscbj")
    private BigDecimal bhscbj;

    /**
     * 采购单位
     */
    @ExcelProperty(value = "采购单位")
    @JsonProperty("uom")
    private String uom;

    /**
     * 装箱率
     */
    @ExcelProperty(value = "装箱率")
    @JsonProperty("amountps")
    private BigDecimal amountps;

    /**
     * 应入库数量
     */
    @ExcelProperty(value = "应入库数量")
    @JsonProperty("yrk_sl")
    private BigDecimal yrkSl;

    /**
     * 应入库件数
     */
    @ExcelProperty(value = "应入库件数")
    @JsonProperty("yrk_js")
    private BigDecimal yrkJs;

    /**
     * 实入库数量
     */
    @ExcelProperty(value = "实入库数量")
    @JsonProperty("srk_sl")
    private BigDecimal srkSl;

    /**
     * 实入库件数
     */
    @ExcelProperty(value = "实入库件数")
    @JsonProperty("srk_js")
    private BigDecimal srkJs;

    /**
     * 外币金额	(amountfin1)
     */
    @ExcelProperty(value = "外币金额	(amountfin1)")
    @JsonProperty("pk_sl")
    private BigDecimal pkSl;

    /**
     * 含税金额(RMB)
     */
    @ExcelProperty(value = "含税金额(RMB)")
    @JsonProperty("pk_js")
    private BigDecimal pkJs;

    /**
     * 不含税金额(RMB)
     */
    @ExcelProperty(value = "不含税金额(RMB)")
    @JsonProperty("pk_sl1")
    private BigDecimal pkSl1;

    /**
     * 增值税（atramount）
     */
    @ExcelProperty(value = "增值税", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "a=tramount")
    @JsonProperty("pk_js1")
    private BigDecimal pkJs1;

    /**
     * 出库验收数量
     */
    @ExcelProperty(value = "出库验收数量")
    @JsonProperty("ckys_sl")
    private BigDecimal ckysSl;

    /**
     * 出库验收件数
     */
    @ExcelProperty(value = "出库验收件数")
    @JsonProperty("ckys_js")
    private BigDecimal ckysJs;

    /**
     * 出库验收未确认数量
     */
    @ExcelProperty(value = "出库验收未确认数量")
    @JsonProperty("ckys_sl1")
    private BigDecimal ckysSl1;

    /**
     * 出库验收未确认件数
     */
    @ExcelProperty(value = "出库验收未确认件数")
    @JsonProperty("ckys_js1")
    private BigDecimal ckysJs1;

    /**
     * 结余数量
     */
    @ExcelProperty(value = "结余数量")
    @JsonProperty("jy_sl")
    private BigDecimal jySl;

    /**
     * 结余件数
     */
    @ExcelProperty(value = "结余件数")
    @JsonProperty("jy_js")
    private BigDecimal jyJs;

    /**
     * 预定数量
     */
    @ExcelProperty(value = "预定数量")
    @JsonProperty("yd_sl")
    private BigDecimal ydSl;

    /**
     * 预定件数
     */
    @ExcelProperty(value = "预定件数")
    @JsonProperty("yd_js")
    private BigDecimal ydJs;

    /**
     * 预定未确认数量
     */
    @ExcelProperty(value = "预定未确认数量")
    @JsonProperty("yd_sl1")
    private BigDecimal ydSl1;

    /**
     * 预定未确认件数
     */
    @ExcelProperty(value = "预定未确认件数")
    @JsonProperty("yd_js1")
    private BigDecimal ydJs1;

    /**
     * 可预定数量
     */
    @ExcelProperty(value = "可预定数量")
    @JsonProperty("kyd_sl")
    private BigDecimal kydSl;

    /**
     * 可预定件数
     */
    @ExcelProperty(value = "可预定件数")
    @JsonProperty("kyd_js")
    private BigDecimal kydJs;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("wareloc")
    private String wareloc;

    /**
     * 原始入库单ID
     */
    @ExcelProperty(value = "原始入库单ID")
    @JsonProperty("originalsid")
    private Long originalsid;

    /**
     * 原始入库单明细ID
     */
    @ExcelProperty(value = "原始入库单明细ID")
    @JsonProperty("originalid")
    private Long originalid;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 入库币别
     */
    @ExcelProperty(value = "入库币别")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 核算本位币
     */
    @ExcelProperty(value = "核算本位币")
    @JsonProperty("currencycode1")
    private String currencycode1;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 开票数量
     */
    @ExcelProperty(value = "开票数量")
    @JsonProperty("kp_sl")
    private BigDecimal kpSl;

    /**
     * 开票金额
     */
    @ExcelProperty(value = "开票金额")
    @JsonProperty("kp_amount")
    private BigDecimal kpAmount;

    /**
     * 费用金额
     */
    @ExcelProperty(value = "费用金额")
    @JsonProperty("fee")
    private BigDecimal fee;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式")
    @JsonProperty("tradetype")
    private String tradetype;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 开票核销标记（0：未开票核销；1：部分开票核销；2：全部开票核销）
     */
    @ExcelProperty(value = "开票核销标记", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=：未开票核销；1：部分开票核销；2：全部开票核销")
    @JsonProperty("flag6")
    private Long flag6;

    /**
     * 最后一次操作时间(用户获取期初库存比较)
     */
    @ExcelProperty(value = "最后一次操作时间(用户获取期初库存比较)")
    @JsonProperty("finishdate")
    private Date finishdate;

    /**
     * 开票核销数量
     */
    @ExcelProperty(value = "开票核销数量")
    @JsonProperty("kphx_sl")
    private BigDecimal kphxSl;

    /**
     * 开票核销含税金额
     */
    @ExcelProperty(value = "开票核销含税金额")
    @JsonProperty("kphx_amount")
    private BigDecimal kphxAmount;

    /**
     * 开票核销无税金额
     */
    @ExcelProperty(value = "开票核销无税金额")
    @JsonProperty("kphx_amountnt")
    private BigDecimal kphxAmountnt;

    /**
     * 开票核销税额
     */
    @ExcelProperty(value = "开票核销税额")
    @JsonProperty("kphx_taxamount")
    private BigDecimal kphxTaxamount;

    /**
     * 入库日期
     */
    @ExcelProperty(value = "入库日期")
    @JsonProperty("rkdate")
    private Date rkdate;

    /**
     * 销售开票数量
     */
    @ExcelProperty(value = "销售开票数量")
    @JsonProperty("xskp_sl")
    private BigDecimal xskpSl;

    /**
     * 销售开票含税金额
     */
    @ExcelProperty(value = "销售开票含税金额")
    @JsonProperty("xskp_amount")
    private BigDecimal xskpAmount;

    /**
     * 销售开票无税金额
     */
    @ExcelProperty(value = "销售开票无税金额")
    @JsonProperty("xskp_amountnt")
    private BigDecimal xskpAmountnt;

    /**
     * 原始单据类型
     */
    @ExcelProperty(value = "原始单据类型")
    @JsonProperty("source_objectno")
    private String sourceObjectno;

    /**
     * 原始单据ID
     */
    @ExcelProperty(value = "原始单据ID")
    @JsonProperty("source_objid")
    private Long sourceObjid;

    /**
     * 原始单据编码
     */
    @ExcelProperty(value = "原始单据编码")
    @JsonProperty("source_objno")
    private String sourceObjno;

    /**
     * 原始单据明细ID
     */
    @ExcelProperty(value = "原始单据明细ID")
    @JsonProperty("source_objmid")
    private Long sourceObjmid;

    /**
     * 采购发票号
     */
    @ExcelProperty(value = "采购发票号")
    @JsonProperty("poinvno")
    private String poinvno;

    /**
     * 默认系统日期
     */
    @ExcelProperty(value = "默认系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;




}
