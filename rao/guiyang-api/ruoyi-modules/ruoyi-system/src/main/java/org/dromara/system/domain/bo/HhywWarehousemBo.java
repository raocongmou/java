package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywWarehousem;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 创建仓库商品业务对象 hhyw_warehousem
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@AutoMapper(target = HhywWarehousem.class, reverseConvertGenerate = false)
public class HhywWarehousemBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    // @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long WareHsMId;

    /**
     * 主表关联ID
     */
    // @NotNull(message = "主表关联ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsId;

    /**
     * 商品ID
     */
    // @NotNull(message = "商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long PdtId;

    /**
     * 商品编码
     */
    // @NotBlank(message = "商品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtno1;

    /**
     * 商品名称
     */
    // @NotBlank(message = "商品名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtNamec;

    /**
     * 批号
     */
    // @NotBlank(message = "批号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String LotNo;

    /**
     * 规格
     */
    // @NotBlank(message = "规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 装箱率
     */
    // @NotNull(message = "装箱率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Amountps;

    /**
     * 采购单位
     */
    // @NotBlank(message = "采购单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UOM;

    /**
     * 包装单位
     */
    // @NotBlank(message = "包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UOM1;

    /**
     * 含税成本价
     */
    // @NotNull(message = "含税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitCost;

    /**
     * 无税成本价
     */
    // @NotNull(message = "无税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitCostNT;

    /**
     * 应入件数
     */
    // @NotNull(message = "应入件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal InQnttyItem;

    /**
     * 应入数量
     */
    // @NotNull(message = "应入数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal InQnttypiece;

    /**
     * 应入含税金额
     */
    // @NotNull(message = "应入含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntrmbIn;

    /**
     * 应入无税金额
     */
    // @NotNull(message = "应入无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntrmbntIn;

    /**
     * 实入件数
     */
    // @NotNull(message = "实入件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal RecQnttyItem;

    /**
     * 实入数量
     */
    // @NotNull(message = "实入数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal RecQnttyPiece;

    /**
     * 实入含税金额
     */
    // @NotNull(message = "实入含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Amountrmb;

    /**
     * 实入无税金额
     */
    // @NotNull(message = "实入无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Amountrmbnt;

    /**
     * 应出件数
     */
    // @NotNull(message = "应出件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal OutQnttyItem1;

    /**
     * 应出数量
     */
    // @NotNull(message = "应出数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal OutQnttyPiece1;

    /**
     * 实出件数
     */
    // @NotNull(message = "实出件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal OutFQnttyItem1;

    /**
     * 实出数量
     */
    // @NotNull(message = "实出数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal OutFQnttyPiece1;

    /**
     * 含税金额
     */
    // @NotNull(message = "含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntRMB1;

    /**
     * 无税金额
     */
    // @NotNull(message = "无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntRMBNT1;

    /**
     * 体积
     */
    // @NotNull(message = "体积不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Volume;

    /**
     * 毛重
     */
    // @NotNull(message = "毛重不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal GrossWeight;

    /**
     * 仓库编码
     */
    // @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareLocNo;

    /**
     * 备注
     */
    // @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 增值税退税率
     */
    // @NotNull(message = "增值税退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DTRA;

    /**
     * 消费税退税率
     */
    // @NotNull(message = "消费税退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal DTRC;

    /**
     * 外币单价
     */
    // @NotNull(message = "外币单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal UnitCostF1;

    /**
     * 外币金额
     */
    // @NotNull(message = "外币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmountFIn1;

    /**
     * 预留
     */
    // @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Taxamount;

    /**
     * 入库单供货商编码/出库单客户编码
     */
    // @NotBlank(message = "入库单供货商编码/出库单客户编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorNo;

    /**
     * 入库单供货商名称/出库单客户名称
     */
    // @NotBlank(message = "入库单供货商名称/出库单客户名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameC;

    /**
     * 增值税
     */
    // @NotNull(message = "增值税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ATRAmount;

    /**
     * 消费税
     */
    // @NotNull(message = "消费税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TRCAmount;

    /**
     * 关税
     */
    // @NotNull(message = "关税不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TRCSAmount;

    /**
     * 含税金额
     */
    // @NotNull(message = "含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntrmb;

    /**
     * 无税金额
     */
    // @NotNull(message = "无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amntrmbnt;

    /**
     * 仓库名称
     */
    // @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareloc;

    /**
     * 入库单warehsmid
     */
    // @NotNull(message = "入库单warehsmid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalid;

    /**
     * 销售金额
     */
    // @NotNull(message = "销售金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal transferamountout;

    /**
     * 采购合同类型（PM02：内采；SM17：进口）
     */
    // @NotBlank(message = "采购合同类型（PM02：内采；SM17：进口）不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 进口定单ID（hhyw_impcontracts.impordersid)
     */
    // @NotNull(message = "进口定单ID（hhyw_impcontracts.impordersid)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    // @NotBlank(message = "内采合同/进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 进口发票ID
     */
    // @NotNull(message = "进口发票ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticsid;

    /**
     * 进口发票号
     */
    // @NotBlank(message = "进口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 采购商品识别码
     */
    // @NotNull(message = "采购商品识别码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    /**
     * 进口发票商品ID
     */
    // @NotNull(message = "进口发票商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticmid;

    /**
     * 制单人ID
     */
    // @NotNull(message = "制单人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 单据类型编码
     */
    // @NotBlank(message = "单据类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehscode;

    /**
     * 单位转换比
     */
    // @NotNull(message = "单位转换比不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal uomrate;

    /**
     * 验收标识 1 已验收 0 未验收
     */
    // @NotNull(message = "验收标识 1 已验收 0 未验收不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ysFlag;

    /**
     * 商品英文名称
     */
    // @NotBlank(message = "商品英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 关税税率
     */
    // @NotNull(message = "关税税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcst;

    /**
     * 消费税征税率
     */
    // @NotNull(message = "消费税征税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trc;

    /**
     * 增值税率
     */
    // @NotNull(message = "增值税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 其它税率
     */
    // @NotNull(message = "其它税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal othertaxrate;

    /**
     * 其它税额
     */
    // @NotNull(message = "其它税额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal othertaxamount;

    /**
     * 完税金额
     */
    // @NotNull(message = "完税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal paytaxamount;

    /**
     * 开票标识
     */
    // @NotNull(message = "开票标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kpFlag;

    /**
     * 验收日期
     */
    // @NotNull(message = "验收日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ysDate;

    /**
     * 出库对应销售含税单价
     */
    // @NotNull(message = "出库对应销售含税单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal hsdj;

    /**
     * 出库对应销售无税单价
     */
    // @NotNull(message = "出库对应销售无税单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhsdj;

    /**
     * 出入库单据号
     */
    // @NotNull(message = "出入库单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsno;

    /**
     * 销售合同号(ie_inlandsales.isno)
     */
    // @NotBlank(message = "销售合同号(ie_inlandsales.isno)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isno;

    /**
     * 销售配货商品ID(ie_inlandsalem.ispdtid)
     */
    // @NotNull(message = "销售配货商品ID(ie_inlandsalem.ispdtid)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ismid;

    /**
     * 入库对应warehsid,出库对应入库单warehsid
     */
    // @NotNull(message = "入库对应warehsid,出库对应入库单warehsid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalsid;

    /**
     * 默认0
     */
    // @NotNull(message = "默认0不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sotype;

    /**
     * 公司简称
     */
    // @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 部门
     */
    // @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 采购币别
     */
    // @NotBlank(message = "采购币别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 采购原币金额
     */
    // @NotNull(message = "采购原币金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal wsAmount;

    /**
     * 扩展
     */
    // @NotNull(message = "扩展不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 销售合同商品ID(ie_inlandsalem1.ismid)
     */
    // @NotNull(message = "销售合同商品ID(ie_inlandsalem1.ismid)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ismid1;

    /**
     * 贸易方式
     */
    // @NotBlank(message = "贸易方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradetype;

    /**
     * 原产地
     */
    // @NotBlank(message = "原产地不能为空", groups = { AddGroup.class, EditGroup.class })
    private String originalcountry;

    /**
     * 生产厂家
     */
    // @NotBlank(message = "生产厂家不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pmanufactory;

    /**
     * 提单号
     */
    // @NotBlank(message = "提单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String packageno;

    /**
     * 款号
     */
    // @NotBlank(message = "款号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ticketno;

    /**
     * 来源单据类型编码
     */
    // @NotBlank(message = "来源单据类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjectno;

    /**
     * 来源单据ID
     */
    // @NotNull(message = "来源单据ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sourceObjid;

    /**
     * 来源单据编码
     */
    // @NotBlank(message = "来源单据编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjno;

    /**
     * 来源单据明细ID
     */
    // @NotNull(message = "来源单据明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sourceObjmid;

    /**
     * 默认系统日期
     */
    // @NotNull(message = "默认系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



    private Long spkid;



}
