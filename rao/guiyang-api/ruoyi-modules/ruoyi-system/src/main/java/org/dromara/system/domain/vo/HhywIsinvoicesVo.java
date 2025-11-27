package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywIsinvoicem;
import org.dromara.system.domain.HhywIsinvoices;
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
import java.util.List;


/**
 * 国内销售开票商品表视图对象 hhyw_isinvoices
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywIsinvoices.class)
public class HhywIsinvoicesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("docentry")
    private Long docentry;

    /**
     * 公司简称
     */
    @ExcelProperty(value = "公司简称")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * 开票编号
     */
    @ExcelProperty(value = "开票编号")
    @JsonProperty("ISInvoiceNo")
    private String ISInvoiceNo;

    /**
     * 发票代号
     */
    @ExcelProperty(value = "发票代号")
    @JsonProperty("isinvoiceloc")
    private String isinvoiceloc;

    /**
     * 发票日期
     */
    @ExcelProperty(value = "发票日期")
    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;

    /**
     * 制单日期
     */
    @ExcelProperty(value = "制单日期")
    @JsonProperty("Issuedate")
    private Date Issuedate;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("ISNo")
    private String ISNo;

    /**
     * 发票类型
     */
    @ExcelProperty(value = "发票类型")
    @JsonProperty("InvoiceType")
    private String InvoiceType;

    /**
     * 贸易方式编码
     */
    @ExcelProperty(value = "贸易方式编码")
    @JsonProperty("OrderTypeNo")
    private String OrderTypeNo;

    /**
     * 贸易方式名称
     */
    @ExcelProperty(value = "贸易方式名称")
    @JsonProperty("Ordertype")
    private String Ordertype;

    /**
     * 国内客户编码
     */
    @ExcelProperty(value = "国内客户编码")
    @JsonProperty("VendorNo")
    private String VendorNo;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("VendorId")
    private String VendorId;

    /**
     * 国内客户名称
     */
    @ExcelProperty(value = "国内客户名称")
    @JsonProperty("CoNameE")
    private String CoNameE;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("ReferenceNo")
    private String ReferenceNo;

    /**
     * 税号
     */
    @ExcelProperty(value = "税号")
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 账号
     */
    @ExcelProperty(value = "账号")
    @JsonProperty("accountno")
    private String accountno;

    /**
     * 开户行
     */
    @ExcelProperty(value = "开户行")
    @JsonProperty("bankname")
    private String bankname;

    /**
     * 地址
     */
    @ExcelProperty(value = "地址")
    @JsonProperty("address")
    private String address;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     * 价税合计
     */
    @ExcelProperty(value = "价税合计")
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     * 无税金额
     */
    @ExcelProperty(value = "无税金额")
    @JsonProperty("TotalPriceNt")
    private BigDecimal TotalPriceNt;

    /**
     * 价税合计汉字大写
     */
    @ExcelProperty(value = "价税合计汉字大写")
    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    /**
     * 发票状态
     */
    @ExcelProperty(value = "发票状态")
    @JsonProperty("Status")
    private String Status;

    /**
     * 合作方
     */
    @ExcelProperty(value = "合作方")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     * 业务员
     */
    @ExcelProperty(value = "业务员")
    @JsonProperty("saleperson")
    private Long saleperson;

    /**
     * 部门
     */
    @ExcelProperty(value = "部门")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     * 制单人
     */
    @ExcelProperty(value = "制单人")
    @JsonProperty("EmpId")
    private Long EmpId;

    /**
     * 红字发票
     */
    @ExcelProperty(value = "红字发票")
    @JsonProperty("Contrla")
    private String Contrla;

    /**
     * 增值税发票号
     */
    @ExcelProperty(value = "增值税发票号")
    @JsonProperty("ISInvoiceNo1")
    private String ISInvoiceNo1;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("ISInvoiceNo2")
    private String ISInvoiceNo2;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("ISInvoiceNo3")
    private String ISInvoiceNo3;

    /**
     * 审批人
     */
    @ExcelProperty(value = "审批人")
    @JsonProperty("auditorid")
    private Long auditorid;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态")
    @JsonProperty("auditstatus")
    private String auditstatus;

    /**
     * 审批日期
     */
    @ExcelProperty(value = "审批日期")
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("quantity")
    private BigDecimal quantity;


    /** 业务员姓名 */
    private String salepersonName;

    /** 制单人姓名 */
    private String empName;

    /** 合作方姓名 */
    private String employeeName;

    /** 部门名称 */
    private String deptName;

    /** 合作方工号 */
    private String employeeNo;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;
    @ExcelProperty(value = "数量")
    @JsonProperty("TaxAmount")
    private BigDecimal TaxAmount;

    /** 商品子表列表 */
    private List<HhywIsinvoicem> isinvoicemList;
    private String orderno;

    private String auditmanname;



}
