package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywCheckoutDetail;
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
 * 出库单辅助业务对象 hhyw_checkout_detail
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@AutoMapper(target = HhywCheckoutDetail.class, reverseConvertGenerate = false)
public class HhywCheckoutDetailBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    // @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long pkid;

    /**
     * 库存warehsid
     */
    // @NotNull(message = "库存warehsid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsidI;

    /**
     * 库存warehsmid
     */
    // @NotNull(message = "库存warehsmid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsmidI;

    /**
     * 库存warehsno
     */
    // @NotNull(message = "库存warehsno不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsnoI;

    /**
     * 出库单warehsid
     */
    // @NotNull(message = "出库单warehsid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsidO;

    /**
     * 出库单warehsmid
     */
    // @NotNull(message = "出库单warehsmid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsmidO;

    /**
     * 出库单warehsno
     */
    // @NotNull(message = "出库单warehsno不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long warehsnoO;

    /**
     * 出库单类型
     */
    // @NotBlank(message = "出库单类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehscode;

    /**
     * 出库标记
     */
    // @NotNull(message = "出库标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ckFlag;

    /**
     * 验收标志 1 是 0 否
     */
    // @NotNull(message = "验收标志 1 是 0 否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ysFlag;

    /**
     * 验收日期
     */
    // @NotNull(message = "验收日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ysDate;

    /**
     * 放货标识 1 是 0 否
     */
    // @NotNull(message = "放货标识 1 是 0 否不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fhFlag;

    /**
     * 放货日期
     */
    // @NotNull(message = "放货日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date fhDate;

    /**
     * 单据类型编码
     */
    // @NotBlank(message = "单据类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 采购商品识别码
     */
    // @NotNull(message = "采购商品识别码不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ordermid;

    /**
     * 进口定单ID
     */
    // @NotNull(message = "进口定单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impordersid;

    /**
     * 内采合同/进口定单号
     */
    // @NotBlank(message = "内采合同/进口定单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String orderno;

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
     * 进口商品明细ID
     */
    // @NotNull(message = "进口商品明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long impnoticmid;

    /**
     * 销售合同号
     */
    // @NotBlank(message = "销售合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isno;

    /**
     * 销售合同明细ID
     */
    // @NotNull(message = "销售合同明细ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ismid;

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
     * 商品中文名称
     */
    // @NotBlank(message = "商品中文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamec;

    /**
     * 商品英文名称
     */
    // @NotBlank(message = "商品英文名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtnamee;

    /**
     * 规格
     */
    // @NotBlank(message = "规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 批次号
     */
    // @NotBlank(message = "批次号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String lotno;

    /**
     * 单位
     */
    // @NotBlank(message = "单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom;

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
     * 无税成本价
     */
    // @NotNull(message = "无税成本价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhscbj;

    /**
     * 含税销售单价
     */
    // @NotNull(message = "含税销售单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal hsdj;

    /**
     * 无税销售单价
     */
    // @NotNull(message = "无税销售单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhsdj;

    /**
     * 增值税率
     */
    // @NotNull(message = "增值税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 装箱率
     */
    // @NotNull(message = "装箱率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amountps;

    /**
     * 应出库数量
     */
    // @NotNull(message = "应出库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal yckSl;

    /**
     * 应出库件数
     */
    // @NotNull(message = "应出库件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal yckJs;

    /**
     * 实出库数量
     */
    // @NotNull(message = "实出库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sckSl;

    /**
     * 实出库件数
     */
    // @NotNull(message = "实出库件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sckJs;

    /**
     * 仓库编码
     */
    // @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warelocno;

    /**
     * 仓库名称
     */
    // @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareloc;

    /**
     * 客户编码
     */
    // @NotBlank(message = "客户编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custno;

    /**
     * 客户名称
     */
    // @NotBlank(message = "客户名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custname;

    /**
     * 开票标识 1 开票 0 未开票
     */
    // @NotNull(message = "开票标识 1 开票 0 未开票不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kpFlag;

    /**
     * 开票数量
     */
    // @NotNull(message = "开票数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpSl;

    /**
     * 开票冲红数量
     */
    // @NotNull(message = "开票冲红数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpchSl;

    /**
     * 制单人ID
     */
    // @NotNull(message = "制单人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 部门ID
     */
    // @NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long deptid;

    /**
     * 原始的入库单warehsid
     */
    // @NotNull(message = "原始的入库单warehsid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalid;

    /**
     * 原始的入库单warehsmid
     */
    // @NotNull(message = "原始的入库单warehsmid不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long originalsid;

    /**
     * 公司简称
     */
    // @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 入库单据的warehscode
     */
    // @NotBlank(message = "入库单据的warehscode不能为空", groups = { AddGroup.class, EditGroup.class })
    private String warehscode1;

    /**
     * 贸易方式
     */
    // @NotBlank(message = "贸易方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String tradetype;

    /**
     * 币别
     */
    // @NotBlank(message = "币别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 销售金额
     */
    // @NotNull(message = "销售金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amount;

    /**
     * 开票金额
     */
    // @NotNull(message = "开票金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpamount;

    /**
     * 出口开票数量
     */
    // @NotNull(message = "出口开票数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckkpSl;

    /**
     * 出口开票金额
     */
    // @NotNull(message = "出口开票金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ckkpAmount;

    /**
     * 出口开票日期
     */
    // @NotNull(message = "出口开票日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ckdate;

    /**
     * 原始单据类型编码
     */
    // @NotBlank(message = "原始单据类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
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
     * 默认系统日期
     */
    // @NotNull(message = "默认系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;


}

