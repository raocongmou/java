package org.dromara.system.domain.bo;

import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.IeInvoices1;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 出口单证附加信息业务对象 ie_Invoices1
 *
 * @author Xsx
 * @date 2025-01-07
 */
@Data
@EqualsAndHashCode(callSuper=true)
@AutoMapper(target = IeInvoices1.class, reverseConvertGenerate = false)
public class IeInvoices1Bo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;
    /**
     * 单证号
     */
    @NotBlank(message = "单证号不能为空", groups = { AddGroup.class})
    private String InvoiceNo;

    /**
     * 运输公司
     */

    private String ShippLine;

    /**
     *
     */

    private String ShippingNo;

    /**
     * 保险加成
     */

    private BigDecimal InsurPlus;

    /**
     *
     */

    private String ContainerNo;

    /**
     *
     */

    private String SealNo;

    /**
     * 运输委托单号
     */

    private String FreightNo;

    /**
     * 装运人
     */

    private String Shipper;

    /**
     * 收货人  Not null
     */
    @NotBlank(message = "收货人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Consignee;

    /**
     * 通知人 Notnull
     */
    @NotBlank(message = "通知人不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Notifyparty;

    /**
     *
     */

    private String Agent;

    /**
     * 运费支付方式  NOt null
     */
    @NotBlank(message = "运费支付方式不能为空", groups = { AddGroup.class, EditGroup.class })
    private String Freightfee;

    /**
     * 运输方式(报关用)
     */

    private String TransTool;

    /**
     *
     */

    private String ToolCode;

    /**
     *
     */

    private String PreCarriage;

    /**
     * 船名
     */

    private String OutVesselName;

    /**
     *
     */

    private String InVesselName;

    /**
     *
     */

    private Date Shippingdate;

    /**
     *
     */

    private Date ArriveDate;

    /**
     * 预计海运费
     */

    private BigDecimal ShippFee;

    /**
     *
     */

    private String BLNo;

    /**
     *
     */

    private Date IssuedDate;

    /**
     * 运单份数
     */

    private String Blnum;

    /**
     *
     */

    private BigDecimal ShippFee1;

    /**
     *
     */

    private Date Ladendate;

    /**
     * 被保险人
     */

    private String Assured;

    /**
     * 预计保费
     */

    private BigDecimal EstimInsurFee;

    /**
     *
     */

    private String InsurNo;

    /**
     *
     */

    private BigDecimal InsuranceFee;

    /**
     *
     */

    private BigDecimal InsuranceRate;

    /**
     * 保险公司
     */

    private String InsurCoName;

    /**
     * 投保联系人
     */

    private String Applicant;

    /**
     * 联系电话
     */

    private String AppTel;

    /**
     *
     */

    private String Insurer;

    /**
     *
     */

    private String InsurTel;

    /**
     * 赔付地点
     */

    private String ClaimAddr;

    /**
     * 报关单号
     */

    private String RefranceNo;

    /**
     * 出口日期
     */

    private Date ExportDate;

    /**
     * 经营单位
     */

    private String DealCoName;

    /**
     *
     */

    private String SendConame;

    /**
     * 内部号码
     */

    private String ConfirmNo;

    /**
     * 征收性质
     */

    private String Taxproperty;

    /**
     * 许可证号
     */

    private String PermissionNo;

    /**
     *
     */

    private BigDecimal CustOtherFee;

    /**
     * 随附单据
     */

    private String Documents;

    /**
     * 生产销售单位
     */

    private String Manufactory;

    /**
     *
     */

    private String ExpCountry;

    /**
     *
     */

    private String Custman;

    /**
     *
     */

    private String FormARefNo;

    /**
     *
     */

    private String GoodsFrom;

    /**
     *
     */

    private String GoodsTo;

    /**
     *
     */

    private String TransMeens;

    /**
     * 包装费(美国/加拿大发票)
     */

    private BigDecimal PackingCost;

    /**
     * 其他费用(美国发票)
     */

    private BigDecimal DomFrghtCharge;

    /**
     * 国内运费(美国发票)
     */

    private BigDecimal OtherCost;

    /**
     *
     */

    private BigDecimal OtherFee1;

    /**
     *
     */

    private BigDecimal OtherFee2;

    /**
     * 报关单唛头及备注(集装箱号)
     */

    private String OtherChar1;

    /**
     *
     */

    private String OtherChar2;

    /**
     *
     */

    private String Contral;

    /**
     *
     */

    private String Licensclass;

    /**
     * 贸易方式
     */

    private String controlb;

    /**
     *
     */

    private Date LODdate;

    /**
     * 投保金额
     */

    private BigDecimal InsurAmount;

    /**
     *
     */

    private String TransportNo;

    /**
     *
     */

    private String MakeOutUnit;

    /**
     *
     */

    private BigDecimal Incidental;

    /**
     *
     */

    private String FreightCo;

    /**
     * 预计运杂费(RMB)
     */

    private BigDecimal preIncidental;

    /**
     *
     */

    private Long Feeflag;

    /**
     *
     */

    private String TransCoNo;

    /**
     *
     */

    private String InsurCoNo;

    /**
     *
     */

    private String FreightCoNo;

    /**
     * 国内其他费用(rmb)
     */

    private BigDecimal ISOtherFee;

    /**
     *
     */

    private Date SendDate;

    /**
     *
     */

    private String SendNo;

    /**
     *
     */

    private String SendCust;

    /**
     *
     */

    private String SendTitle;

    /**
     *
     */

    private String SendGoods;

    /**
     *
     */

    private String SendRemark;

    /**
     *
     */

    private String PayDes;

    /**
     *
     */

    private String InsurDes;

    /**
     * 溢短装
     */

    private BigDecimal Shortage;

    /**
     *
     */

    private String ExpressCpn;

    /**
     *
     */

    private String SendPaytype;

    /**
     * 包装种类 Not null
     */
    @NotBlank(message = "包装种类不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PackageType;

    /**
     * 单证员
     */

    private String billman;

    /**
     * 是否查验
     */

    private Long isChecked;

    /**
     * 是否改单
     */

    private String isModified;

    /**
     * 查验情况
     */

    private String CheckedDes;

    /**
     * 改单情况
     */

    private String ModifiedDes;

    /**
     * 申报日期
     */

    private Date sbdate;

    /**
     * 退单日期
     */

    private Date tddate;

    @NotNull(message = "主键不能为空", groups = { EditGroup.class })
    private Integer uniqueid;


}
