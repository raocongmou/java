package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywCheckinStock;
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
 * 入库单辅助业务对象 hhyw_checkin_stock
 *
 * @author Xsx
 * @date 2025-09-03
 */


@Data
@AutoMapper(target = HhywCheckinStock.class, reverseConvertGenerate = false)
public class HhywCheckinStockBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    // @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 入库单ID
     */
    // @NotNull(message = "入库单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsid;

    /**
     * 入库单明细ID
     */
    // @NotNull(message = "入库单明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsmid;

    /**
     * 入库单号
     */
    // @NotNull(message = "入库单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsno;

    /**
     * 入库单类型
     */
    // @NotBlank(message = "入库单类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehscode;

    /**
     * 仓库编码
     */
    // @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warelocno;

    /**
     * 商品ID
     */
    // @NotNull(message = "商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pdtid;

    /**
     * 商品编码
     */
    // @NotBlank(message = "商品编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtno1;

    /**
     * 批次号
     */
    // @NotBlank(message = "批次号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lotno;

    /**
     * 入库标识
     */
    // @NotNull(message = "入库标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    /**
     * 验收标识
     */
    // @NotNull(message = "验收标识不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ysFlag;

    /**
     * 验收日期
     */
    // @NotNull(message = "验收日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ysDate;

    /**
     * 采购合同类型
     */
    // @NotBlank(message = "采购合同类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 采购商品识别码
     */
    // @NotNull(message = "采购商品识别码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    /**
     * 内采合同/进口定单号(hhyw_purchaseorders.pono / hhyw_impcontracts.orderno)
     */
    // @NotBlank(message = "内采合同/进口定单号(hhyw_purchaseorders.pono / hhyw_impcontracts.orderno)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

    /**
     * 进口定单ID
     */
    // @NotNull(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impordersid;

    /**
     * 进口发票号
     */
    // @NotBlank(message = "进口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String invoiceno;

    /**
     * 进口发票ID
     */
    // @NotNull(message = "进口发票ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticsid;

    /**
     * 进口商品ID
     */
    // @NotNull(message = "进口商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticmid;

    /**
     * 部门id
     */
    // @NotNull(message = "部门id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 制单人id
     */
    // @NotNull(message = "制单人id不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 单位转换比
     */
    // @NotNull(message = "单位转换比不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal uomrate;

    /**
     * 含税成本价
     */
    // @NotNull(message = "含税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal cbj;

    /**
     * 不含税成本价
     */
    // @NotNull(message = "不含税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhscbj;

    /**
     * 采购单位
     */
    // @NotBlank(message = "采购单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom;

    /**
     * 装箱率
     */
    // @NotNull(message = "装箱率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amountps;

    /**
     * 应入库数量
     */
    // @NotNull(message = "应入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal yrkSl;

    /**
     * 应入库件数
     */
    // @NotNull(message = "应入库件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal yrkJs;

    /**
     * 实入库数量
     */
    // @NotNull(message = "实入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal srkSl;

    /**
     * 实入库件数
     */
    // @NotNull(message = "实入库件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal srkJs;

    /**
     * 外币金额	(amountfin1)
     */
    // @NotNull(message = "外币金额	(amountfin1)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal pkSl;

    /**
     * 含税金额(RMB)
     */
    // @NotNull(message = "含税金额(RMB)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal pkJs;

    /**
     * 不含税金额(RMB)
     */
    // @NotNull(message = "不含税金额(RMB)不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal pkSl1;

    /**
     * 增值税（atramount）
     */
    // @NotNull(message = "增值税（atramount）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal pkJs1;

    /**
     * 出库验收数量
     */
    // @NotNull(message = "出库验收数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckysSl;

    /**
     * 出库验收件数
     */
    // @NotNull(message = "出库验收件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckysJs;

    /**
     * 出库验收未确认数量
     */
    // @NotNull(message = "出库验收未确认数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckysSl1;

    /**
     * 出库验收未确认件数
     */
    // @NotNull(message = "出库验收未确认件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckysJs1;

    /**
     * 结余数量
     */
    // @NotNull(message = "结余数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jySl;

    /**
     * 结余件数
     */
    // @NotNull(message = "结余件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal jyJs;

    /**
     * 预定数量
     */
    // @NotNull(message = "预定数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydSl;

    /**
     * 预定件数
     */
    // @NotNull(message = "预定件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydJs;

    /**
     * 预定未确认数量
     */
    // @NotNull(message = "预定未确认数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydSl1;

    /**
     * 预定未确认件数
     */
    // @NotNull(message = "预定未确认件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydJs1;

    /**
     * 可预定数量
     */
    // @NotNull(message = "可预定数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kydSl;

    /**
     * 可预定件数
     */
    // @NotNull(message = "可预定件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kydJs;

    /**
     * 仓库名称
     */
    // @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareloc;

    /**
     * 原始入库单ID
     */
    // @NotNull(message = "原始入库单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalsid;

    /**
     * 原始入库单明细ID
     */
    // @NotNull(message = "原始入库单明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalid;

    /**
     * 公司简称
     */
    // @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 入库币别
     */
    // @NotBlank(message = "入库币别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 核算本位币
     */
    // @NotBlank(message = "核算本位币不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode1;

    /**
     * 汇率
     */
    // @NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal exchrate;

    /**
     * 开票数量
     */
    // @NotNull(message = "开票数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpSl;

    /**
     * 开票金额
     */
    // @NotNull(message = "开票金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpAmount;

    /**
     * 费用金额
     */
    // @NotNull(message = "费用金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal fee;

    /**
     * 贸易方式
     */
    // @NotBlank(message = "贸易方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradetype;

    /**
     * 预留
     */
    // @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 开票核销标记（0：未开票核销；1：部分开票核销；2：全部开票核销）
     */
    // @NotNull(message = "开票核销标记（0：未开票核销；1：部分开票核销；2：全部开票核销）不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag6;

    /**
     * 最后一次操作时间(用户获取期初库存比较)
     */
    // @NotNull(message = "最后一次操作时间(用户获取期初库存比较)不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date finishdate;

    /**
     * 开票核销数量
     */
    // @NotNull(message = "开票核销数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kphxSl;

    /**
     * 开票核销含税金额
     */
    // @NotNull(message = "开票核销含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kphxAmount;

    /**
     * 开票核销无税金额
     */
    // @NotNull(message = "开票核销无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kphxAmountnt;

    /**
     * 开票核销税额
     */
    // @NotNull(message = "开票核销税额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kphxTaxamount;

    /**
     * 入库日期
     */
    // @NotNull(message = "入库日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date rkdate;

    /**
     * 销售开票数量
     */
    // @NotNull(message = "销售开票数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal xskpSl;

    /**
     * 销售开票含税金额
     */
    // @NotNull(message = "销售开票含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal xskpAmount;

    /**
     * 销售开票无税金额
     */
    // @NotNull(message = "销售开票无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal xskpAmountnt;

    /**
     * 原始单据类型
     */
    // @NotBlank(message = "原始单据类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjectno;

    /**
     * 原始单据ID
     */
    // @NotNull(message = "原始单据ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sourceObjid;

    /**
     * 原始单据编码
     */
    // @NotBlank(message = "原始单据编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String sourceObjno;

    /**
     * 原始单据明细ID
     */
    // @NotNull(message = "原始单据明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sourceObjmid;

    /**
     * 采购发票号
     */
    // @NotBlank(message = "采购发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String poinvno;

    /**
     * 默认系统日期
     */
    // @NotNull(message = "默认系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;


}
