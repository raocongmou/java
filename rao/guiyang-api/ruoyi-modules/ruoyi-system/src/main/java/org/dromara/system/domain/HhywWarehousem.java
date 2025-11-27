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
 * 创建仓库商品对象 hhyw_warehousem
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_warehousem")
public class HhywWarehousem extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "WareHsMId", type = IdType.AUTO)
    private Long WareHsMId;

    /**
     * 主表关联ID
     */
    @TableField("WareHsId")
    private Long WareHsId;

    /**
     * 商品ID
     */
    @TableField("PdtId")
    private Long PdtId;

    /**
     * 商品编码
     */
    @TableField("pdtno1")
    private String pdtno1;

    /**
     * 商品名称
     */
    @TableField("PdtNamec")
    private String PdtNamec;

    /**
     * 批号
     */
    @TableField("LotNo")
    private String LotNo;

    /**
     * 规格
     */
    @TableField("spec")
    private String spec;

    /**
     * 装箱率
     */
    @TableField("Amountps")
    private BigDecimal Amountps;

    /**
     * 采购单位
     */
    @TableField("UOM")
    private String UOM;

    /**
     * 包装单位
     */
    @TableField("UOM1")
    private String UOM1;

    /**
     * 含税成本价
     */
    @TableField("UnitCost")
    private BigDecimal UnitCost;

    /**
     * 无税成本价
     */
    @TableField("UnitCostNT")
    private BigDecimal UnitCostNT;

    /**
     * 应入件数
     */
    @TableField("InQnttyItem")
    private BigDecimal InQnttyItem;

    /**
     * 应入数量
     */
    @TableField("InQnttypiece")
    private BigDecimal InQnttypiece;

    /**
     * 应入含税金额
     */
    @TableField("AmntrmbIn")
    private BigDecimal AmntrmbIn;

    /**
     * 应入无税金额
     */
    @TableField("AmntrmbntIn")
    private BigDecimal AmntrmbntIn;

    /**
     * 实入件数
     */
    @TableField("RecQnttyItem")
    private BigDecimal RecQnttyItem;

    /**
     * 实入数量
     */
    @TableField("RecQnttyPiece")
    private BigDecimal RecQnttyPiece;

    /**
     * 实入含税金额
     */
    @TableField("Amountrmb")
    private BigDecimal Amountrmb;

    /**
     * 实入无税金额
     */
    @TableField("Amountrmbnt")
    private BigDecimal Amountrmbnt;

    /**
     * 应出件数
     */
    @TableField("OutQnttyItem1")
    private BigDecimal OutQnttyItem1;

    /**
     * 应出数量
     */
    @TableField("OutQnttyPiece1")
    private BigDecimal OutQnttyPiece1;

    /**
     * 实出件数
     */
    @TableField("OutFQnttyItem1")
    private BigDecimal OutFQnttyItem1;

    /**
     * 实出数量
     */
    @TableField("OutFQnttyPiece1")
    private BigDecimal OutFQnttyPiece1;

    /**
     * 含税金额
     */
    @TableField("AmntRMB1")
    private BigDecimal AmntRMB1;

    /**
     * 无税金额
     */
    @TableField("AmntRMBNT1")
    private BigDecimal AmntRMBNT1;

    /**
     * 体积
     */
    @TableField("Volume")
    private BigDecimal Volume;

    /**
     * 毛重
     */
    @TableField("GrossWeight")
    private BigDecimal GrossWeight;

    /**
     * 仓库编码
     */
    @TableField("WareLocNo")
    private String WareLocNo;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 增值税退税率
     */
    @TableField("DTRA")
    private BigDecimal DTRA;

    /**
     * 消费税退税率
     */
    @TableField("DTRC")
    private BigDecimal DTRC;

    /**
     * 外币单价
     */
    @TableField("UnitCostF1")
    private BigDecimal UnitCostF1;

    /**
     * 外币金额
     */
    @TableField("AmountFIn1")
    private BigDecimal AmountFIn1;

    /**
     * 预留
     */
    @TableField("Taxamount")
    private BigDecimal Taxamount;

    /**
     * 入库单供货商编码/出库单客户编码
     */
    @TableField("VendorNo")
    private String VendorNo;

    /**
     * 入库单供货商名称/出库单客户名称
     */
    @TableField("CoNameC")
    private String CoNameC;

    /**
     * 增值税
     */
    @TableField("ATRAmount")
    private BigDecimal ATRAmount;

    /**
     * 消费税
     */
    @TableField("TRCAmount")
    private BigDecimal TRCAmount;

    /**
     * 关税
     */
    @TableField("TRCSAmount")
    private BigDecimal TRCSAmount;

    /**
     * 含税金额
     */
    @TableField("amntrmb")
    private BigDecimal amntrmb;

    /**
     * 无税金额
     */
    @TableField("amntrmbnt")
    private BigDecimal amntrmbnt;

    /**
     * 仓库名称
     */
    @TableField("wareloc")
    private String wareloc;

    /**
     * 入库单warehsmid
     */
    @TableField("originalid")
    private Long originalid;

    /**
     * 销售金额
     */
    @TableField("transferamountout")
    private BigDecimal transferamountout;

    /**
     * 采购合同类型（PM02：内采；SM17：进口）
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 进口定单ID（hhyw_impcontracts.impordersid)
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 进口发票ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;

    /**
     * 进口发票号
     */
    @TableField("invoiceno")
    private String invoiceno;

    /**
     * 采购商品识别码
     */
    @TableField("ordermid")
    private Long ordermid;

    /**
     * 进口发票商品ID
     */
    @TableField("impnoticmid")
    private Long impnoticmid;

    /**
     * 制单人ID
     */
    @TableField("empid")
    private Long empid;

    /**
     * 单据类型编码
     */
    @TableField("warehscode")
    private String warehscode;

    /**
     * 单位转换比
     */
    @TableField("uomrate")
    private BigDecimal uomrate;

    /**
     * 验收标识 1 已验收 0 未验收
     */
    @TableField("ys_flag")
    private Long ysFlag;

    /**
     * 商品英文名称
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 关税税率
     */
    @TableField("trcst")
    private BigDecimal trcst;

    /**
     * 消费税征税率
     */
    @TableField("trc")
    private BigDecimal trc;

    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 其它税率
     */
    @TableField("othertaxrate")
    private BigDecimal othertaxrate;

    /**
     * 其它税额
     */
    @TableField("othertaxamount")
    private BigDecimal othertaxamount;

    /**
     * 完税金额
     */
    @TableField("paytaxamount")
    private BigDecimal paytaxamount;

    /**
     * 开票标识
     */
    @TableField("kp_flag")
    private Long kpFlag;

    /**
     * 验收日期
     */
    @TableField("ys_date")
    private Date ysDate;

    /**
     * 出库对应销售含税单价
     */
    @TableField("hsdj")
    private BigDecimal hsdj;

    /**
     * 出库对应销售无税单价
     */
    @TableField("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 出入库单据号
     */
    @TableField("warehsno")
    private Long warehsno;

    /**
     * 销售合同号(ie_inlandsales.isno)
     */
    @TableField("isno")
    private String isno;

    /**
     * 销售配货商品ID(ie_inlandsalem.ispdtid)
     */
    @TableField("ismid")
    private Long ismid;

    /**
     * 入库对应warehsid,出库对应入库单warehsid
     */
    @TableField("originalsid")
    private Long originalsid;

    /**
     * 默认0
     */
    @TableField("sotype")
    private Long sotype;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 部门
     */
    @TableField("deptid")
    private Long deptid;

    /**
     * 采购币别
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 采购原币金额
     */
    @TableField("ws_amount")
    private BigDecimal wsAmount;

    /**
     * 扩展
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 销售合同商品ID(ie_inlandsalem1.ismid)
     */
    @TableField("ismid1")
    private Long ismid1;

    /**
     * 贸易方式
     */
    @TableField("tradetype")
    private String tradetype;

    /**
     * 原产地
     */
    @TableField("originalcountry")
    private String originalcountry;

    /**
     * 生产厂家
     */
    @TableField("pmanufactory")
    private String pmanufactory;

    /**
     * 提单号
     */
    @TableField("packageno")
    private String packageno;

    /**
     * 款号
     */
    @TableField("ticketno")
    private String ticketno;

    /**
     * 来源单据类型编码
     */
    @TableField("source_objectno")
    private String sourceObjectno;

    /**
     * 来源单据ID
     */
    @TableField("source_objid")
    private Long sourceObjid;

    /**
     * 来源单据编码
     */
    @TableField("source_objno")
    private String sourceObjno;

    /**
     * 来源单据明细ID
     */
    @TableField("source_objmid")
    private Long sourceObjmid;

    /**
     * 默认系统日期
     */
    @TableField("sysdate")
    private Date sysdate;






}
