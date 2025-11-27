package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpcontracts;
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
 * 进口订单主视图对象 hhyw_impcontracts
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpcontracts.class)
public class HhywImpcontractsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 定单号
     */
    @ExcelProperty(value = "定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 外商合同号
     */
    @ExcelProperty(value = "外商合同号")
    @JsonProperty("custrefno")
    private String custrefno;

    /**
     * 合作方编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     * 供货商编码
     */
    @ExcelProperty(value = "供货商编码")
    @JsonProperty("custno")
    private String custno;

    /**
     * 供货商名称
     */
    @ExcelProperty(value = "供货商名称")
    @JsonProperty("conamee")
    private String conamee;

    /**
     * 贸易国编码
     */
    @ExcelProperty(value = "贸易国编码")
    @JsonProperty("countrycode")
    private String countrycode;

    /**
     * 贸易国名称
     */
    @ExcelProperty(value = "贸易国名称")
    @JsonProperty("countryname")
    private String countryname;

    /**
     * 合作协议
     */
    @ExcelProperty(value = "合作协议")
    @JsonProperty("protocolno")
    private String protocolno;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("deptid")
    private Long deptid;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 合作方级别
     */
    @ExcelProperty(value = "合作方级别")
    @JsonProperty("partnerlevel")
    private String partnerlevel;

    /**
     * 签约日期
     */
    @ExcelProperty(value = "签约日期")
    @JsonProperty("signdate")
    private Date signdate;

    /**
     * 签约地点
     */
    @ExcelProperty(value = "签约地点")
    @JsonProperty("signsite")
    private String signsite;

    /**
     * 付款方式
     */
    @ExcelProperty(value = "付款方式")
    @JsonProperty("payterm")
    private String payterm;

    /**
     * 付款期限
     */
    @ExcelProperty(value = "付款期限")
    @JsonProperty("expectdays")
    private String expectdays;

    /**
     * 最晚开证/付款期
     */
    @ExcelProperty(value = "最晚开证/付款期")
    @JsonProperty("lcdate")
    private Date lcdate;

    /**
     * 最晚装船期
     */
    @ExcelProperty(value = "最晚装船期")
    @JsonProperty("lastshipdate")
    private Date lastshipdate;

    /**
     * 价格条款
     */
    @ExcelProperty(value = "价格条款")
    @JsonProperty("dlvterm")
    private String dlvterm;

    /**
     * 价格条款港口
     */
    @ExcelProperty(value = "价格条款港口")
    @JsonProperty("dlvport")
    private String dlvport;

    /**
     * 提货方式，收款放货、信用放货
     */
    @ExcelProperty(value = "提货方式，收款放货、信用放货")
    @JsonProperty("contracttype")
    private String contracttype;

    /**
     * 预计到单日期
     */
    @ExcelProperty(value = "预计到单日期")
    @JsonProperty("rcvorddate")
    private Date rcvorddate;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率（美元）
     */
    @ExcelProperty(value = "汇率", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "美=元")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 合同金额
     */
    @ExcelProperty(value = "合同金额")
    @JsonProperty("totalprice")
    private BigDecimal totalprice;

    /**
     * 美元金额，汇率（美元）*合同金额
     */
    @ExcelProperty(value = "美元金额，汇率", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "美=元")
    @JsonProperty("totalpricea")
    private BigDecimal totalpricea;

    /**
     * 合同数量
     */
    @ExcelProperty(value = "合同数量")
    @JsonProperty("totalquantity")
    private BigDecimal totalquantity;

    /**
     * 手续费方式
     */
    @ExcelProperty(value = "手续费方式")
    @JsonProperty("feetype")
    private Long feetype;

    /**
     * 手续费率%
     */
    @ExcelProperty(value = "手续费率%")
    @JsonProperty("feerate")
    private BigDecimal feerate;

    /**
     * 手续费金额
     */
    @ExcelProperty(value = "手续费金额")
    @JsonProperty("fee")
    private BigDecimal fee;

    /**
     * 保证金比例
     */
    @ExcelProperty(value = "保证金比例")
    @JsonProperty("bzrate")
    private BigDecimal bzrate;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("empid")
    private Long empid;

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期")
    @JsonProperty("orderdate")
    private Date orderdate;

    /**
     * 执行状态，U 正常 C 执行完毕 S 终止 新增默认C
     */
    @ExcelProperty(value = "执行状态，U 正常 C 执行完毕 S 终止 新增默认C")
    @JsonProperty("status")
    private String status;

    /**
     * 开证标记，0 为开证 1 已开证
     */
    @ExcelProperty(value = "开证标记，0 未开证 1 已开证")
    @JsonProperty("kzFlag")
    private Long kzFlag;

    /**
     * 到单标记，0 未到单 1 部分到单 2 全部到单
     */
    @ExcelProperty(value = "到单标记，0 未到单 1 部分到单 2 全部到单")
    @JsonProperty("ddFlag")
    private Long ddFlag;

    /**
     * 入库标记，0 未入库 1 部分入库 2 全部入库
     */
    @ExcelProperty(value = "入库标记，0 未入库 1 部分入库 2 全部入库")
    @JsonProperty("rkFlag")
    private Long rkFlag;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 订单ID
     */
//    @ExcelProperty(value = "订单ID")
    @JsonProperty("impordersid")
    private Long impordersid;

    /**
     * 审批人ID
     */
//    @ExcelProperty(value = "审批人ID")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 审批日期
     */
//    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 入库数量
     */
//    @ExcelProperty(value = "入库数量")
    @JsonProperty("rkquantity")
    private BigDecimal rkquantity;

    /**
     * 入库金额
     */
//    @ExcelProperty(value = "入库金额")
    @JsonProperty("rk_amount")
    private BigDecimal rkAmount;

    /**
     * 系统日期
     */
//    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;

    /**
     * 分批
     */
    @JsonProperty("partialshipment")
    private String partialshipment;

    /**
     * 转运
     */
    @JsonProperty("transhipment")
    private String transhipment;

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

    @JsonProperty("empOrderSid")
    private Long empOrderSid;


    private String tenantId;
}
