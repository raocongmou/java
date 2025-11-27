package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeInvoices1;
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
 * 出口单证附加信息视图对象 ie_Invoices1
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeInvoices1.class)
public class IeInvoices1Vo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 单证号
     */
    @ExcelProperty(value = "单证号")
    @JsonProperty("InvoiceNo")
    private String InvoiceNo;

    /**
     * 运输公司
     */
    @ExcelProperty(value = "运输公司")
    @JsonProperty("ShippLine")
    private String ShippLine;

    /**
     * 保险加成
     */
    @ExcelProperty(value = "保险加成")
    @JsonProperty("InsurPlus")
    private BigDecimal InsurPlus;

    /**
     * 运输委托单号
     */
    @ExcelProperty(value = "运输委托单号")
    @JsonProperty("FreightNo")
    private String FreightNo;

    /**
     * 装运人
     */
    @ExcelProperty(value = "装运人")
    @JsonProperty("Shipper")
    private String Shipper;

    /**
     * 收货人
     */
    @ExcelProperty(value = "收货人")
    @JsonProperty("Consignee")
    private String Consignee;

    /**
     * 通知人
     */
    @ExcelProperty(value = "通知人")
    @JsonProperty("Notifyparty")
    private String Notifyparty;

    /**
     * 运费支付方式
     */
    @ExcelProperty(value = "运费支付方式")
    @JsonProperty("Freightfee")
    private String Freightfee;

    /**
     * 运输方式(报关用)
     */
    @ExcelProperty(value = "运输方式(报关用)")
    @JsonProperty("TransTool")
    private String TransTool;

    /**
     * 船名
     */
    @ExcelProperty(value = "船名")
    @JsonProperty("OutVesselName")
    private String OutVesselName;

    /**
     * 预计海运费
     */
    @ExcelProperty(value = "预计海运费")
    @JsonProperty("ShippFee")
    private BigDecimal ShippFee;

    /**
     * 运单份数
     */
    @ExcelProperty(value = "运单份数")
    @JsonProperty("Blnum")
    private String Blnum;

    /**
     * 被保险人
     */
    @ExcelProperty(value = "被保险人")
    @JsonProperty("Assured")
    private String Assured;

    /**
     * 预计保费
     */
    @ExcelProperty(value = "预计保费")
    @JsonProperty("EstimInsurFee")
    private BigDecimal EstimInsurFee;

    /**
     * 保险公司
     */
    @ExcelProperty(value = "保险公司")
    @JsonProperty("InsurCoName")
    private String InsurCoName;

    /**
     * 投保联系人
     */
    @ExcelProperty(value = "投保联系人")
    @JsonProperty("Applicant")
    private String Applicant;

    /**
     * 联系电话
     */
    @ExcelProperty(value = "联系电话")
    @JsonProperty("AppTel")
    private String AppTel;

    /**
     * 赔付地点
     */
    @ExcelProperty(value = "赔付地点")
    @JsonProperty("ClaimAddr")
    private String ClaimAddr;

    /**
     * 报关单号
     */
    @ExcelProperty(value = "报关单号")
    @JsonProperty("RefranceNo")
    private String RefranceNo;

    /**
     * 出口日期
     */
    @ExcelProperty(value = "出口日期")
    @JsonProperty("ExportDate")
    private Date ExportDate;

    private String exportDateText;

    /**
     * 经营单位
     */
    @ExcelProperty(value = "经营单位")
    @JsonProperty("DealCoName")
    private String DealCoName;

    /**
     * 内部号码
     */
    @ExcelProperty(value = "内部号码")
    @JsonProperty("ConfirmNo")
    private String ConfirmNo;

    /**
     * 征收性质
     */
    @ExcelProperty(value = "征收性质")
    @JsonProperty("Taxproperty")
    private String Taxproperty;

    /**
     * 许可证号
     */
    @ExcelProperty(value = "许可证号")
    @JsonProperty("PermissionNo")
    private String PermissionNo;

    /**
     * 随附单据
     */
    @ExcelProperty(value = "随附单据")
    @JsonProperty("Documents")
    private String Documents;

    /**
     * 生产销售单位
     */
    @ExcelProperty(value = "生产销售单位")
    @JsonProperty("Manufactory")
    private String Manufactory;

    /**
     * 包装费(美国/加拿大发票)
     */
    @ExcelProperty(value = "包装费(美国/加拿大发票)")
    @JsonProperty("PackingCost")
    private BigDecimal PackingCost;

    /**
     * 其他费用(美国发票)
     */
    @ExcelProperty(value = "其他费用(美国发票)")
    @JsonProperty("DomFrghtCharge")
    private BigDecimal DomFrghtCharge;

    /**
     * 国内运费(美国发票)
     */
    @ExcelProperty(value = "国内运费(美国发票)")
    @JsonProperty("OtherCost")
    private BigDecimal OtherCost;

    /**
     * 报关单唛头及备注(集装箱号)
     */
    @ExcelProperty(value = "报关单唛头及备注(集装箱号)")
    @JsonProperty("OtherChar1")
    private String OtherChar1;

    /**
     * 贸易方式
     */
    @ExcelProperty(value = "贸易方式")
    @JsonProperty("controlb")
    private String controlb;

    /**
     * 投保金额
     */
    @ExcelProperty(value = "投保金额")
    @JsonProperty("InsurAmount")
    private BigDecimal InsurAmount;

    /**
     * 预计运杂费(RMB)
     */
    @ExcelProperty(value = "预计运杂费(RMB)")
    @JsonProperty("preIncidental")
    private BigDecimal preIncidental;

    public String getPreIncidentalF() {
        if (ObjectUtil.isEmpty(preIncidental)){
            return "0.00";
        }
        return NumberUtil.decimalFormat("###,##.00",preIncidental);
    }

    private String preIncidentalF;



    /**
     * 国内其他费用(rmb)
     */
    @ExcelProperty(value = "国内其他费用(rmb)")
    @JsonProperty("ISOtherFee")
    private BigDecimal ISOtherFee;

    /**
     * 溢短装
     */
    @ExcelProperty(value = "溢短装")
    @JsonProperty("Shortage")
    private BigDecimal Shortage;

    /**
     * 包装种类
     */
    @ExcelProperty(value = "包装种类")
    @JsonProperty("PackageType")
    private String PackageType;

    /**
     * 单证员
     */
    @ExcelProperty(value = "单证员")
    @JsonProperty("billman")
    private String billman;

    /**
     * 是否查验
     */
    @ExcelProperty(value = "是否查验")
    @JsonProperty("isChecked")
    private String isChecked;

    /**
     * 是否改单
     */
    @ExcelProperty(value = "是否改单")
    @JsonProperty("isModified")
    private String isModified;

    /**
     * 查验情况
     */
    @ExcelProperty(value = "查验情况")
    @JsonProperty("CheckedDes")
    private String CheckedDes;

    /**
     * 改单情况
     */
    @ExcelProperty(value = "改单情况")
    @JsonProperty("ModifiedDes")
    private String ModifiedDes;

    /**
     * 申报日期
     */
    @ExcelProperty(value = "申报日期")
    @JsonProperty("sbdate")
    private Date sbdate;

    private String sbdateText;

    /**
     * 退单日期
     */
    @ExcelProperty(value = "退单日期")
    @JsonProperty("tddate")
    private Date tddate;


    /**
     * 商品来源
     */
    @JsonProperty("GoodsFrom")
    private String GoodsFrom;

    /**
     * 出口商品目的地
     */
    @JsonProperty("GoodsTo")
    private String GoodsTo;

    /**
     * 商品出口信息组合
     */
    @JsonProperty("TransMeens")
    private String TransMeens;
    /**
     *
     */
    @JsonProperty("SendConame")
    private String SendConame;


}
