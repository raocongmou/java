package org.dromara.system.domain;

import cn.hutool.core.util.StrUtil;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 采购发票登记对象 IE_PoinvoiceS
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_PoinvoiceS")
public class IePoinvoices extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 采购发票号
     */
    @TableId(value = "POInvoiceNo",type = IdType.INPUT)
    private String POInvoiceNo;

    /**
     * 版别号（忽略，不用处理）
     */
    @TableField("POInvoiceLoc")
    private String POInvoiceLoc;

    /**
     * 发票日期
     */
    @TableField("InvoiceDate")
    private Date InvoiceDate;

    /**
     * 录入日期
     */
    @TableField("Issuedate")
    private Date Issuedate;

    /**
     * 发票类型
     */
    @TableField("InvoiceType")
    private String InvoiceType;

    /**
     * 供货商编号
     */
    @TableField("VendorNo")
    private String VendorNo;

    /**
     * 业务员编码（忽略，不用处理）
     */
    @TableField("VendorId")
    private String VendorId;

    /**
     * 供货商名称
     */
    @TableField("CoNameE")
    private String CoNameE;

    /**
     * (忽略，不用处理)
     */
    @TableField("ReferenceNo")
    private String ReferenceNo;

    /**
     * 税号
     */
    @TableField("TaxNo")
    private String TaxNo;

    /**
     * 帐号
     */
    @TableField("AccountNo")
    private String AccountNo;

    /**
     * 开户行
     */
    @TableField("BankName")
    private String BankName;

    /**
     * 地址
     */
    @TableField("Address")
    private String Address;



    /**
     * 币种
     */
    @TableField("CurrencyCode")
    private String CurrencyCode;



    /**
     * 汇率
     */
    @TableField("ExchRate")
    private BigDecimal ExchRate;

    /**
     * 发票金额
     */
    @TableField("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * 本位币金额
     */
    @TableField("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     * 无税金额
     */
    @TableField("TotalPriceNt")
    private BigDecimal TotalPriceNt;

    /**
     * 出口发票号
     */
    @TableField("TotalAmountW")
    private String TotalAmountW;

    /**
     * 忽略，不用处理
     */
    @TableField("Status")
    private String Status;

    /**
     * 审批人
     */
    @TableField("ManagNO")
    private Long ManagNO;

    /**
     * 审批日期
     */
    @TableField("Managdate")
    private Date Managdate;

    /**
     * 审批状态
     */
    @TableField("AuditStatu")
    private String AuditStatu;

    /**
     * 所属合作方
     */
    @TableField("EmployeeId")
    private Long EmployeeId;

    /**
     * 忽略，不用处理
     */
    @TableField("GroupID")
    private Long GroupID;

    /**
     * 所属部门
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     * 用户备注
     */
    @TableField("UserCommit")
    private String UserCommit;

    /**
     * 制单人
     */
    @TableField("EmpId")
    private Long EmpId;

    /**
     * 实际付款日期
     */
    @TableField("RPDate")
    private Date RPDate;

    /**
     * 核销标识
     */
    @TableField("Conform")
    private String Conform;

    /**
     * 核销日期
     */
    @TableField("Conformdate")
    private Date Conformdate;

    /**
     * 忽略，不用处理
     */
    @TableField("Contrla")
    private String Contrla;

    /**
     * 忽略，不用处理
     */
    @TableField("Contrlb")
    private String Contrlb;

    /**
     * 忽略，不用处理
     */
    @TableField("Contrlc")
    private String Contrlc;

    /**
     * 是否作废
     */
    @TableField("Contrld")
    private String Contrld;

    /**
     * 单据类型
     */
    @TableField("Objectno")
    private String Objectno;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    /**
     * 主键，自增长字段
     */

    @TableField(value = "posid")
    private Long posid;

    /**
     * 交接标识
     */
    @TableField("istakeover")
    private Long istakeover;

    /**
     * 交接日期
     */
    @TableField("takeoverdate")
    private Date takeoverdate;

    /**
     * 交接人
     */
    @TableField("takeoverman")
    private Long takeoverman;

    /**
     * 服务合同交接标识
     */
    @TableField("istakeover1")
    private Long istakeover1;

    /**
     * 服务合同交接日期
     */
    @TableField("takeoverdate1")
    private Date takeoverdate1;

    /**
     * 服务合同交接人
     */
    @TableField("takeoverman1")
    private Long takeoverman1;

    /**
     * 数量合计
     */
    @TableField("qtysum")
    private BigDecimal qtysum;

    /**
     * 单据来源
     */
    @TableField("datafrom")
    private String datafrom;

    /**
     * 认证所属期
     */
    @TableField("rz_belong")
    private String rzBelong;

    /**
     * 认证时间
     */
    @TableField("rz_datetime")
    private Date rzDatetime;




}
