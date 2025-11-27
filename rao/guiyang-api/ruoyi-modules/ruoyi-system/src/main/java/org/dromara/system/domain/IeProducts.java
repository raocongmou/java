package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.bo.IeProducttaxrateBo;

import java.io.Serial;

/**
 * 商品库对象 IE_ProductS
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("IE_ProductS")
public class IeProducts extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "PdtID", type = IdType.AUTO)
    private Long PdtID;

    /**
     * 公司商品号
     */
    @TableField("PdtNo1")
    private String PdtNo1;

    /**
     *
     */
    @TableField("DateStart")
    private Date DateStart;

    /**
     *
     */
    @TableField("Barcode")
    private String Barcode;

    /**
     * 商品英文名
     */
    @TableField("PdtNameE")
    private String PdtNameE;

    /**
     * 商品中文名
     */
    @TableField("PdtNameC")
    private String PdtNameC;

    /**
     * 商品规格英文
     */
    @TableField("SpecificationE")
    private String SpecificationE;

    /**
     * 商品规格中文
     */
    @TableField("SpecificationC")
    private String SpecificationC;

    /**
     *
     */
    @TableField("DescriptionE")
    private String DescriptionE;

    /**
     *
     */
    @TableField("DescriptionC")
    private String DescriptionC;

    /**
     *
     */
    @TableField("PackDescriptionE")
    private String PackDescriptionE;

    /**
     *
     */
    @TableField("PackDescriptionC")
    private String PackDescriptionC;

    /**
     *
     */
    @TableField("PackTypeE")
    private String PackTypeE;

    /**
     *
     */
    @TableField("PackTypeC")
    private String PackTypeC;

    /**
     *
     */
    @TableField("LabelTypeE")
    private String LabelTypeE;

    /**
     *
     */
    @TableField("LabelTypeC")
    private String LabelTypeC;

    /**
     *
     */
    @TableField("ProdLineC")
    private String ProdLineC;

    /**
     *
     */
    @TableField("ProdGroupC")
    private String ProdGroupC;

    /**
     *
     */
    @TableField("ProdClassC")
    private String ProdClassC;

    /**
     *
     */
    @TableField("ProdTypeC")
    private String ProdTypeC;

    /**
     *
     */
    @TableField("ProdstyleC")
    private String ProdstyleC;

    /**
     *
     */
    @TableField("PdtcodeC")
    private String PdtcodeC;

    /**
     *
     */
    @TableField("PdtcodeE")
    private String PdtcodeE;

    /**
     * 销售单位
     */
    @TableField("UOM")
    private String UOM;

    /**
     * 销售单位数量/包装单位
     */
    @TableField("AmountPs")
    private BigDecimal AmountPs;

    /**
     * 包装单位
     */
    @TableField("UOM1")
    private String UOM1;

    /**
     *
     */
    @TableField("UnitSTDPrice")
    private BigDecimal UnitSTDPrice;

    /**
     *
     */
    @TableField("UnitSTDCost")
    private BigDecimal UnitSTDCost;

    /**
     *
     */
    @TableField("UnitPriceM")
    private BigDecimal UnitPriceM;

    /**
     *
     */
    @TableField("UnitCostM")
    private BigDecimal UnitCostM;

    /**
     *
     */
    @TableField("WareLocationM")
    private Long WareLocationM;

    /**
     *
     */
    @TableField("GrossWeight")
    private BigDecimal GrossWeight;

    /**
     *
     */
    @TableField("NetWeight")
    private BigDecimal NetWeight;

    /**
     *
     */
    @TableField("WeightUOM")
    private String WeightUOM;

    /**
     *
     */
    @TableField("Length")
    private BigDecimal Length;

    /**
     *
     */
    @TableField("Width")
    private BigDecimal Width;

    /**
     *
     */
    @TableField("Height")
    private BigDecimal Height;

    /**
     *
     */
    @TableField("MeasureUOM")
    private String MeasureUOM;

    /**
     *
     */
    @TableField("Volume")
    private BigDecimal Volume;

    /**
     *
     */
    @TableField("VolumeUOM")
    private String VolumeUOM;

    /**
     * 录入人ID
     */
    @TableField("Empid")
    private Long Empid;

    /**
     *
     */
    @TableField("AcctMgmCode")
    private Long AcctMgmCode;

    /**
     * 管理员ID
     */
    @TableField("Mngid")
    private Long Mngid;

    /**
     *
     */
    @TableField("MngDate")
    private Date MngDate;

    /**
     *
     */
    @TableField("MngFlag")
    private String MngFlag;

    /**
     *
     */
    @TableField("QuaAssE")
    private String QuaAssE;

    /**
     *
     */
    @TableField("QuaAssC")
    private String QuaAssC;

    /**
     * 业务员ID
     */
    @TableField("EmployeeID")
    private Long EmployeeID;

    /**
     *
     */
    @TableField("Control1")
    private String Control1;

    /**
     *
     */
    @TableField("Control2")
    private String Control2;

    /**
     *
     */
    @TableField("Control3")
    private Long Control3;

    /**
     *
     */
    @TableField("ColorC")
    private String ColorC;

    /**
     *
     */
    @TableField("remark")
    private String remark;

    /**
     *
     */
    @TableField("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @TableField("AcctPdt")
    private String AcctPdt;

    /**
     * 出口进口商品
     */
    @TableField("ImpExp")
    private String ImpExp;

    /**
     *
     */
    @TableField("PdtCtlg")
    private String PdtCtlg;

    /**
     *
     */
    @TableField("ImportantPdt")
    private String ImportantPdt;

    /**
     *
     */
    @TableField("PackColor")
    private String PackColor;

    /**
     *
     */
    @TableField("WeightRate")
    private BigDecimal WeightRate;

    /**
     *
     */
    @TableField("VolumeRate")
    private BigDecimal VolumeRate;

    /**
     *
     */
    @TableField("LengthRate")
    private BigDecimal LengthRate;

    /**
     *
     */
    @TableField("LicensNo")
    private String LicensNo;

    /**
     *
     */
    @TableField("ValidDate")
    private String ValidDate;

    /**
     *
     */
    @TableField("QualityDesC")
    private String QualityDesC;

    /**
     *
     */
    @TableField("QualityDesE")
    private String QualityDesE;

    /**
     *
     */
    @TableField("shareflag")
    private String shareflag;

    /**
     * 部门ID
     */
    @TableField("DeptId")
    private Long DeptId;

    /**
     *
     */
    @TableField("groupid")
    private Long groupid;

    /**
     *
     */
    @TableField("Cmpsflag")
    private String Cmpsflag;

    /**
     *
     */
    @TableField("Cmpsprnt")
    private String Cmpsprnt;

    /**
     * 注销
     */
    @TableField("UseFlag")
    private String UseFlag;

    /**
     *
     */
    @TableField("Purchasetype")
    private String Purchasetype;

    /**
     * 税率
     */
    @TableField(exist = false)
    private IeProducttaxrateBo taxRate;


    /**
     * 税率
     */
    @TableField(exist = false)
    private BigDecimal atr, dtra, trc, trcst, dtrc;

    /**
     * 业务员名称
     */
    @TableField(exist = false)
    private String employeename, deptname, empname;



}
