package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;
import java.util.Date;

/**
 * 单证受理额外信息对象 ie_Invoices1pending
 *
 * @author Xsx
 * @date 2025-08-01
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_Invoices1pending")
public class IeInvoices1pending extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单证号
     */
    @TableId(value = "InvoiceNo", type = IdType.INPUT)
    private String InvoiceNo;

    /**
     * 运输公司
     */
    @TableField("ShippLine")
    private String ShippLine;

    /**
     *
     */
    @TableField("ShippingNo")
    private String ShippingNo;

    /**
     * 保险加成
     */
    @TableField("InsurPlus")
    private BigDecimal InsurPlus;

    /**
     *
     */
    @TableField("ContainerNo")
    private String ContainerNo;

    /**
     *
     */
    @TableField("SealNo")
    private String SealNo;

    /**
     * 运输委托单号
     */
    @TableField("FreightNo")
    private String FreightNo;

    /**
     * 装运人
     */
    @TableField("Shipper")
    private String Shipper;

    /**
     * 收货人
     */
    @TableField("Consignee")
    private String Consignee;

    /**
     * 通知人
     */
    @TableField("Notifyparty")
    private String Notifyparty;

    /**
     *
     */
    @TableField("Agent")
    private String Agent;

    /**
     * 运费支付方式
     */
    @TableField("Freightfee")
    private String Freightfee;

    /**
     *
     */
    @TableField("TransTool")
    private String TransTool;

    /**
     *
     */
    @TableField("ToolCode")
    private String ToolCode;

    /**
     *
     */
    @TableField("PreCarriage")
    private String PreCarriage;

    /**
     * 船名
     */
    @TableField("OutVesselName")
    private String OutVesselName;

    /**
     *
     */
    @TableField("InVesselName")
    private String InVesselName;

    /**
     *
     */
    @TableField("Shippingdate")
    private Date Shippingdate;

    /**
     *
     */
    @TableField("ArriveDate")
    private Date ArriveDate;

    /**
     * 预计海运费
     */
    @TableField("ShippFee")
    private BigDecimal ShippFee;

    /**
     *
     */
    @TableField("BLNo")
    private String BLNo;

    /**
     *
     */
    @TableField("IssuedDate")
    private Date IssuedDate;

    /**
     * 运单份数
     */
    @TableField("Blnum")
    private String Blnum;

    /**
     * 实际运费
     */
    @TableField("ShippFee1")
    private BigDecimal ShippFee1;

    /**
     *
     */
    @TableField("Ladendate")
    private Date Ladendate;

    /**
     * 被保险人
     */
    @TableField("Assured")
    private String Assured;

    /**
     * 预计保费
     */
    @TableField("EstimInsurFee")
    private BigDecimal EstimInsurFee;

    /**
     *
     */
    @TableField("InsurNo")
    private String InsurNo;

    /**
     * 实际保费
     */
    @TableField("InsuranceFee")
    private BigDecimal InsuranceFee;

    /**
     *
     */
    @TableField("InsuranceRate")
    private BigDecimal InsuranceRate;

    /**
     * 保险公司
     */
    @TableField("InsurCoName")
    private String InsurCoName;

    /**
     * 投保联系人
     */
    @TableField("Applicant")
    private String Applicant;

    /**
     * 联系电话
     */
    @TableField("AppTel")
    private String AppTel;

    /**
     *
     */
    @TableField("Insurer")
    private String Insurer;

    /**
     *
     */
    @TableField("InsurTel")
    private String InsurTel;

    /**
     * 赔付地点
     */
    @TableField("ClaimAddr")
    private String ClaimAddr;

    /**
     * 报关单号
     */
    @TableField("RefranceNo")
    private String RefranceNo;

    /**
     * 出口日期
     */
    @TableField("ExportDate")
    private Date ExportDate;

    /**
     * 经营单位
     */
    @TableField("DealCoName")
    private String DealCoName;

    /**
     *
     */
    @TableField("SendConame")
    private String SendConame;

    /**
     * 内部号码
     */
    @TableField("ConfirmNo")
    private String ConfirmNo;

    /**
     * 征收性质
     */
    @TableField("Taxproperty")
    private String Taxproperty;

    /**
     * 许可证号
     */
    @TableField("PermissionNo")
    private String PermissionNo;

    /**
     *
     */
    @TableField("CustOtherFee")
    private BigDecimal CustOtherFee;

    /**
     * 随附单据
     */
    @TableField("Documents")
    private String Documents;

    /**
     * 生产销售单位
     */
    @TableField("Manufactory")
    private String Manufactory;

    /**
     *
     */
    @TableField("ExpCountry")
    private String ExpCountry;

    /**
     *
     */
    @TableField("Custman")
    private String Custman;

    /**
     *
     */
    @TableField("FormARefNo")
    private String FormARefNo;

    /**
     * 商品来源
     */
    @TableField("GoodsFrom")
    private String GoodsFrom;

    /**
     * 出口商品目的地
     */
    @TableField("GoodsTo")
    private String GoodsTo;

    /**
     * 商品出口信息组合
     */
    @TableField("TransMeens")
    private String TransMeens;

    /**
     * 包装费(美国/加拿大发票)
     */
    @TableField("PackingCost")
    private BigDecimal PackingCost;

    /**
     * 其他费用(美国发票)
     */
    @TableField("DomFrghtCharge")
    private BigDecimal DomFrghtCharge;

    /**
     * 国内运费(美国发票)
     */
    @TableField("OtherCost")
    private BigDecimal OtherCost;

    /**
     *
     */
    @TableField("OtherFee1")
    private BigDecimal OtherFee1;

    /**
     *
     */
    @TableField("OtherFee2")
    private BigDecimal OtherFee2;

    /**
     * 报关单唛头及备注(集装箱号)
     */
    @TableField("OtherChar1")
    private String OtherChar1;

    /**
     *
     */
    @TableField("OtherChar2")
    private String OtherChar2;

    /**
     * 贸易方式
     */
    @TableField("Contral")
    private String Contral;

    /**
     *
     */
    @TableField("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @TableField("controlb")
    private String controlb;

    /**
     *
     */
    @TableField("LODdate")
    private Date LODdate;

    /**
     * 投保金额
     */
    @TableField("InsurAmount")
    private BigDecimal InsurAmount;

    /**
     *
     */
    @TableField("TransportNo")
    private String TransportNo;

    /**
     *
     */
    @TableField("MakeOutUnit")
    private String MakeOutUnit;

    /**
     *
     */
    @TableField("Incidental")
    private BigDecimal Incidental;

    /**
     *
     */
    @TableField("FreightCo")
    private String FreightCo;

    /**
     * 预计运杂费(RMB)
     */
    @TableField("preIncidental")
    private BigDecimal preIncidental;

    /**
     *
     */
    @TableField("Feeflag")
    private Long Feeflag;

    /**
     * 运输公司关联编码
     */
    @TableField("TransCoNo")
    private String TransCoNo;

    /**
     *
     */
    @TableField("InsurCoNo")
    private String InsurCoNo;

    /**
     *
     */
    @TableField("FreightCoNo")
    private String FreightCoNo;

    /**
     * 国内其他费用(rmb)
     */
    @TableField("ISOtherFee")
    private BigDecimal ISOtherFee;

    /**
     *
     */
    @TableField("SendDate")
    private Date SendDate;

    /**
     *
     */
    @TableField("SendNo")
    private String SendNo;

    /**
     *
     */
    @TableField("SendCust")
    private String SendCust;

    /**
     *
     */
    @TableField("SendTitle")
    private String SendTitle;

    /**
     *
     */
    @TableField("SendGoods")
    private String SendGoods;

    /**
     *
     */
    @TableField("SendRemark")
    private String SendRemark;

    /**
     *
     */
    @TableField("PayDes")
    private String PayDes;

    /**
     *
     */
    @TableField("InsurDes")
    private String InsurDes;

    /**
     * 溢短装
     */
    @TableField("Shortage")
    private BigDecimal Shortage;

    /**
     *
     */
    @TableField("ExpressCpn")
    private String ExpressCpn;

    /**
     *
     */
    @TableField("SendPaytype")
    private String SendPaytype;

    /**
     * 包装种类
     */
    @TableField("PackageType")
    private String PackageType;

    /**
     * 单证员
     */
    @TableField("billman")
    private String billman;

    /**
     * 是否查验
     */
    @TableField("isChecked")
    private Long isChecked;

    /**
     * 是否改单
     */
    @TableField("isModified")
    private Long isModified;

    /**
     * 查验情况
     */
    @TableField("CheckedDes")
    private String CheckedDes;

    /**
     * 改单情况
     */
    @TableField("ModifiedDes")
    private String ModifiedDes;

    /**
     * 申报日期
     */
    @TableField("sbdate")
    private Date sbdate;

    /**
     * 退单日期
     */
    @TableField("tddate")
    private Date tddate;

    /**
     *
     */
    @TableField("uniqueid")
    private Long uniqueid;


}
