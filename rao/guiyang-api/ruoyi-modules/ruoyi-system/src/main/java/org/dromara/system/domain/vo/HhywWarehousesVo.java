package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywWarehouses;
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
 * 仓库业务主视图对象 hhyw_warehouses
 *
 * @author Xsx
 * @date 2025-09-03
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywWarehouses.class)
public class HhywWarehousesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
    @ExcelProperty(value = "记录ID")
    @JsonProperty("WareHsId")
    private Long WareHsId;

    /**
     * 关联的单据ID
     */
    @ExcelProperty(value = "关联的单据ID")
    @JsonProperty("WareHsId1")
    private Long WareHsId1;

    /**
     * 单据字
     */
    @ExcelProperty(value = "单据字")
    @JsonProperty("WareHsW")
    private String WareHsW;

    /**
     * 单据号
     */
    @ExcelProperty(value = "单据号")
    @JsonProperty("WareHsNo")
    private Long WareHsNo;

    /**
     * 单据分类
     */
    @ExcelProperty(value = "单据分类")
    @JsonProperty("WareHsType")
    private Long WareHsType;

    /**
     * 单据类型编码
     */
    @ExcelProperty(value = "单据类型编码")
    @JsonProperty("WareHscode")
    private String WareHscode;

    /**
     * 单据类型名称
     */
    @ExcelProperty(value = "单据类型名称")
    @JsonProperty("WareHsClss")
    private String WareHsClss;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("WareDate")
    private Date WareDate;

    /**
     * 通知到货日期
     */
    @ExcelProperty(value = "通知到货日期")
    @JsonProperty("GetDate")
    private Date GetDate;

    /**
     * 验收日期
     */
    @ExcelProperty(value = "验收日期")
    @JsonProperty("RecieveDate")
    private Date RecieveDate;

    /**
     * 仓库编码
     */
    @ExcelProperty(value = "仓库编码")
    @JsonProperty("WareLocNo")
    private String WareLocNo;

    /**
     * 仓库名称
     */
    @ExcelProperty(value = "仓库名称")
    @JsonProperty("WareLoc")
    private String WareLoc;

    /**
     * 关联单据号
     */
    @ExcelProperty(value = "关联单据号")
    @JsonProperty("WareHsNo1")
    private Long WareHsNo1;

    /**
     * 运费支付
     */
    @ExcelProperty(value = "运费支付")
    @JsonProperty("RcvPrt")
    private String RcvPrt;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 内采合同号/进口发票号
     */
    @ExcelProperty(value = "内采合同号/进口发票号")
    @JsonProperty("PurchaseNo")
    private String PurchaseNo;

    /**
     * 供货商编码
     */
    @ExcelProperty(value = "供货商编码")
    @JsonProperty("VendorNo")
    private String VendorNo;

    /**
     * 供货商名称
     */
    @ExcelProperty(value = "供货商名称")
    @JsonProperty("VendorName")
    private String VendorName;

    /**
     * 客户编码
     */
    @ExcelProperty(value = "客户编码")
    @JsonProperty("CustNo")
    private String CustNo;

    /**
     * 客户名称
     */
    @ExcelProperty(value = "客户名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 币别
     */
    @ExcelProperty(value = "币别")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     * 折CNY汇率
     */
    @ExcelProperty(value = "折CNY汇率")
    @JsonProperty("ExchangRt")
    private BigDecimal ExchangRt;

    /**
     * 运费
     */
    @ExcelProperty(value = "运费")
    @JsonProperty("TransFee")
    private BigDecimal TransFee;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditStatus")
    private String auditStatus;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 审批人
     */
    @ExcelProperty(value = "审批人")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 验收人
     */
    @ExcelProperty(value = "验收人ID")
    @JsonProperty("Custodian")
    private Long Custodian;


    /**
     * 验收人
     */
    @ExcelProperty(value = "验收人")
    @JsonProperty("custodianName")
    private String custodianName;



    /**
     * 合作方ID
     */
    @ExcelProperty(value = "合作方ID")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 出/入库含税金额
     */
    @ExcelProperty(value = "出/入库含税金额")
    @JsonProperty("AmntRmb")
    private BigDecimal AmntRmb;

    /**
     * 出/入库无税金额
     */
    @ExcelProperty(value = "出/入库无税金额")
    @JsonProperty("AmntRmbNT")
    private BigDecimal AmntRmbNT;

    /**
     * 进口到单ID
     */
    @ExcelProperty(value = "进口到单ID")
    @JsonProperty("ExpNoticsId")
    private Long ExpNoticsId;

    /**
     * 销售合同号/进口发票号
     */
    @ExcelProperty(value = "销售合同号/进口发票号")
    @JsonProperty("ExpNoticNo")
    private String ExpNoticNo;

    /**
     * 应收/应付金额
     */
    @ExcelProperty(value = "应收/应付金额")
    @JsonProperty("RPAmount")
    private BigDecimal RPAmount;

    /**
     * 应收/应付日期
     */
    @ExcelProperty(value = "应收/应付日期")
    @JsonProperty("RPDate")
    private Date RPDate;

    /**
     * 供货/客户合同号
     */
    @ExcelProperty(value = "供货/客户合同号")
    @JsonProperty("RefNo")
    private String RefNo;

    /**
     * 发货日期
     */
    @ExcelProperty(value = "发货日期")
    @JsonProperty("RRDate")
    private Date RRDate;

    /**
     * 提货方式
     */
    @ExcelProperty(value = "提货方式")
    @JsonProperty("OutType")
    private String OutType;

    /**
     * 仓库名称(打印)
     */
    @ExcelProperty(value = "仓库名称(打印)")
    @JsonProperty("WareLoc1")
    private String WareLoc1;

    /**
     * 客户名称(打印)
     */
    @ExcelProperty(value = "客户名称(打印)")
    @JsonProperty("CustName1")
    private String CustName1;

    /**
     * 出仓费用
     */
    @ExcelProperty(value = "出仓费用")
    @JsonProperty("feepayer")
    private String feepayer;

    /**
     * 有效日期
     */
    @ExcelProperty(value = "有效日期")
    @JsonProperty("validate")
    private Date validate;

    /**
     * 验收标志
     */
    @ExcelProperty(value = "验收标志 ")
    @JsonProperty("ys_flag")
    private Long ysFlag;

    /**
     * 开票标志
     */
    @ExcelProperty(value = "开票标志")
    @JsonProperty("kp_flag")
    private Long kpFlag;

    /**
     * 开票金额
     */
    @ExcelProperty(value = "开票金额")
    @JsonProperty("kp_amount")
    private BigDecimal kpAmount;

    /**
     * 放货标志
     */
    @ExcelProperty(value = "放货标志")
    @JsonProperty("fh_flag")
    private Long fhFlag;

    /**
     * 放货日期
     */
    @ExcelProperty(value = "放货日期")
    @JsonProperty("fh_date")
    private Date fhDate;

    /**
     * 运输公司编码
     */
    @ExcelProperty(value = "运输公司编码")
    @JsonProperty("transcono")
    private String transcono;

    /**
     * 运输公司名称
     */
    @ExcelProperty(value = "运输公司名称")
    @JsonProperty("transco")
    private String transco;

    /**
     * 应入库/应出库数量
     */
    @ExcelProperty(value = "应入库/应出库数量")
    @JsonProperty("inqnttypiece")
    private BigDecimal inqnttypiece;

    /**
     * 实入库/实出库数量
     */
    @ExcelProperty(value = "实入库/实出库数量")
    @JsonProperty("recqnttypiece")
    private BigDecimal recqnttypiece;

    /**
     * 入库日期
     */
    @ExcelProperty(value = "入库日期")
    @JsonProperty("indate")
    private Date indate;

    /**
     * 出库日期
     */
    @ExcelProperty(value = "出库日期")
    @JsonProperty("outdate")
    private Date outdate;

    /**
     * 仓储费
     */
    @ExcelProperty(value = "仓储费")
    @JsonProperty("storecharge")
    private BigDecimal storecharge;

    /**
     * 运杂费
     */
    @ExcelProperty(value = "运杂费")
    @JsonProperty("Incidental")
    private BigDecimal Incidental;

    /**
     * 附加费
     */
    @ExcelProperty(value = "附加费")
    @JsonProperty("extracharge")
    private BigDecimal extracharge;

    /**
     * 运杂费合计
     */
    @ExcelProperty(value = "运杂费合计")
    @JsonProperty("Incidentalamt")
    private BigDecimal Incidentalamt;

    /**
     * 无明确备注说明
     */
    @ExcelProperty(value = "无明确备注说明")
    @JsonProperty("sotype")
    private Long sotype;

    /**
     * 打印标志
     */
    @ExcelProperty(value = "打印标志")
    @JsonProperty("printflag")
    private Long printflag;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 运输说明
     */
    @ExcelProperty(value = "运输说明")
    @JsonProperty("shipmemo")
    private String shipmemo;

    /**
     * 全部入库标记
     */
    @ExcelProperty(value = "全部入库标记")
    @JsonProperty("rk_flag")
    private Long rkFlag;

    /**
     * 核算本位币
     */
    @ExcelProperty(value = "核算本位币")
    @JsonProperty("currencycode1")
    private String currencycode1;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式")
    @JsonProperty("objectno")
    private String objectno;

    /**
     * 有仓单标志
     */
    @ExcelProperty(value = "有仓单标志")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("flag2")
    private Long flag2;

    /**
     * 扩展
     */
    @ExcelProperty(value = "扩展")
    @JsonProperty("flag3")
    private Long flag3;

    /**
     * 出库类型
     */
    @ExcelProperty(value = "出库类型")
    @JsonProperty("fhtype")
    private String fhtype;

    /**
     * 合同类型
     */
    @ExcelProperty(value = "合同类型")
    @JsonProperty("objectno3")
    private String objectno3;

    /**
     * 提单号
     */
    @ExcelProperty(value = "提单号")
    @JsonProperty("refno1")
    private String refno1;

    /**
     * 进仓单号
     */
    @ExcelProperty(value = "进仓单号")
    @JsonProperty("ware_entryno")
    private String wareEntryno;

    /**
     * 默认系统日期
     */
    @ExcelProperty(value = "默认系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    /**
     * 业务员姓名
     */
//    @ExcelProperty(value = "合作方名称")
    @JsonProperty("employeename")
    private String employeename;

    /**
     * 合作方编码
     */
//    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeno")
    private String employeeno;

    /**
     * 客户级别
     */
//    @ExcelProperty(value = "客户级别")
    @JsonProperty("emp_level")
    private String emp_level;

    /**
     * 客户级别
     */
    @JsonProperty("empLevel")
    private String empLevel;

    /**
     * 部门名称
     */
//    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptname")
    private String deptname;

    /**
     * 业务员名称
     */
//    @ExcelProperty(value = "业务员名称")
    @JsonProperty("salepersonname")
    private String salepersonname;

    /**
     * 当前系统操作员
     */
//    @ExcelProperty(value = "当前系统操作员")
    @JsonProperty("empname")
    private String empname;

    /**
     * 可出库数量（结余数量 - 出库未验收数量）
     */
    @JsonProperty("availableOutboundQty")
    private BigDecimal availableOutboundQty;

    /**
     * 进口订单合同金额
     */

    @JsonProperty("totalprice")
    private BigDecimal totalprice;

    /**
     * 入库单页面展示商品明细总数量
     */
    @JsonProperty("RecQnttyPiece")
    private BigDecimal RecQnttyPiece;


    @JsonProperty("OutFQnttyPiece1")
    private BigDecimal OutFQnttyPiece1;


}
