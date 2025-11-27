package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.EqualsAndHashCode;
import org.dromara.system.domain.IePurchaseorders;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.IeVPurchaseOrderS;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;





/**
 * 国内采购合同视图对象 IE_PurchaseOrderS
 *
 * @author Xsx
 * @date 2025-01-14
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePurchaseorders.class)
public class IePurchaseordersVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 执行状态
     */
    @JsonProperty(value = "POStatus")
    @ExcelProperty(value = "执行状态",index = 0,converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "p_o_status")
    private String POStatus;

    /**
     * 审批状态
     */
    @ExcelProperty(value = "审批状态",index = 1,converter = ExcelDictConvert.class)
    @ExcelDictFormat(dictType = "audit_status")
    @JsonProperty(value = "AuditStatus")
    private String AuditStatus;


    /**
     * 采购合同号
     */
    @JsonProperty(value = "PONo")
    @ExcelProperty(value = "采购合同号")
    private String PONo;

    /**
     * 出口发票号
     */
    @JsonProperty(value = "OrderNo")
    @ExcelProperty(value = "出口发票号")
    private String OrderNo;

    /**
     * 报关美金
     */
    @JsonProperty(value = "totalbgusdamt")
    @ExcelProperty(value = "报关美金")
    private String totalbgusdamt;

    /**
     * 协议号
     */
    @JsonProperty(value = "protocolno")
    @ExcelProperty(value = "协议号")
    private String protocolno;

    /**
     * 供货商简称
     */
    @JsonProperty(value = "VendorName")
    @ExcelProperty(value = "供货商简称")
    private String VendorName;

    /**
     * 公司简称
     */
    @JsonProperty(value = "conamejc")
    @ExcelProperty(value = "公司简称")
    private String conamejc;


    /**
     * 要求开票日期
     */
    @JsonProperty(value = "yqspdate")
    @ExcelProperty(value = "要求开票日期")
    private Date yqspdate;

    /**
     * 付款方式
     */
    @JsonProperty(value = "PayTerm")
    @ExcelProperty(value = "付款方式")
    private String PayTerm;

    /**
     * 币种
     */
    @JsonProperty(value = "CurrencyCode")
    @ExcelProperty(value = "币种")
    private String CurrencyCode;

    /**
     * 制作日期
     */
    @ExcelProperty(value = "制作日期")
    @JsonProperty(value = "PODate")
    private Date PODate;

    /**
     * 出口日期
     */
    @ExcelProperty(value = "出口日期")
    @JsonProperty(value = "MSD")
    private Date MSD;

    /**
     * 部门名字
     */
    @ExcelProperty(value = "部门名字")
    @JsonProperty(value = "deptname")
    private String deptname;


    /**
     * 合作方
     */
    @ExcelProperty(value = "合作方")
    @JsonProperty(value = "EmployeeName")
    private String EmployeeName;


    /**
     * 录入人
     */
    @ExcelProperty(value = "录入人")
    @JsonProperty(value = "empname")
    private String empname;


    /**
     * 国内公司
     */
    @JsonProperty(value = "VendorNo")
    private String VendorNo;

    /**
     * 贸易国
     */
    @JsonProperty(value = "PayDetail")
    private String PayDetail;



    /**
     * 汇率
     */
    @JsonProperty(value = "ExchRate")
    private BigDecimal ExchRate;



    /**
     * 合同金额
     */
    @JsonProperty(value = "TotalPOValue")
    private BigDecimal TotalPOValue;

    @JsonProperty(value = "TotalPOValueS")
    private BigDecimal TotalPOValueS;

    /**
     * 申报日期
     */
    @JsonProperty(value = "MConfirmDate")
    private Date MConfirmDate;



    /**
     * 确认日期
     */
    @JsonProperty(value = "VConfirmDate")
    private Date VConfirmDate;

    /**
     * 收到确认日期
     */
    @JsonProperty(value = "RcvComfirmDate")
    private Date RcvComfirmDate;



    /**
     * 出口国
     */
    @JsonProperty(value = "RefNo")
    private String RefNo;

    /**
     * 开票备注
     */
    @JsonProperty(value = "Remark")
    private String remark;

    /**
     * 客户
     */
    @JsonProperty(value = "EmployeeId")
    private Long EmployeeId;

    /**
     * 部门
     */
    @JsonProperty(value = "DeptID")
    private Long DeptID;

    /**
     * 确认人
     */
    @JsonProperty(value = "CfmPerson")
    private String CfmPerson;

    /**
     * 确认人职务
     */
    @JsonProperty(value = "CfmTitle")
    private String CfmTitle;

    /**
     * 确认地点
     */
    @JsonProperty(value = "CmfSite")
    private String CmfSite;

    /**
     * 备忘录
     */
    @JsonProperty(value = "CfmComment")
    private String CfmComment;

    /**
     * 收购合同题头
     */
    @JsonProperty(value = "TitleName")
    private String TitleName;

    /**
     * 收购合同内容
     */
    @JsonProperty(value = "LglTerm")
    private String LglTerm;



    /**
     * 合同号
     */
    @JsonProperty(value = "ContractNo")
    private String ContractNo;

    /**
     * 录入人
     */
    @JsonProperty(value = "Empid")
    private Long Empid;


    /**
     * 结算金额
     */
    @JsonProperty(value = "PayAmount")
    private BigDecimal PayAmount;





    /**
     * 结算方式
     */
    @JsonProperty(value = "jstype")
    private String jstype;

    /**
     * 手续费率
     */
    @JsonProperty(value = "sxfrate")
    private BigDecimal sxfrate;



    /**
     * 合同日期
     */
    @JsonProperty(value = "docdate")
    private Date docdate;

    /**
     * 核销单号
     */
    @JsonProperty(value = "hxdh")
    private String hxdh;






    /**
     * 合同金额(人民币)
     */
    @JsonProperty(value = "Totalrmb")
    private String Totalrmb;









}
