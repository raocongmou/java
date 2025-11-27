package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywEmpcontractsaccept;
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
 * 进口订单受理申请受理视图对象 hhyw_empcontractsaccept
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywEmpcontractsaccept.class)
public class HhywEmpcontractsacceptVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 流水号
     */
    @ExcelProperty(value = "流水号")
    @JsonProperty("serialNo")
    private String serialNo;

    /**
     * 合作方订单号
     */
    @ExcelProperty(value = "合作方订单号")
    @JsonProperty("empOrderNo")
    private String empOrderNo;

    /**
     * 外商合同号
     */
    @ExcelProperty(value = "外商合同号")
    @JsonProperty("custrefNo")
    private String custrefNo;

    /**
     * 合作方编码
     */
    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeId")
    private Long employeeId;

    /**
     * 供货商编码
     */
    @ExcelProperty(value = "供货商编码")
    @JsonProperty("custNo")
    private String custNo;

    /**
     * 供货商名称
     */
    @ExcelProperty(value = "供货商名称")
    @JsonProperty("coNamee")
    private String coNamee;

    /**
     * 贸易国编码
     */
    @ExcelProperty(value = "贸易国编码")
    @JsonProperty("countryCode")
    private String countryCode;

    /**
     * 贸易国名称
     */
    @ExcelProperty(value = "贸易国名称")
    @JsonProperty("countryName")
    private String countryName;

    /**
     * 合作协议号
     */
    @ExcelProperty(value = "合作协议号")
    @JsonProperty("protocolNo")
    private String protocolNo;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("deptId")
    private Long deptId;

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
    @JsonProperty("partnerLevel")
    private String partnerLevel;

    /**
     * 签约日期
     */
    @ExcelProperty(value = "签约日期")
    @JsonProperty("signDate")
    private Date signDate;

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
    @JsonProperty("payTerm")
    private String payTerm;

    /**
     * 付款期限
     */
    @ExcelProperty(value = "付款期限")
    @JsonProperty("expectDays")
    private String expectDays;

    /**
     * 最晚开证/付款期
     */
    @ExcelProperty(value = "最晚开证/付款期")
    @JsonProperty("lcDate")
    private Date lcDate;

    /**
     * 最晚装船期
     */
    @ExcelProperty(value = "最晚装船期")
    @JsonProperty("lastShipdate")
    private Date lastShipdate;

    /**
     * 价格条款
     */
    @ExcelProperty(value = "价格条款")
    @JsonProperty("dlvTerm")
    private String dlvTerm;

    /**
     * 价格条款港口
     */
    @ExcelProperty(value = "价格条款港口")
    @JsonProperty("dlvPort")
    private String dlvPort;

    /**
     * 提货方式（收款放货、信用放货）
     */
    @ExcelProperty(value = "提货方式")
   // @ExcelDictFormat(readConverterExp = "0=收款放货,1=信用放货")
    @JsonProperty("contractType")
    private String contractType;

    /**
     * 预计到单日期
     */
    @ExcelProperty(value = "预计到单日期")
    @JsonProperty("rcvordDate")
    private Date rcvordDate;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencyCode")
    private String currencyCode;

    /**
     * 汇率（美元）
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchRate")
    private BigDecimal exchRate;

    /**
     * 合同金额（原币）
     */
    @ExcelProperty(value = "合同金额")
    @JsonProperty("totalPrice")
    private BigDecimal totalPrice;

    /**
     * 美元金额 = 汇率 * 合同金额
     */
    @ExcelProperty(value = "美元金额 = 汇率 * 合同金额")
    @JsonProperty("totalPricea")
    private BigDecimal totalPricea;

    /**
     * 合同总数量
     */
    @ExcelProperty(value = "合同总数量")
    @JsonProperty("totalQuantity")
    private BigDecimal totalQuantity;

    /**
     * 手续费方式
     */
    @ExcelProperty(value = "手续费方式")
    @JsonProperty("feeType")
    private Long feeType;

    /**
     * 手续费率（%）
     */
    @ExcelProperty(value = "手续费率")
    @JsonProperty("feeRate")
    private BigDecimal feeRate;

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
    @JsonProperty("bzRate")
    private BigDecimal bzRate;

    /**
     * 业务员ID
     */
    @ExcelProperty(value = "业务员ID")
    @JsonProperty("saleperSon")
    private Long saleperSon;

    /**
     * 制单人ID
     */
    @ExcelProperty(value = "制单人ID")
    @JsonProperty("empId")
    private Long empId;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("orderDate")
    private Date orderDate;

    /**
     * 受理状态（U 正常，C 执行完毕，S 终止）
     */
    @ExcelProperty(value = "受理状态")
  // @ExcelDictFormat(readConverterExp = "U=正常,C=执行完毕,S=终止")
    @JsonProperty("status")
    private String status;

    /**
     * 开证标记（0 为开证，1 已开证）
     */
    @ExcelProperty(value = "开证标记")
   // @ExcelDictFormat(readConverterExp = "0=,为=开证，1,已=开证")
    @JsonProperty("kzFlag")
    private Long kzFlag;

    /**
     * 到单标记（0 未到单，1 部分到单，2 全部到单）
     */
    @ExcelProperty(value = "到单标记")
   // @ExcelDictFormat(readConverterExp = "0=,未=到单，1,部=分到单，2,全=部到单")
    @JsonProperty("ddFlag")
    private Long ddFlag;

    /**
     * 入库标记（0 未入库，1 部分入库，2 全部入库）
     */
    @ExcelProperty(value = "入库标记")
   // @ExcelDictFormat(readConverterExp = "0=,未=入库，1,部=分入库，2,全=部入库")
    @JsonProperty("rkFlag")
    private Long rkFlag;

    /**
     * 备注信息
     */
    @ExcelProperty(value = "备注信息")
    @JsonProperty("reMark")
    private String reMark;

    /**
     *
     */
//    @ExcelProperty(value = "")
    @JsonProperty("empOrderSid")
    private Long empOrderSid;

    /**
     * 入库数量
     */
    @ExcelProperty(value = "入库数量")
    @JsonProperty("rkQuantity")
    private BigDecimal rkQuantity;

    /**
     * 入库金额
     */
    @ExcelProperty(value = "入库金额")
    @JsonProperty("rkAmount")
    private BigDecimal rkAmount;


    /**
     * 分批
     */
    @ExcelProperty(value = "分批")
    @JsonProperty("partialshipMent")
    private String partialshipMent;


    /**
     * 系统时间
     */
    @ExcelProperty(value = "分批")
    @JsonProperty("sysDate")
    private String sysDate;

    /**
     * 转运
     */
    @ExcelProperty(value = "转运")
    @JsonProperty("transhipMent")
    private String transhipMent;

    /** 提交标志：0 未提交，1 已提交 */
    @ExcelProperty(value = "提交标志")
    private Integer submitFlag;

    /** 提交时间 */
    @ExcelProperty(value = "提交时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    /** 受理状态（如：待受理、已受理、不予受理） */
    @ExcelProperty(value = "受理状态")
    private String acceptStatus;

    /** 受理日期 */
    @ExcelProperty(value = "受理日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date acceptDate;

    /** 退回不予受理原因 */
    @ExcelProperty(value = "退回不予受理原因")
    private String rejectReason;

    /**
     * 业务员姓名
     */
//    @ExcelProperty(value = "合作方名称")
    @JsonProperty("employeeName")
    private String employeeName;

    /**
     * 合作方编码
     */
//    @ExcelProperty(value = "合作方编码")
    @JsonProperty("employeeNo")
    private String employeeNo;

    /**
     * 客户级别
     */
//    @ExcelProperty(value = "客户级别")
    @JsonProperty("empLevel")
    private String empLevel;


    /**
     * 部门名称
     */
//    @ExcelProperty(value = "部门名称")
    @JsonProperty("deptName")
    private String deptName;

    /**
     * 业务员名称
     */
//    @ExcelProperty(value = "业务员名称")
    @JsonProperty("salepersonName")
    private String salepersonName;

    /**
     * 当前系统操作员
     */
//    @ExcelProperty(value = "当前系统操作员")
    @JsonProperty("empName")
    private String empName;

    /**
     * 进口订单id
     */
    private Long impordersid;

    /**
     * 租户id
     */
    private String tenantId;

}
