package org.dromara.system.domain.bo;

import org.dromara.system.domain.HhywIsinvoices;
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
 * 国内销售开票商品表业务对象 hhyw_isinvoices
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@AutoMapper(target = HhywIsinvoices.class, reverseConvertGenerate = false)
public class HhywIsinvoicesBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long docentry;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * 开票编号
     */
    @NotBlank(message = "开票编号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISInvoiceNo;

    /**
     * 发票代号
     */
    @NotBlank(message = "发票代号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String isinvoiceloc;

    /**
     * 发票日期
     */
    @NotNull(message = "发票日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date InvoiceDate;

    /**
     * 制单日期
     */
    @NotNull(message = "制单日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Issuedate;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISNo;

    /**
     * 发票类型
     */
    @NotBlank(message = "发票类型不能为空", groups = { AddGroup.class, EditGroup.class })
    private String InvoiceType;

    /**
     * 贸易方式编码
     */
    @NotBlank(message = "贸易方式编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderTypeNo;

    /**
     * 贸易方式名称
     */
    @NotBlank(message = "贸易方式名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Ordertype;

    /**
     * 国内客户编码
     */
    @NotBlank(message = "国内客户编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorNo;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorId;

    /**
     * 国内客户名称
     */
    @NotBlank(message = "国内客户名称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CoNameE;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ReferenceNo;

    /**
     * 税号
     */
    @NotBlank(message = "税号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String taxno;

    /**
     * 账号
     */
    @NotBlank(message = "账号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String accountno;

    /**
     * 开户行
     */
    @NotBlank(message = "开户行不能为空", groups = { AddGroup.class, EditGroup.class })
    private String bankname;

    /**
     * 地址
     */
    @NotBlank(message = "地址不能为空", groups = { AddGroup.class, EditGroup.class })
    private String address;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchRate;

    /**
     * 价税合计
     */
    @NotNull(message = "价税合计不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPrice;

    /**
     * 预留
     */
    @NotNull(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceA;

    /**
     * 无税金额
     */
    @NotNull(message = "无税金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPriceNt;

    /**
     * 价税合计汉字大写
     */
    @NotBlank(message = "价税合计汉字大写不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TotalAmountW;

    /**
     * 发票状态
     */
    @NotBlank(message = "发票状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Status;

    /**
     * 合作方
     */
    @NotNull(message = "合作方不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * 业务员
     */
    @NotNull(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long saleperson;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     * 备注
     */
    @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UserCommit;

    /**
     * 制单人
     */
    @NotNull(message = "制单人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmpId;

    /**
     * 红字发票
     */
    @NotBlank(message = "红字发票不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Contrla;

    /**
     * 增值税发票号
     */
    @NotBlank(message = "增值税发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISInvoiceNo1;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISInvoiceNo2;

    /**
     * 预留
     */
    @NotBlank(message = "预留不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ISInvoiceNo3;

    /**
     * 审批人
     */
    @NotNull(message = "审批人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long auditorid;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String auditstatus;

    /**
     * 审批日期
     */
    @NotNull(message = "审批日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date auditdate;

    /**
     * 数量
     */
    @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal quantity;

    /**
     * 系统时间
     */
    @NotNull(message = "系统时间不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date sysdate;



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
     * 税额
     */
    private BigDecimal TaxAmount;

    private String beginissuedate;
    private String endissuedate;
    private String begininvoiceDate;
    private String endinvoiceDate;

    private BigDecimal beginTotalPrice;
    private BigDecimal endTotalPrice;

    private String tenantId;

}
