package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywWarehouses;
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
 * 仓库业务主业务对象 hhyw_warehouses
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@AutoMapper(target = HhywWarehouses.class, reverseConvertGenerate = false)
public class HhywWarehousesBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
//    @NotNull(message = "记录ID不能为空", groups = { EditGroup.class })
    private Long WareHsId;

    /**
     * 关联的单据ID
     */
//    @NotNull(message = "关联的单据ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsId1;

    /**
     * 单据字
     */
//    @NotBlank(message = "单据字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareHsW;

    /**
     * 单据号
     */
//    @NotNull(message = "单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsNo;

    /**
     * 单据分类
     */
//    @NotNull(message = "单据分类不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsType;

    /**
     * 单据类型编码
     */
//    @NotBlank(message = "单据类型编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareHscode;

    /**
     * 单据类型名称
     */
    @NotBlank(message = "单据类型名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareHsClss;

    /**
     * 制单日期
     */
//    @NotNull(message = "制单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date WareDate;

    /**
     * 通知到货日期
     */
    @NotNull(message = "通知到货日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date GetDate;

    /**
     * 验收日期
     */
//    @NotNull(message = "验收日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RecieveDate;

    /**
     * 仓库编码
     */
//    @NotBlank(message = "仓库编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareLocNo;

    /**
     * 仓库名称
     */
    @NotBlank(message = "仓库名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareLoc;

    /**
     * 关联单据号
     */
    @NotNull(message = "关联单据号不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long WareHsNo1;

    /**
     * 运费支付
     */
//    @NotBlank(message = "运费支付不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RcvPrt;

    /**
     * 备注
     */
//    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 内采合同号/进口发票号
     */
    @NotBlank(message = "内采合同号/进口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PurchaseNo;

    /**
     * 供货商编码
     */
//    @NotBlank(message = "供货商编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorNo;

    /**
     * 供货商名称
     */
//    @NotBlank(message = "供货商名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorName;

    /**
     * 客户编码
     */
//    @NotBlank(message = "客户编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CustNo;

    /**
     * 客户名称
     */
//    @NotBlank(message = "客户名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String custname;

    /**
     * 币别
     */
//    @NotBlank(message = "币别不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     * 折CNY汇率
     */
//    @NotNull(message = "折CNY汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchangRt;

    /**
     * 运费
     */
//    @NotNull(message = "运费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TransFee;

    /**
     * 审批状态
     */
//    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditStatus;

    /**
     * 审批日期
     */
//    @NotNull(message = "审批日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 审批人
     */
//    @NotNull(message = "审批人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 验收人
     */
//    @NotNull(message = "验收人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Custodian;

    /**
     * 合作方ID
     */
//    @NotNull(message = "合作方ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * 部门ID
     */
//    @NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * 业务员
     */
//    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 出/入库含税金额
     */
//    @NotNull(message = "出/入库含税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntRmb;

    /**
     * 出/入库无税金额
     */
//    @NotNull(message = "出/入库无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmntRmbNT;

    /**
     * 进口到单ID
     */
//    @NotNull(message = "进口到单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ExpNoticsId;

    /**
     * 销售合同号/进口发票号
     */
//    @NotBlank(message = "销售合同号/进口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ExpNoticNo;

    /**
     * 应收/应付金额
     */
//    @NotNull(message = "应收/应付金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal RPAmount;

    /**
     * 应收/应付日期
     */
//    @NotNull(message = "应收/应付日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RPDate;

    /**
     * 供货/客户合同号
     */
//    @NotBlank(message = "供货/客户合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNo;

    /**
     * 发货日期
     */
//    @NotNull(message = "发货日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RRDate;

    /**
     * 提货方式
     */
//    @NotBlank(message = "提货方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OutType;

    /**
     * 仓库名称(打印)
     */
//    @NotBlank(message = "仓库名称(打印)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String WareLoc1;

    /**
     * 客户名称(打印)
     */
//    @NotBlank(message = "客户名称(打印)不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CustName1;

    /**
     * 出仓费用
     */
//    @NotBlank(message = "出仓费用不能为空", groups = { AddGroup.class, EditGroup.class })
    private String feepayer;

    /**
     * 有效日期
     */
//    @NotNull(message = "有效日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date validate;

    /**
     * 验收标志
     */
//    @NotNull(message = "验收标志 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ysFlag;

    /**
     * 开票标志
     */
//    @NotNull(message = "开票标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kpFlag;

    /**
     * 开票金额
     */
//    @NotNull(message = "开票金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kpAmount;

    /**
     * 放货标志
     */
//    @NotNull(message = "放货标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long fhFlag;

    /**
     * 放货日期
     */
//    @NotNull(message = "放货日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date fhDate;

    /**
     * 运输公司编码
     */
//    @NotBlank(message = "运输公司编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transcono;

    /**
     * 运输公司名称
     */
//    @NotBlank(message = "运输公司名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String transco;

    /**
     * 应入库/应出库数量
     */
//    @NotNull(message = "应入库/应出库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal inqnttypiece;

    /**
     * 实入库/实出库数量
     */
//    @NotNull(message = "实入库/实出库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal recqnttypiece;

    /**
     * 入库日期
     */
//    @NotNull(message = "入库日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date indate;

    /**
     * 出库日期
     */
//    @NotNull(message = "出库日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date outdate;

    /**
     * 仓储费
     */
//    @NotNull(message = "仓储费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal storecharge;

    /**
     * 运杂费
     */
//    @NotNull(message = "运杂费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Incidental;

    /**
     * 附加费
     */
//    @NotNull(message = "附加费不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal extracharge;

    /**
     * 运杂费合计
     */
//    @NotNull(message = "运杂费合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal Incidentalamt;

    /**
     * 无明确备注说明
     */
//    @NotNull(message = "无明确备注说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long sotype;

    /**
     * 打印标志
     */
//    @NotNull(message = "打印标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long printflag;

    /**
     * 公司简称
     */
//    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 制单人
     */
//    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empid;

    /**
     * 运输说明
     */
//    @NotBlank(message = "运输说明不能为空", groups = { AddGroup.class, EditGroup.class })
    private String shipmemo;

    /**
     * 全部入库标记
     */
//    @NotNull(message = "全部入库标记不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    /**
     * 核算本位币
     */
//    @NotBlank(message = "核算本位币不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode1;

    /**
     * 贸易方式
     */
//    @NotBlank(message = "贸易方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno;

    /**
     * 有仓单标志
     */
//    @NotNull(message = "有仓单标志不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展
     */
//    @NotNull(message = "扩展不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 扩展
     */
//    @NotNull(message = "扩展不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * 出库类型
     */
//    @NotBlank(message = "出库类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String fhtype;

    /**
     * 合同类型
     */
//    @NotBlank(message = "合同类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String objectno3;

    /**
     * 提单号
     */
//    @NotBlank(message = "提单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String refno1;

    /**
     * 进仓单号
     */
//    @NotBlank(message = "进仓单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String wareEntryno;

    /**
     * 默认系统日期
     */
//    @NotNull(message = "默认系统日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;


    private String tenantId;
}
