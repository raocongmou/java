package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 国内销售开票主对象 hhyw_isinvoices
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_isinvoices")
public class HhywIsinvoices extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "docentry", type = IdType.AUTO)
    private Long docentry;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 开票编号
     */
    @TableField("ISInvoiceNo")
    private String ISInvoiceNo;

    /**
     * 发票代号
     */
    @TableField("isinvoiceloc")
    private String isinvoiceloc;

    /**
     * 发票日期
     */
    @TableField("InvoiceDate")
    private Date InvoiceDate;

    /**
     * 制单日期
     */
    @TableField("Issuedate")
    private Date Issuedate;

    /**
     * 预留
     */
    @TableField("ISNo")
    private String ISNo;

    /**
     * 发票类型
     */
    @TableField("InvoiceType")
    private String InvoiceType;

    /**
     * 贸易方式编码
     */
    @TableField("OrderTypeNo")
    private String OrderTypeNo;

    /**
     * 贸易方式名称
     */
    @TableField("Ordertype")
    private String Ordertype;

    /**
     * 国内客户编码
     */
    @TableField("VendorNo")
    private String VendorNo;

    /**
     * 预留
     */
    @TableField("VendorId")
    private String VendorId;

    /**
     * 国内客户名称
     */
    @TableField("CoNameE")
    private String CoNameE;

    /**
     * 预留
     */
    @TableField("ReferenceNo")
    private String ReferenceNo;

    /**
     * 税号
     */
    @TableField("taxno")
    private String taxno;

    /**
     * 账号
     */
    @TableField("accountno")
    private String accountno;

    /**
     * 开户行
     */
    @TableField("bankname")
    private String bankname;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

    /**
     * 预留
     */
    @TableField("CurrencyCode")
    private String CurrencyCode;

    /**
     * 预留
     */
    @TableField("ExchRate")
    private Long ExchRate;

    /**
     * 价税合计
     */
    @TableField("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * 预留
     */
    @TableField("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     * 无税金额
     */
    @TableField("TotalPriceNt")
    private BigDecimal TotalPriceNt;

    /**
     * 价税合计汉字大写
     */
    @TableField("TotalAmountW")
    private String TotalAmountW;

    /**
     * 发票状态
     */
    @TableField("Status")
    private String Status;

    /**
     * 合作方
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * 业务员
     */
    @TableField("saleperson")
    private Long saleperson;

    /**
     * 部门
     */
    @TableField("DeptId")
    private Long deptId;

    /**
     * 备注
     */
    @TableField("UserCommit")
    private String UserCommit;

    /**
     * 制单人
     */
    @TableField("EmpId")
    private Long empId;;

    /**
     * 红字发票
     */
    @TableField("Contrla")
    private String Contrla;

    /**
     * 增值税发票号
     */
    @TableField("ISInvoiceNo1")
    private String ISInvoiceNo1;

    /**
     * 预留
     */
    @TableField("ISInvoiceNo2")
    private String ISInvoiceNo2;

    /**
     * 预留
     */
    @TableField("ISInvoiceNo3")
    private String ISInvoiceNo3;

    /**
     * 审批人
     */
    @TableField("auditorid")
    private Long auditorid;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 审批日期
     */
    @TableField("auditdate")
    private Date auditdate;

    /**
     * 数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;

    /** 税额总和 */
    @TableField("TaxAmount")
    private BigDecimal TaxAmount;

    /** 业务员姓名 */
    @TableField(exist = false)
    private String salepersonName;

    /** 制单人姓名 */
    @TableField(exist = false)
    private String empName;

    /** 合作方姓名 */
    @TableField(exist = false)
    private String employeeName;

    /** 部门名称 */
    @TableField(exist = false)
    private String deptName;

    /** 合作方编号 */
    @TableField(exist = false)
    private String employeeNo;


    /**
     * 租户id
     */
    @TableField("tenant_id")
    private String tenantId;

}
