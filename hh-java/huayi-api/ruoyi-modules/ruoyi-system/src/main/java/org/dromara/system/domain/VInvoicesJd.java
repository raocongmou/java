package org.dromara.system.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @TableName v_invoices_jd
 */
@TableName(value = "v_invoices_jd")
@Data
public class VInvoicesJd {
    /**
     *
     */
    @TableField("InvoiceNo")
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;
    @TableField("invsid")
    @JsonProperty("invsid")
    private Integer invsid;

    /**
     *
     */
    @TableField("ObjectNo")
    @JsonProperty("ObjectNo")
    private String ObjectNo;

    /**
     *
     */
    @TableField("InvoiceDate")
    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;

    /**
     *
     */
    @TableField("OrderId")
    @JsonProperty("OrderId")
    private Integer OrderId;

    /**
     *
     */
    @TableField("ContractNo")
    @JsonProperty("ContractNo")
    private String ContractNo;

    /**
     *
     */
    @TableField("OrderNo")
    @JsonProperty("OrderNo")
    private String OrderNo;

    /**
     *
     */
    @TableField("OrderTypNo")
    @JsonProperty("OrderTypNo")
    private String OrderTypNo;

    /**
     *
     */
    @TableField("OrderType")
    @JsonProperty("OrderType")
    private String OrderType;

    /**
     *
     */
    @TableField("PrmyScny")
    @JsonProperty("PrmyScny")
    private String PrmyScny;

    /**
     *
     */
    @TableField("CustomerNo")
    @JsonProperty("CustomerNo")
    private String CustomerNo;

    /**
     *
     */
    @TableField("CustomerID")
    @JsonProperty("CustomerID")
    private String CustomerID;

    /**
     *
     */
    @TableField("CreditNo")
    @JsonProperty("CreditNo")
    private String CreditNo;

    /**
     *
     */
    @TableField("BANK")
    @JsonProperty("BANK")
    private String BANK;

    /**
     *
     */
    @TableField("NegoBank")
    @JsonProperty("NegoBank")
    private String NegoBank;

    /**
     *
     */
    @TableField("EXPDATE")
    @JsonProperty("EXPDATE")
    private Date EXPDATE;

    /**
     *
     */
    @TableField("IssueDate")
    @JsonProperty("IssueDate")
    private Date IssueDate;

    /**
     *
     */
    @TableField("CountryCode")
    @JsonProperty("CountryCode")
    private String CountryCode;

    /**
     *
     */
    @TableField("CountryNameC")
    @JsonProperty("CountryNameC")
    private String CountryNameC;

    /**
     *
     */
    @TableField("CountryNameE")
    @JsonProperty("CountryNameE")
    private String CountryNameE;

    /**
     *
     */
    @TableField("CoNameE")
    @JsonProperty("CoNameE")
    private String CoNameE;

    /**
     *
     */
    @TableField("ReferenceNo")
    @JsonProperty("ReferenceNo")
    private String ReferenceNo;

    /**
     *
     */
    @TableField("CurrencyCode")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     *
     */
    @TableField("ExchRate")
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     *
     */
    @TableField("DLVTerm")
    @JsonProperty("DLVTerm")
    private String DLVTerm;

    /**
     *
     */
    @TableField("PayTerm")
    @JsonProperty("PayTerm")
    private String PayTerm;

    /**
     *
     */
    @TableField("expectDays")
    @JsonProperty("expectDays")
    private String expectDays;

    /**
     *
     */
    @TableField("LatShipDate")
    @JsonProperty("LatShipDate")
    private Date LatShipDate;

    /**
     *
     */
    @TableField("DlvPort")
    @JsonProperty("DlvPort")
    private String DlvPort;

    /**
     *
     */
    @TableField("PortShiping")
    @JsonProperty("PortShiping")
    private String PortShiping;

    /**
     *
     */
    @TableField("PortShipCode")
    @JsonProperty("PortShipCode")
    private String PortShipCode;

    /**
     *
     */
    @TableField("PortDesignation")
    @JsonProperty("PortDesignation")
    private String PortDesignation;

    /**
     *
     */
    @TableField("Exptport")
    @JsonProperty("Exptport")
    private String Exptport;

    /**
     *
     */
    @TableField("ExptportCode")
    @JsonProperty("ExptportCode")
    private String ExptportCode;

    /**
     *
     */
    @TableField("DeliverPlace")
    @JsonProperty("DeliverPlace")
    private String DeliverPlace;

    /**
     *
     */
    @TableField("PdtResource")
    @JsonProperty("PdtResource")
    private String PdtResource;

    /**
     *
     */
    @TableField("ResourceCode")
    @JsonProperty("ResourceCode")
    private String ResourceCode;

    /**
     *
     */
    @TableField("Transshipport")
    @JsonProperty("Transshipport")
    private String Transshipport;

    /**
     *
     */
    @TableField("SHIP_VIA")
    @JsonProperty("SHIP_VIA")
    private String shipVia;

    /**
     *
     */
    @TableField("ShipViaCode")
    @JsonProperty("ShipViaCode")
    private String ShipViaCode;

    /**
     *
     */
    @TableField("TrnsMthd")
    @JsonProperty("TrnsMthd")
    private String TrnsMthd;

    /**
     *
     */
    @TableField("TRANSHIPMENT")
    @JsonProperty("TRANSHIPMENT")
    private String TRANSHIPMENT;

    /**
     *
     */
    @TableField("isInvTakeOver")
    @JsonProperty("isInvTakeOver")
    private String isInvTakeOver;

    /**
     *
     */
    @TableField("InvTakeOverMan")
    @JsonProperty("InvTakeOverMan")
    private Integer InvTakeOverMan;

    /**
     *
     */
    @TableField("InvTakeOverDate")
    @JsonProperty("InvTakeOverDate")
    private Date InvTakeOverDate;

    /**
     *
     */
    @TableField("PARTIALSHIPMENT")
    @JsonProperty("PARTIALSHIPMENT")
    private String PARTIALSHIPMENT;

    /**
     *
     */
    @TableField("ShipMark")
    @JsonProperty("ShipMark")
    private String ShipMark;

    /**
     *
     */
    @TableField("isFinTakeOver")

    @JsonProperty("isFinTakeOver")
    private String isFinTakeOver;

    /**
     *
     */
    @TableField("FinTakeOverMan")
    @JsonProperty("FinTakeOverMan")
    private Integer FinTakeOverMan;

    /**
     *
     */
    @TableField("FinTakeOverDate")
    @JsonProperty("FinTakeOverDate")
    private Date FinTakeOverDate;

    /**
     *
     */
    @TableField("ContainComm")
    @JsonProperty("ContainComm")
    private String ContainComm;

    /**
     *
     */
    @TableField("COMMISION1")
    @JsonProperty("COMMISION1")
    private BigDecimal COMMISION1;

    /**
     *
     */
    @TableField("COMMAMOUNT1")
    @JsonProperty("COMMAMOUNT1")
    private BigDecimal COMMAMOUNT1;

    /**
     *
     */
    @TableField("CMMSNSIGN1")
    @JsonProperty("CMMSNSIGN1")
    private String CMMSNSIGN1;

    /**
     *
     */
    @TableField("COMMISION2")
    @JsonProperty("COMMISION2")
    private BigDecimal COMMISION2;

    /**
     *
     */
    @TableField("COMMAMOUNT2")
    @JsonProperty("COMMAMOUNT2")
    private BigDecimal COMMAMOUNT2;

    /**
     *
     */
    @TableField("CMMSNSIGN2")
    @JsonProperty("CMMSNSIGN2")
    private String CMMSNSIGN2;

    /**
     *
     */
    @TableField("CMMSMAN1")
    @JsonProperty("CMMSMAN1")
    private String CMMSMAN1;

    /**
     *
     */
    @TableField("CMMSMAN2")
    @JsonProperty("CMMSMAN2")
    private String CMMSMAN2;

    /**
     *
     */
    @TableField("DiscountRate")
    @JsonProperty("DiscountRate")
    private BigDecimal DiscountRate;

    /**
     *
     */
    @TableField("DISCOUNT1")
    @JsonProperty("DISCOUNT1")
    private BigDecimal DISCOUNT1;

    /**
     *
     */
    @TableField("TotalPrice")
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     *
     */
    @TableField("TotalPriceA")
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     *
     */
    @TableField("TotalAmountW")
    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    /**
     *
     */
    @TableField("STATUS")
    @JsonProperty("STATUS")
    private String STATUS;

    /**
     *
     */
    @TableField("AUDITSTATU")
    @JsonProperty("AUDITSTATU")
    private String AUDITSTATU;

    /**
     *
     */
    @TableField("EmployeeId")
    @JsonProperty("EmployeeId")
    private Integer EmployeeId;

    /**
     *
     */
    @TableField("GroupID")
    @JsonProperty("GroupID")
    private Integer GroupID;

    /**
     *
     */
    @TableField("DeptId")
    @JsonProperty("DeptId")
    private Integer DeptId;

    /**
     *
     */
    @TableField("EMPID")
    @JsonProperty("EMPID")
    private Integer EMPID;

    /**
     *
     */
    @TableField("JHDATE1")
    @JsonProperty("JHDATE1")
    private Date JHDATE1;

    /**
     *
     */
    @TableField("JHDATE2")
    @JsonProperty("JHDATE2")
    private Date JHDATE2;

    /**
     *
     */
    @TableField("UserCommit")
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     *
     */
    @TableField("Otherfee")
    @JsonProperty("Otherfee")
    private BigDecimal Otherfee;

    /**
     *
     */
    @TableField("TitleName")
    @JsonProperty("TitleName")
    private String TitleName;

    /**
     *
     */
    @TableField("RefNoTitle")
    @JsonProperty("RefNoTitle")
    private String RefNoTitle;

    /**
     *
     */
    @TableField("settleFlag")
    @JsonProperty("settleFlag")
    private String settleFlag;

    /**
     *
     */
    @TableField("ShippLine")
    @JsonProperty("ShippLine")
    private String ShippLine;

    /**
     *
     */
    @TableField("ShippingNo")
    @JsonProperty("ShippingNo")
    private String ShippingNo;

    /**
     *
     */
    @TableField("InsurPlus")
    @JsonProperty("InsurPlus")
    private BigDecimal InsurPlus;

    /**
     *
     */
    @TableField("ContainerNo")
    @JsonProperty("ContainerNo")
    private String ContainerNo;

    /**
     *
     */
    @TableField("SealNo")
    @JsonProperty("SealNo")
    private String SealNo;

    /**
     *
     */
    @TableField("FreightNo")
    @JsonProperty("FreightNo")
    private String FreightNo;

    /**
     *
     */
    @TableField("Shipper")
    @JsonProperty("Shipper")
    private String Shipper;

    /**
     *
     */
    @TableField("Consignee")
    @JsonProperty("Consignee")
    private String Consignee;

    /**
     *
     */
    @TableField("Notifyparty")
    @JsonProperty("Notifyparty")
    private String Notifyparty;

    /**
     *
     */
    @TableField("Agent")
    @JsonProperty("Agent")
    private String Agent;

    /**
     *
     */
    @TableField("Freightfee")
    @JsonProperty("Freightfee")
    private String Freightfee;

    /**
     *
     */
    @TableField("TransTool")
    @JsonProperty("TransTool")
    private String TransTool;

    /**
     *
     */
    @TableField("ToolCode")
    @JsonProperty("ToolCode")
    private String ToolCode;

    /**
     *
     */
    @TableField("PreCarriage")
    @JsonProperty("PreCarriage")
    private String PreCarriage;

    /**
     *
     */
    @TableField("OutVesselName")
    @JsonProperty("OutVesselName")
    private String OutVesselName;

    /**
     *
     */
    @TableField("InVesselName")
    @JsonProperty("InVesselName")
    private String InVesselName;

    /**
     *
     */
    @TableField("Shippingdate")
    @JsonProperty("Shippingdate")
    private Date Shippingdate;

    /**
     *
     */
    @TableField("ArriveDate")
    @JsonProperty("ArriveDate")
    private Date ArriveDate;

    /**
     *
     */
    @TableField("ShippFee")
    @JsonProperty("ShippFee")
    private BigDecimal ShippFee;

    /**
     *
     */
    @TableField("BLNo")
    @JsonProperty("BLNo")
    private String BLNo;

    /**
     *
     */
    @TableField("IssuedDate")
    @JsonProperty("IssuedDate")
    private Date IssuedDate;

    /**
     *
     */
    @TableField("Blnum")
    @JsonProperty("Blnum")
    private String Blnum;

    /**
     *
     */
    @TableField("ShippFee1")
    @JsonProperty("ShippFee1")
    private BigDecimal ShippFee1;

    /**
     *
     */
    @TableField("Ladendate")
    @JsonProperty("Ladendate")
    private Date Ladendate;

    /**
     *
     */
    @TableField("Assured")
    @JsonProperty("Assured")
    private String Assured;

    /**
     *
     */
    @TableField("EstimInsurFee")
    @JsonProperty("EstimInsurFee")
    private BigDecimal EstimInsurFee;

    /**
     *
     */
    @TableField("InsurNo")
    @JsonProperty("InsurNo")
    private String InsurNo;

    /**
     *
     */
    @TableField("InsuranceFee")
    @JsonProperty("InsuranceFee")
    private BigDecimal InsuranceFee;

    /**
     *
     */
    @TableField("InsuranceRate")
    @JsonProperty("InsuranceRate")
    private BigDecimal InsuranceRate;

    /**
     *
     */
    @TableField("InsurCoName")
    @JsonProperty("InsurCoName")
    private String InsurCoName;

    /**
     *
     */
    @TableField("Applicant")
    @JsonProperty("Applicant")
    private String Applicant;

    /**
     *
     */
    @TableField("AppTel")
    @JsonProperty("AppTel")
    private String AppTel;

    /**
     *
     */
    @TableField("Insurer")
    @JsonProperty("Insurer")
    private String Insurer;

    /**
     *
     */
    @TableField("InsurTel")
    @JsonProperty("InsurTel")
    private String InsurTel;

    /**
     *
     */
    @TableField("ClaimAddr")
    @JsonProperty("ClaimAddr")
    private String ClaimAddr;

    /**
     *
     */
    @TableField("RefranceNo")
    @JsonProperty("RefranceNo")
    private String RefranceNo;

    /**
     *
     */
    @TableField("ExportDate")
    @JsonProperty("ExportDate")
    private Date ExportDate;

    /**
     *
     */
    @TableField("DealCoName")
    @JsonProperty("DealCoName")
    private String DealCoName;

    /**
     *
     */
    @TableField("SendConame")
    @JsonProperty("SendConame")
    private String SendConame;

    /**
     *
     */
    @TableField("ConfirmNo")
    @JsonProperty("ConfirmNo")
    private String ConfirmNo;

    /**
     *
     */
    @TableField("Taxproperty")
    @JsonProperty("Taxproperty")
    private String Taxproperty;

    /**
     *
     */
    @TableField("PermissionNo")
    @JsonProperty("PermissionNo")
    private String PermissionNo;

    /**
     *
     */
    @TableField("CustOtherFee")
    @JsonProperty("CustOtherFee")
    private BigDecimal CustOtherFee;

    /**
     *
     */
    @TableField("Documents")
    @JsonProperty("Documents")
    private String Documents;

    /**
     *
     */
    @TableField("Manufactory")
    @JsonProperty("Manufactory")
    private String Manufactory;

    /**
     *
     */
    @TableField("ExpCountry")
    @JsonProperty("ExpCountry")
    private String ExpCountry;

    /**
     *
     */
    @TableField("Custman")
    @JsonProperty("Custman")
    private String Custman;

    /**
     *
     */
    @TableField("FormARefNo")
    @JsonProperty("FormARefNo")
    private String FormARefNo;

    /**
     *
     */
    @TableField("GoodsFrom")
    @JsonProperty("GoodsFrom")
    private String GoodsFrom;

    /**
     *
     */
    @TableField("GoodsTo")
    @JsonProperty("GoodsTo")
    private String GoodsTo;

    /**
     *
     */
    @TableField("TransMeens")
    @JsonProperty("TransMeens")
    private String TransMeens;

    /**
     *
     */
    @TableField("PackingCost")
    @JsonProperty("PackingCost")
    private BigDecimal PackingCost;

    /**
     *
     */
    @TableField("DomFrghtCharge")
    @JsonProperty("DomFrghtCharge")
    private BigDecimal DomFrghtCharge;

    /**
     *
     */
    @TableField("OtherCost")
    @JsonProperty("OtherCost")
    private BigDecimal OtherCost;

    /**
     *
     */
    @TableField("OtherFee1")
    @JsonProperty("OtherFee1")
    private BigDecimal OtherFee1;

    /**
     *
     */
    @TableField("OtherFee2")
    @JsonProperty("OtherFee2")
    private BigDecimal OtherFee2;

    /**
     *
     */
    @TableField("OtherChar1")
    @JsonProperty("OtherChar1")
    private String OtherChar1;

    /**
     *
     */
    @TableField("OtherChar2")
    @JsonProperty("OtherChar2")
    private String OtherChar2;

    /**
     *
     */
    @TableField("Contral")
    @JsonProperty("Contral")
    private String Contral;

    /**
     *
     */
    @TableField("Licensclass")
    @JsonProperty("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @TableField("LODdate")
    @JsonProperty("LODdate")
    private Date LODdate;

    /**
     *
     */
    @TableField("Contrlc")
    @JsonProperty("Contrlc")
    private String Contrlc;

    /**
     *
     */
    @TableField("RefNoTitle2")
    @JsonProperty("RefNoTitle2")
    private String RefNoTitle2;

    /**
     *
     */
    @TableField("RefNoTitle3")
    @JsonProperty("RefNoTitle3")
    private String RefNoTitle3;

    /**
     *
     */
    @TableField("Conform")
    @JsonProperty("Conform")
    private String Conform;

    /**
     *
     */
    @TableField("Conformdate")
    @JsonProperty("Conformdate")
    private Date Conformdate;

    /**
     *
     */
    @TableField("Controld")
    @JsonProperty("Controld")
    private String Controld;

    /**
     *
     */
    @TableField("DiscComm")
    @JsonProperty("DiscComm")
    private String DiscComm;

    /**
     *
     */
    @TableField("ExpNoticSId")
    @JsonProperty("ExpNoticSId")
    private String ExpNoticSId;

    /**
     *
     */
    @TableField("InsurAmount")
    @JsonProperty("InsurAmount")
    private BigDecimal InsurAmount;

    /**
     *
     */
    @TableField("controlb")
    @JsonProperty("controlb")
    private String controlb;

    /**
     *
     */
    @TableField("Invoiceno1")
    @JsonProperty("Invoiceno1")
    private String Invoiceno1;

    /**
     *
     */
    @TableField("PackageType")
    @JsonProperty("PackageType")
    private String PackageType;


    /**
     * 已收汇金额
     */
    @JsonProperty("Recamount")
    private BigDecimal Recamount;

    /**
     * 公司简称
     */
    @TableField("conamejc")
    private String conamejc;

    @TableField("InvTakeOverManName")
    @JsonProperty("InvTakeOverManName")
    private String InvTakeOverManName;
    @TableField("FinTakeOverManName")
    @JsonProperty("FinTakeOverManName")
    private String FinTakeOverManName;

    @JsonProperty("employeename")
    private String employeename;

    @TableField("emp_inv")
    @JsonProperty("empInv")
    private String empInv;
    @TableField("emp_settle")
    @JsonProperty("empSettle")
    private String empSettle;

    @JsonProperty("personid")
    private String personid;


    @JsonProperty("empname")
    private String empname;

    @JsonProperty("employeeno")
    private String employeeno;

    @JsonProperty("deptname")
    private String deptname;


    /**
     * 关单匹配
     */
    @JsonProperty("matchflag")
    private String matchflag;


    /**
     * 关单状态
     */
    @JsonProperty("docstatus")
    private String docstatus;









}
