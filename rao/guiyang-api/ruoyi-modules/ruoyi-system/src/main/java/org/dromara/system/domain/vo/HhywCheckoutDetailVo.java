package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywCheckoutDetail;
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
 * 出库单辅助视图对象 hhyw_checkout_detail
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywCheckoutDetail.class)
public class HhywCheckoutDetailVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 库存warehsid
     */
    @ExcelProperty(value = "库存warehsid")
    @JsonProperty("warehsid_i")
    private Long warehsidI;

    /**
     * 库存warehsmid
     */
    @ExcelProperty(value = "库存warehsmid")
    @JsonProperty("warehsmid_i")
    private Long warehsmidI;

    /**
     * 库存warehsno
     */
    @ExcelProperty(value = "库存warehsno")
    @JsonProperty("warehsno_i")
    private Long warehsnoI;

    /**
     * 出库单warehsid
     */
    @ExcelProperty(value = "出库单warehsid")
    @JsonProperty("warehsid_o")
    private Long warehsidO;

    /**
     * 出库单warehsmid
     */
    @ExcelProperty(value = "出库单warehsmid")
    @JsonProperty("warehsmid_o")
    private Long warehsmidO;

    /**
     * 出库单warehsno
     */
    @ExcelProperty(value = "出库单warehsno")
    @JsonProperty("warehsno_o")
    private Long warehsnoO;

    /**
     * 出库单类型
     */
    @ExcelProperty(value = "出库单类型")
    @JsonProperty("warehscode")
    private String warehscode;

    /**
     * 出库标记
     */
    @ExcelProperty(value = "出库标记")
    @JsonProperty("ck_flag")
    private Long ckFlag;

    /**
     * 验收标志 1 是 0 否
     */
    @ExcelProperty(value = "验收标志 1 是 0 否")
    @JsonProperty("ys_flag")
    private Long ysFlag;

    /**
     * 验收日期
     */
    @ExcelProperty(value = "验收日期")
    @JsonProperty("ys_date")
    private Date ysDate;

    /**
     * 放货标识 1 是 0 否
     */
    @ExcelProperty(value = "放货标识 1 是 0 否")
    @JsonProperty("fh_flag")
    private Long fhFlag;

    /**
     * 放货日期
     */
    @ExcelProperty(value = "放货日期")
    @JsonProperty("fh_date")
    private Date fhDate;

    /**
     * 单据类型编码
     */
    @ExcelProperty(value = "单据类型编码")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 采购商品识别码
     */
    @ExcelProperty(value = "采购商品识别码")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 进口定单ID
     */
    @ExcelProperty(value = "进口定单ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    @ExcelProperty(value = "内采合同/进口定单号")
    @JsonProperty("orderno")
    private String orderno;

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
     * 进口商品明细ID
     */
    @ExcelProperty(value = "进口商品明细ID")
    @JsonProperty("impnoticmid")
    private Long impnoticmid;

    /**
     * 销售合同号
     */
    @ExcelProperty(value = "销售合同号")
    @JsonProperty("isno")
    private String isno;

    /**
     * 销售合同明细ID
     */
    @ExcelProperty(value = "销售合同明细ID")
    @JsonProperty("ismid")
    private Long ismid;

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
     * 商品中文名称
     */
    @ExcelProperty(value = "商品中文名称")
    @JsonProperty("pdtnamec")
    private String pdtnamec;

    /**
     * 商品英文名称
     */
    @ExcelProperty(value = "商品英文名称")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 规格
     */
    @ExcelProperty(value = "规格")
    @JsonProperty("spec")
    private String spec;

    /**
     * 批次号
     */
    @ExcelProperty(value = "批次号")
    @JsonProperty("lotno")
    private String lotno;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    @JsonProperty("uom")
    private String uom;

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
     * 无税成本价
     */
    @ExcelProperty(value = "无税成本价")
    @JsonProperty("bhscbj")
    private BigDecimal bhscbj;

    /**
     * 含税销售单价
     */
    @ExcelProperty(value = "含税销售单价")
    @JsonProperty("hsdj")
    private BigDecimal hsdj;

    /**
     * 无税销售单价
     */
    @ExcelProperty(value = "无税销售单价")
    @JsonProperty("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 装箱率
     */
    @ExcelProperty(value = "装箱率")
    @JsonProperty("amountps")
    private BigDecimal amountps;

    /**
     * 应出库数量
     */
    @ExcelProperty(value = "应出库数量")
    @JsonProperty("yck_sl")
    private BigDecimal yckSl;

    /**
     * 应出库件数
     */
    @ExcelProperty(value = "应出库件数")
    @JsonProperty("yck_js")
    private BigDecimal yckJs;

    /**
     * 实出库数量
     */
    @ExcelProperty(value = "实出库数量")
    @JsonProperty("sck_sl")
    private BigDecimal sckSl;

    /**
     * 实出库件数
     */
    @ExcelProperty(value = "实出库件数")
    @JsonProperty("sck_js")
    private BigDecimal sckJs;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("warelocno")
    private String warelocno;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("wareloc")
    private String wareloc;

    /**
     * 客户编码
     */
    @ExcelProperty(value = "客户编码")
    @JsonProperty("custno")
    private String custno;

    /**
     * 客户名称
     */
    @ExcelProperty(value = "客户名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 开票标识 1 开票 0 未开票
     */
    @ExcelProperty(value = "开票标识 1 开票 0 未开票")
    @JsonProperty("kp_flag")
    private Long kpFlag;

    /**
     * 开票数量
     */
    @ExcelProperty(value = "开票数量")
    @JsonProperty("kp_sl")
    private BigDecimal kpSl;

    /**
     * 开票冲红数量
     */
    @ExcelProperty(value = "开票冲红数量")
    @JsonProperty("kpch_sl")
    private BigDecimal kpchSl;

    /**
     * 制单人ID
     */
    @ExcelProperty(value = "制单人ID")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 原始的入库单warehsid
     */
    @ExcelProperty(value = "原始的入库单warehsid")
    @JsonProperty("originalid")
    private Long originalid;

    /**
     * 原始的入库单warehsmid
     */
    @ExcelProperty(value = "原始的入库单warehsmid")
    @JsonProperty("originalsid")
    private Long originalsid;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 入库单据的warehscode
     */
    @ExcelProperty(value = "入库单据的warehscode")
    @JsonProperty("warehscode1")
    private String warehscode1;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式")
    @JsonProperty("tradetype")
    private String tradetype;

    /**
     * 币别
     */
    @ExcelProperty(value = "币别")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 销售金额
     */
    @ExcelProperty(value = "销售金额")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 开票金额
     */
    @ExcelProperty(value = "开票金额")
    @JsonProperty("kpamount")
    private BigDecimal kpamount;

    /**
     * 出口开票数量
     */
    @ExcelProperty(value = "出口开票数量")
    @JsonProperty("ckkp_sl")
    private BigDecimal ckkpSl;

    /**
     * 出口开票金额
     */
    @ExcelProperty(value = "出口开票金额")
    @JsonProperty("ckkp_amount")
    private BigDecimal ckkpAmount;

    /**
     * 出口开票日期
     */
    @ExcelProperty(value = "出口开票日期")
    @JsonProperty("ckdate")
    private Date ckdate;

    /**
     * 原始单据类型编码
     */
    @ExcelProperty(value = "原始单据类型编码")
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
     * 默认系统日期
     */
    @ExcelProperty(value = "默认系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


}
