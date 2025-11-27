package org.dromara.system.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.apache.ibatis.type.JdbcType;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serial;

/**
 * 国内采购合同对象 IE_PurchaseOrderS
 *
 * @author Xsx
 * @date 2025-01-14
 */

@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_PurchaseOrderS")
public class IePurchaseorders extends MyBaseEntity  {

    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 采购合同号(主键)
     */
    @TableId(value = "PONo")
    private String PONo;

    /**
     * 制作日期
     */
    @TableField(value = "PODate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date PODate;


    /**
     * 国内公司
     */
    @TableField(value = "VendorNo")
    private String VendorNo;

    /**
     * 贸易国
     */
    @TableField(value = "PayDetail")
    private String PayDetail;

    /**
     * 币种
     */
    @TableField(value = "CurrencyCode")
    private String CurrencyCode;

    /**
     * 汇率
     */
    @TableField(value = "ExchRate")
    private BigDecimal ExchRate;

    /**
     * 出口日期
     */
    @TableField(value = "MSD")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date MSD;

    /**
     * 合同金额
     */
    @TableField(value = "TotalPOValue")
    private BigDecimal TotalPOValue;

    /**
     * 申报日期
     */
    @TableField(value = "MConfirmDate")
    private Date MConfirmDate;

    /**
     * 审批状态
     */
    @TableField(value = "AuditStatus")
    private String AuditStatus;

    /**
     * 确认日期
     */
    @TableField(value = "VConfirmDate")
    private Date VConfirmDate;

    /**
     * 收到确认日期
     */
    @TableField(value = "RcvComfirmDate")
    private Date RcvComfirmDate;

    /**
     * 执行状态
     */
    @JsonProperty("POStatus")
    @TableField(value = "POStatus")
    private String POStatus;

    /**
     * 出口国
     */
    @TableField(value = "RefNo")
    private String RefNo;

    /**
     * 开票备注
     */
    @TableField(value = "Remark")
    private String remark;

    /**
     * 客户
     */
    @TableField(value = "EmployeeId")
    private Long EmployeeId;

    /**
     * 部门
     */
    @TableField(value = "DeptID")
    private Long DeptID;

    /**
     * 确认人
     */
    @TableField(value = "CfmPerson")
    private String CfmPerson;

    /**
     * 确认人职务
     */
    @TableField(value = "CfmTitle")
    private String CfmTitle;

    /**
     * 确认地点
     */
    @TableField(value = "CmfSite")
    private String CmfSite;

    /**
     * 备忘录
     */
    @TableField(value = "CfmComment")
    private String CfmComment;

    /**
     * 收购合同题头
     */
    @TableField(value = "TitleName")
    private String TitleName;

    /**
     * 收购合同内容
     */
    @TableField(value = "LglTerm")
    private String LglTerm;

    /**
     * 出口发票号
     */
    @TableField(value = "OrderNo")
    private String OrderNo;

    /**
     * 合同号
     */
    @TableField(value = "ContractNo")
    private String ContractNo;

    /**
     * 录入人
     */
    @TableField(value = "Empid")
    private Long Empid;

    /**
     * 供货商简称
     */
    @TableField(value = "VendorName")
    private String VendorName;

    /**
     * 结算金额
     */
    @TableField(value = "PayAmount")
    private BigDecimal PayAmount;

    /**
     * 公司简称
     */
    @TableField(value = "Conamejc")
    private String conamejc;

    /**
     * 协议号
     */
    @TableField(value = "ProtocolNo")
    private String protocolno;

    /**
     * 结算方式
     */
    @TableField(value = "JSType")
    private String jstype;

    /**
     * 手续费率
     */
    @TableField(value = "SXFRate")
    private BigDecimal sxfrate;

    /**
     * 要求开票日期
     */
    @TableField(value = "YQSPDate")
    private Date yqspdate;

    /**
     * 合同日期
     */
    @TableField(value = "DocDate")
    private Date docdate;

    /**
     * 核销单号
     */
    @TableField(value = "hxdh")
    private String hxdh;

    /**
     * 报关美金
     */
    @TableField(value = "totalbgusdamt")
    private String totalbgusdamt;

    /**
     * 付款方式
     */
    @TableField(value = "PayTerm")
    private String PayTerm;

    /**
     * 合同金额(人民币)
     */
    @TableField(value = "Totalrmb" , exist = false)
    private String Totalrmb;


    @TableField(value = "NeedInspect")
    private String NeedInspect;

    @TableField(value = "TotalPOValueS")
    private BigDecimal TotalPOValueS;

    @TableField(value = "Payflag")
    private Long Payflag;

    @TableField(value = "Potype")
    private String Potype;


    /**
     * 是否交接
     */
    @TableField(value = "istakeover")
    private Long istakeover;
    /**
     * 交接日期
     */
    @TableField(value = "takeoverdate")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date takeoverdate;
    /**
     * 交接人
     */
    @TableField(value = "takeoverman")
    private Long takeoverman;

    /**
     * 其他相关默认字段
     */
    @TableField(value = "PrmyScny")
    private String PrmyScny;

    @TableField(value = "PartialShip")
    private String PartialShip;

    @TableField(value = "EarlyShip")
    private String EarlyShip;

    @TableField(value = "OrdTypNo")
    private String OrdTypNo;

    @TableField(value = "OrderType")
    private String OrderType;

    @TableField(value = "ObjectNo")
    private String ObjectNo;

    @TableField(value = "continfoid")
    private Long continfoid;








}
