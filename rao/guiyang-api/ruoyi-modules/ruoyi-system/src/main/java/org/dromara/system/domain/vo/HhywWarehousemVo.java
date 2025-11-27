package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywWarehousem;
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
 * 创建仓库商品视图对象 hhyw_warehousem
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywWarehousem.class)
public class HhywWarehousemVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("WareHsMId")
    private Long WareHsMId;

    /**
     * 主表关联ID
     */
    @ExcelProperty(value = "主表关联ID")
    @JsonProperty("WareHsId")
    private Long WareHsId;

    /**
     * 商品ID
     */
    @ExcelProperty(value = "商品ID")
    @JsonProperty("PdtId")
    private Long PdtId;

    /**
     * 商品编码
     */
    @ExcelProperty(value = "商品编码")
    @JsonProperty("pdtno1")
    private String pdtno1;

    /**
     * 商品名称
     */
    @ExcelProperty(value = "商品名称")
    @JsonProperty("PdtNamec")
    private String PdtNamec;

    /**
     * 批号
     */
    @ExcelProperty(value = "批号")
    @JsonProperty("LotNo")
    private String LotNo;

    /**
     * 规格
     */
    @ExcelProperty(value = "规格")
    @JsonProperty("spec")
    private String spec;

    /**
     * 装箱率
     */
    @ExcelProperty(value = "装箱率")
    @JsonProperty("Amountps")
    private BigDecimal Amountps;

    /**
     * 采购单位
     */
    @ExcelProperty(value = "采购单位")
    @JsonProperty("UOM")
    private String UOM;

    /**
     * 包装单位
     */
    @ExcelProperty(value = "包装单位")
    @JsonProperty("UOM1")
    private String UOM1;

    /**
     * 含税成本价
     */
    @ExcelProperty(value = "含税成本价")
    @JsonProperty("UnitCost")
    private BigDecimal UnitCost;

    /**
     * 无税成本价
     */
    @ExcelProperty(value = "无税成本价")
    @JsonProperty("UnitCostNT")
    private BigDecimal UnitCostNT;

    /**
     * 应入件数
     */
    @ExcelProperty(value = "应入件数")
    @JsonProperty("InQnttyItem")
    private BigDecimal InQnttyItem;

    /**
     * 应入数量
     */
    @ExcelProperty(value = "应入数量")
    @JsonProperty("InQnttypiece")
    private BigDecimal InQnttypiece;

    /**
     * 应入含税金额
     */
    @ExcelProperty(value = "应入含税金额")
    @JsonProperty("AmntrmbIn")
    private BigDecimal AmntrmbIn;

    /**
     * 应入无税金额
     */
    @ExcelProperty(value = "应入无税金额")
    @JsonProperty("AmntrmbntIn")
    private BigDecimal AmntrmbntIn;

    /**
     * 实入件数
     */
    @ExcelProperty(value = "实入件数")
    @JsonProperty("RecQnttyItem")
    private BigDecimal RecQnttyItem;

    /**
     * 实入数量
     */
    @ExcelProperty(value = "实入数量")
    @JsonProperty("RecQnttyPiece")
    private BigDecimal RecQnttyPiece;

    /**
     * 实入含税金额
     */
    @ExcelProperty(value = "实入含税金额")
    @JsonProperty("Amountrmb")
    private BigDecimal Amountrmb;

    /**
     * 实入无税金额
     */
    @ExcelProperty(value = "实入无税金额")
    @JsonProperty("Amountrmbnt")
    private BigDecimal Amountrmbnt;

    /**
     * 应出件数
     */
    @ExcelProperty(value = "应出件数")
    @JsonProperty("OutQnttyItem1")
    private BigDecimal OutQnttyItem1;

    /**
     * 应出数量
     */
    @ExcelProperty(value = "应出数量")
    @JsonProperty("OutQnttyPiece1")
    private BigDecimal OutQnttyPiece1;

    /**
     * 实出件数
     */
    @ExcelProperty(value = "实出件数")
    @JsonProperty("OutFQnttyItem1")
    private BigDecimal OutFQnttyItem1;

    /**
     * 实出数量
     */
    @ExcelProperty(value = "实出数量")
    @JsonProperty("OutFQnttyPiece1")
    private BigDecimal OutFQnttyPiece1;

    /**
     * 含税金额
     */
    @ExcelProperty(value = "含税金额")
    @JsonProperty("AmntRMB1")
    private BigDecimal AmntRMB1;

    /**
     * 无税金额
     */
    @ExcelProperty(value = "无税金额")
    @JsonProperty("AmntRMBNT1")
    private BigDecimal AmntRMBNT1;

    /**
     * 体积
     */
    @ExcelProperty(value = "体积")
    @JsonProperty("Volume")
    private BigDecimal Volume;

    /**
     * 毛重
     */
    @ExcelProperty(value = "毛重")
    @JsonProperty("GrossWeight")
    private BigDecimal GrossWeight;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("WareLocNo")
    private String WareLocNo;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 增值税退税率
     */
    @ExcelProperty(value = "增值税退税率")
    @JsonProperty("DTRA")
    private BigDecimal DTRA;

    /**
     * 消费税退税率
     */
    @ExcelProperty(value = "消费税退税率")
    @JsonProperty("DTRC")
    private BigDecimal DTRC;

    /**
     * 外币单价
     */
    @ExcelProperty(value = "外币单价")
    @JsonProperty("UnitCostF1")
    private BigDecimal UnitCostF1;

    /**
     * 外币金额
     */
    @ExcelProperty(value = "外币金额")
    @JsonProperty("AmountFIn1")
    private BigDecimal AmountFIn1;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("Taxamount")
    private BigDecimal Taxamount;

    /**
     * 入库单供货商编码/出库单客户编码
     */
    @ExcelProperty(value = "入库单供货商编码/出库单客户编码")
    @JsonProperty("VendorNo")
    private String VendorNo;

    /**
     * 入库单供货商名称/出库单客户名称
     */
    @ExcelProperty(value = "入库单供货商名称/出库单客户名称")
    @JsonProperty("CoNameC")
    private String CoNameC;

    /**
     * 增值税
     */
    @ExcelProperty(value = "增值税")
    @JsonProperty("ATRAmount")
    private BigDecimal ATRAmount;

    /**
     * 消费税
     */
    @ExcelProperty(value = "消费税")
    @JsonProperty("TRCAmount")
    private BigDecimal TRCAmount;

    /**
     * 关税
     */
    @ExcelProperty(value = "关税")
    @JsonProperty("TRCSAmount")
    private BigDecimal TRCSAmount;

    /**
     * 含税金额
     */
    @ExcelProperty(value = "含税金额")
    @JsonProperty("amntrmb")
    private BigDecimal amntrmb;

    /**
     * 无税金额
     */
    @ExcelProperty(value = "无税金额")
    @JsonProperty("amntrmbnt")
    private BigDecimal amntrmbnt;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("wareloc")
    private String wareloc;

    /**
     * 入库单warehsmid
     */
    @ExcelProperty(value = "入库单warehsmid")
    @JsonProperty("originalid")
    private Long originalid;

    /**
     * 销售金额
     */
    @ExcelProperty(value = "销售金额")
    @JsonProperty("transferamountout")
    private BigDecimal transferamountout;

    /**
     * 采购合同类型（PM02：内采；SM17：进口）
     */
    @ExcelProperty(value = "采购合同类型", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "P=M02：内采；SM17：进口")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 进口定单ID（hhyw_impcontracts.impordersid)
     */
    @ExcelProperty(value = "进口定单ID", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "进口定单ID（hhyw_impcontracts.impordersid)")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    @ExcelProperty(value = "内采合同/进口定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 进口发票ID
     */
    @ExcelProperty(value = "进口发票ID")
    @JsonProperty("impnoticsid")
    private Long impnoticsid;

    /**
     * 进口发票号
     */
    @ExcelProperty(value = "进口发票号")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * 采购商品识别码
     */
    @ExcelProperty(value = "采购商品识别码")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 进口发票商品ID
     */
    @ExcelProperty(value = "进口发票商品ID")
    @JsonProperty("impnoticmid")
    private Long impnoticmid;

    /**
     * 制单人ID
     */
    @ExcelProperty(value = "制单人ID")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 单据类型编码
     */
    @ExcelProperty(value = "单据类型编码")
    @JsonProperty("warehscode")
    private String warehscode;

    /**
     * 单位转换比
     */
    @ExcelProperty(value = "单位转换比")
    @JsonProperty("uomrate")
    private BigDecimal uomrate;

    /**
     * 验收标识 1 已验收 0 未验收
     */
    @ExcelProperty(value = "验收标识 1 已验收 0 未验收")
    @JsonProperty("ys_flag")
    private Long ysFlag;

    /**
     * 商品英文名称
     */
    @ExcelProperty(value = "商品英文名称")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 关税税率
     */
    @ExcelProperty(value = "关税税率")
    @JsonProperty("trcst")
    private BigDecimal trcst;

    /**
     * 消费税征税率
     */
    @ExcelProperty(value = "消费税征税率")
    @JsonProperty("trc")
    private BigDecimal trc;

    /**
     * 增值税率
     */
    @ExcelProperty(value = "增值税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 其它税率
     */
    @ExcelProperty(value = "其它税率")
    @JsonProperty("othertaxrate")
    private BigDecimal othertaxrate;

    /**
     * 其它税额
     */
    @ExcelProperty(value = "其它税额")
    @JsonProperty("othertaxamount")
    private BigDecimal othertaxamount;

    /**
     * 完税金额
     */
    @ExcelProperty(value = "完税金额")
    @JsonProperty("paytaxamount")
    private BigDecimal paytaxamount;

    /**
     * 开票标识
     */
    @ExcelProperty(value = "开票标识")
    @JsonProperty("kp_flag")
    private Long kpFlag;

    /**
     * 验收日期
     */
    @ExcelProperty(value = "验收日期")
    @JsonProperty("ys_date")
    private Date ysDate;

    /**
     * 出库对应销售含税单价
     */
    @ExcelProperty(value = "出库对应销售含税单价")
    @JsonProperty("hsdj")
    private BigDecimal hsdj;

    /**
     * 出库对应销售无税单价
     */
    @ExcelProperty(value = "出库对应销售无税单价")
    @JsonProperty("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 出入库单据号
     */
    @ExcelProperty(value = "出入库单据号")
    @JsonProperty("warehsno")
    private Long warehsno;

    /**
     * 销售合同号(ie_inlandsales.isno)
     */
    @ExcelProperty(value = "销售合同号(ie_inlandsales.isno)")
    @JsonProperty("isno")
    private String isno;

    /**
     * 销售配货商品ID(ie_inlandsalem.ispdtid)
     */
    @ExcelProperty(value = "销售配货商品ID(ie_inlandsalem.ispdtid)")
    @JsonProperty("ismid")
    private Long ismid;

    /**
     * 入库对应warehsid,出库对应入库单warehsid
     */
    @ExcelProperty(value = "入库对应warehsid,出库对应入库单warehsid")
    @JsonProperty("originalsid")
    private Long originalsid;

    /**
     * 默认0
     */
    @ExcelProperty(value = "默认0")
    @JsonProperty("sotype")
    private Long sotype;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 采购币别
     */
    @ExcelProperty(value = "采购币别")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 采购原币金额
     */
    @ExcelProperty(value = "采购原币金额")
    @JsonProperty("ws_amount")
    private BigDecimal wsAmount;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 销售合同商品ID(ie_inlandsalem1.ismid)
     */
    @ExcelProperty(value = "销售合同商品ID(ie_inlandsalem1.ismid)")
    @JsonProperty("ismid1")
    private Long ismid1;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式")
    @JsonProperty("tradetype")
    private String tradetype;

    /**
     * 原产地
     */
    @ExcelProperty(value = "原产地")
    @JsonProperty("originalcountry")
    private String originalcountry;

    /**
     * 生产厂家
     */
    @ExcelProperty(value = "生产厂家")
    @JsonProperty("pmanufactory")
    private String pmanufactory;

    /**
     * 提单号
     */
    @ExcelProperty(value = "提单号")
    @JsonProperty("packageno")
    private String packageno;

    /**
     * 款号
     */
    @ExcelProperty(value = "款号")
    @JsonProperty("ticketno")
    private String ticketno;

    /**
     * 来源单据类型编码
     */
    @ExcelProperty(value = "来源单据类型编码")
    @JsonProperty("source_objectno")
    private String sourceObjectno;

    /**
     * 来源单据ID
     */
    @ExcelProperty(value = "来源单据ID")
    @JsonProperty("source_objid")
    private Long sourceObjid;

    /**
     * 来源单据编码
     */
    @ExcelProperty(value = "来源单据编码")
    @JsonProperty("source_objno")
    private String sourceObjno;

    /**
     * 来源单据明细ID
     */
    @ExcelProperty(value = "来源单据明细ID")
    @JsonProperty("source_objmid")
    private Long sourceObjmid;

    /**
     * 默认系统日期
     */
    @ExcelProperty(value = "默认系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


    /**
     * 辅助表主键pkid
     */
    private Long spkid;


}
