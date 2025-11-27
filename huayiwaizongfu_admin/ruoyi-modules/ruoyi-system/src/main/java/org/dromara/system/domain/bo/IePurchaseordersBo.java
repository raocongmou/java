package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IePurchaseorders;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeVPurchaseOrderS;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * 国内采购合同业务对象 IE_PurchaseOrderS
 *
 * @author Xsx
 * @date 2025-01-14
 */

@Data
@EqualsAndHashCode(callSuper = true)
@AutoMapper(target = IePurchaseorders.class, reverseConvertGenerate = false)
public class IePurchaseordersBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 采购合同号
     */
    @NotBlank(message = "采购合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PONo;

    /**
     * 制作日期
     */
    @NotNull(message = "制作日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date PODate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String SignSite;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PrmyScny;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long OrderID;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorID;

    /**
     * 国内公司
     */
    @NotBlank(message = "国内公司不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorNo;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date ValidTo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String DlvTerm;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PayTerm;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PayMode;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date PrepayDate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal PrePayPortion;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal PrePaySum;

    /**
     * 贸易国
     */
    @NotBlank(message = "贸易国不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PayDetail;

    /**
     * 币种
     */
    @NotBlank(message = "币种不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode;

    /**
     * 汇率
     */
    @NotNull(message = "汇率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchRate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date PayDate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ShipTo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ShipVia;

    /**
     * 出口日期
     */
    @NotNull(message = "出口日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date MSD;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PartialShip;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String EarlyShip;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long NotifyDays;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String NeedInspect;

    /**
     * 合同金额
     */
    @NotNull(message = "合同金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPOValue;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal TotalPOValueS;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PODocNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String LglTerm;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ManagerId;

    /**
     * 申报日期
     */
    @NotNull(message = "申报日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date MConfirmDate;

    /**
     * 审批状态
     */
    @NotBlank(message = "审批状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String AuditStatus;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date Auditdate;

    /**
     * 确认日期
     */
    @NotNull(message = "确认日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date VConfirmDate;

    /**
     * 收到确认日期
     */
    @NotNull(message = "收到确认日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date RcvComfirmDate;

    /**
     * 执行状态
     */
    @NotBlank(message = "执行状态不能为空", groups = { AddGroup.class, EditGroup.class })
    private String POStatus;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VProposalRefNo;

    /**
     * 出口国
     */
    @NotBlank(message = "出口国不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Control2;

    /**
     * 开票备注
     */
    @NotBlank(message = "开票备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String remark;

    /**
     * 客户
     */
    @NotNull(message = "客户不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeId;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long GroupID;

    /**
     * 部门
     */
    @NotNull(message = "部门不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptID;

    /**
     * 确认人
     */
    @NotBlank(message = "确认人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CfmPerson;

    /**
     * 确认人职务
     */
    @NotBlank(message = "确认人职务不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CfmTitle;

    /**
     * 确认地点
     */
    @NotBlank(message = "确认地点不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CmfSite;

    /**
     * 备忘录
     */
    @NotBlank(message = "备忘录不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CfmComment;

    /**
     * 收购合同题头
     */
    @NotBlank(message = "收购合同题头不能为空", groups = { AddGroup.class, EditGroup.class })
    private String TitleName;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNoTitle1;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNoTitle2;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String RefNoTitle3;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrdTypNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderType;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ObjectNo;

    /**
     * 出口发票号
     */
    @NotBlank(message = "出口发票号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String OrderNo;

    /**
     * 合同号
     */
    @NotBlank(message = "合同号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ContractNo;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String CurrencyCode1;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ExchRate1;

    /**
     * 录入人
     */
    @NotNull(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Empid;

    /**
     * 供货商简称
     */
    @NotBlank(message = "供货商简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String VendorName;

    /**
     * 结算金额
     */
    @NotNull(message = "结算金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal PayAmount;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Payflag;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date LatShipDate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Potype;

    /**
     * 公司简称
     */
    @NotBlank(message = "公司简称不能为空", groups = { AddGroup.class, EditGroup.class })
    private String conamejc;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long continfoid;

    /**
     * 协议号
     */
    @NotBlank(message = "协议号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String protocolno;

    /**
     * 结算方式
     */
    @NotBlank(message = "结算方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String jstype;

    /**
     * 手续费率
     */
    @NotNull(message = "手续费率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal sxfrate;

    /**
     * 要求开票日期
     */
    @NotNull(message = "要求开票日期不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date yqspdate;

    /**
     * $column.columnComment
     */
    @NotBlank(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private String issp;

    /**
     * 合同日期
     */
    @NotNull(message = "合同日期不能为空", groups = { AddGroup.class, EditGroup.class })
    private Date docdate;

    /**
     * $column.columnComment
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal totalbgusdamt;

    /**
     * 核销单号
     */
    @NotBlank(message = "核销单号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String hxdh;

    /**
     * 交接状态
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long istakeover;

    /**
     * 交接日期
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date takeoverdate;

    /**
     * 交接人
     */
    @NotNull(message = "$column.columnComment不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long takeoverman;

    /**
     * 业务员
     */
    @NotBlank(message = "业务员不能为空", groups = { AddGroup.class, EditGroup.class })
    private String EmployeeName;
    /**
     * 部门名字
     */
    @NotBlank(message = "部门名字不能为空", groups = { AddGroup.class, EditGroup.class })
    private String deptname;
    /**
     * 录入人
     */
    @NotBlank(message = "录入人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String empname;


    /**
     * 报关金额区间
     */
    private BigDecimal begintotalbgusdamt;
    private BigDecimal endtotalbgusdamt;
    /**
     * 合同金额区间
     */
    private BigDecimal beginTotalPOValue;
    private BigDecimal endTotalPOValue;




}
