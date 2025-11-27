package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 出口单证附加信息对象 ie_Invoices1
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("ie_Invoices1")
public class IeInvoices1 extends MyBaseEntity{



    /**
     * 单证号
     */
    @TableField("InvoiceNo")
    private String InvoiceNo;

    /**
     * 运输公司
     */
    @TableField("ShippLine")
    private String ShippLine;

    @TableField("Contral")
    private String Contral;

    /**
     * 保险加成
     */
    @TableField("InsurPlus")
    private BigDecimal InsurPlus;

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
     * 运费支付方式
     */
    @TableField("Freightfee")
    private String Freightfee;

    /**
     * 运输方式(报关用)
     */
    @TableField("TransTool")
    private String TransTool;

    /**
     * 船名
     */
    @TableField("OutVesselName")
    private String OutVesselName;

    /**
     * 预计海运费
     */
    @TableField("ShippFee")
    private BigDecimal ShippFee;

    /**
     * 运单份数
     */
    @TableField("Blnum")
    private String Blnum;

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
     * 报关单唛头及备注(集装箱号)
     */
    @TableField("OtherChar1")
    private String OtherChar1;

    /**
     * 贸易方式
     */
    @TableField("controlb")
    private String controlb;

    /**
     * 投保金额
     */
    @TableField("InsurAmount")
    private BigDecimal InsurAmount;

    /**
     * 预计运杂费(RMB)
     */
    @TableField("preIncidental")
    private BigDecimal preIncidental;

    /**
     * 国内其他费用(rmb)
     */
    @TableField("ISOtherFee")
    private BigDecimal ISOtherFee;

    /**
     * 溢短装
     */
    @TableField("Shortage")
    private BigDecimal Shortage;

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
    private String isModified;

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


    @TableField("uniqueid")
    private Integer uniqueid;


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
     * 运输公司关联编码
     */
    @TableField("TransCoNo")
    private String TransCoNo;


    /**
     * 实际运费
     */
    @TableField("ShippFee1")
    private BigDecimal ShippFee1;


    /**
     * 实际保费
     */
    @TableField("InsuranceFee")
    private BigDecimal InsuranceFee;

    @TableField("SendConame")
    private String SendConame;
}
