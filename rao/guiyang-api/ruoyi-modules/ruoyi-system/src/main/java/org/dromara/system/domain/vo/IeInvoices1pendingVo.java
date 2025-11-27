package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IeInvoices1pending;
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
 * 单证受理额外信息视图对象 ie_Invoices1pending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoices1pending.class)
public class IeInvoices1pendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShippLine")
    private String ShippLine;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShippingNo")
    private String ShippingNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurPlus")
    private BigDecimal InsurPlus;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ContainerNo")
    private String ContainerNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SealNo")
    private String SealNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FreightNo")
    private String FreightNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Shipper")
    private String Shipper;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Consignee")
    private String Consignee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Notifyparty")
    private String Notifyparty;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Agent")
    private String Agent;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Freightfee")
    private String Freightfee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TransTool")
    private String TransTool;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ToolCode")
    private String ToolCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PreCarriage")
    private String PreCarriage;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OutVesselName")
    private String OutVesselName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InVesselName")
    private String InVesselName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Shippingdate")
    private Date Shippingdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ArriveDate")
    private Date ArriveDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShippFee")
    private BigDecimal ShippFee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("BLNo")
    private String BLNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("IssuedDate")
    private Date IssuedDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Blnum")
    private String Blnum;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ShippFee1")
    private BigDecimal ShippFee1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Ladendate")
    private Date Ladendate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Assured")
    private String Assured;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("EstimInsurFee")
    private BigDecimal EstimInsurFee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurNo")
    private String InsurNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsuranceFee")
    private BigDecimal InsuranceFee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsuranceRate")
    private BigDecimal InsuranceRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurCoName")
    private String InsurCoName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Applicant")
    private String Applicant;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("AppTel")
    private String AppTel;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Insurer")
    private String Insurer;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurTel")
    private String InsurTel;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ClaimAddr")
    private String ClaimAddr;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("RefranceNo")
    private String RefranceNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExportDate")
    private Date ExportDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DealCoName")
    private String DealCoName;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendConame")
    private String SendConame;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ConfirmNo")
    private String ConfirmNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Taxproperty")
    private String Taxproperty;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PermissionNo")
    private String PermissionNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CustOtherFee")
    private BigDecimal CustOtherFee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Documents")
    private String Documents;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Manufactory")
    private String Manufactory;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExpCountry")
    private String ExpCountry;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Custman")
    private String Custman;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FormARefNo")
    private String FormARefNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("GoodsFrom")
    private String GoodsFrom;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("GoodsTo")
    private String GoodsTo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TransMeens")
    private String TransMeens;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PackingCost")
    private BigDecimal PackingCost;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("DomFrghtCharge")
    private BigDecimal DomFrghtCharge;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OtherCost")
    private BigDecimal OtherCost;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OtherFee1")
    private BigDecimal OtherFee1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OtherFee2")
    private BigDecimal OtherFee2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OtherChar1")
    private String OtherChar1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("OtherChar2")
    private String OtherChar2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Contral")
    private String Contral;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("controlb")
    private String controlb;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("LODdate")
    private Date LODdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurAmount")
    private BigDecimal InsurAmount;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TransportNo")
    private String TransportNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("MakeOutUnit")
    private String MakeOutUnit;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Incidental")
    private BigDecimal Incidental;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FreightCo")
    private String FreightCo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("preIncidental")
    private BigDecimal preIncidental;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Feeflag")
    private Long Feeflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("TransCoNo")
    private String TransCoNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurCoNo")
    private String InsurCoNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("FreightCoNo")
    private String FreightCoNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ISOtherFee")
    private BigDecimal ISOtherFee;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendDate")
    private Date SendDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendNo")
    private String SendNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendCust")
    private String SendCust;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendTitle")
    private String SendTitle;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendGoods")
    private String SendGoods;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendRemark")
    private String SendRemark;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PayDes")
    private String PayDes;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("InsurDes")
    private String InsurDes;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("Shortage")
    private BigDecimal Shortage;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ExpressCpn")
    private String ExpressCpn;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("SendPaytype")
    private String SendPaytype;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("PackageType")
    private String PackageType;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("billman")
    private String billman;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("isChecked")
    private Long isChecked;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("isModified")
    private Long isModified;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("CheckedDes")
    private String CheckedDes;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ModifiedDes")
    private String ModifiedDes;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("sbdate")
    private Date sbdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("tddate")
    private Date tddate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("uniqueid")
    private Long uniqueid;


}
