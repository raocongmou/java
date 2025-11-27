package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeProducts;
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
 * 商品库视图对象 IE_ProductS
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeProducts.class)
public class IeProductsVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键 ")
    @JsonProperty("PdtID")
    private Long PdtID;

    /**
     * 公司商品号
     */
    @ExcelProperty(value = "公司商品号")
    @JsonProperty("PdtNo1")
    private String PdtNo1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DateStart")
    private Date DateStart;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Barcode")
    private String Barcode;

    /**
     * 商品英文名
     */
    @ExcelProperty(value = "商品英文名")
    @JsonProperty("PdtNameE")
    private String PdtNameE;

    /**
     * 商品中文名
     */
    @ExcelProperty(value = "商品中文名")
    @JsonProperty("PdtNameC")
    private String PdtNameC;

    /**
     * 商品规格英文
     */
    @ExcelProperty(value = "商品规格英文")
    @JsonProperty("SpecificationE")
    private String SpecificationE;

    /**
     * 商品规格中文
     */
    @ExcelProperty(value = "商品规格中文")
    @JsonProperty("SpecificationC")
    private String SpecificationC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DescriptionE")
    private String DescriptionE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DescriptionC")
    private String DescriptionC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PackDescriptionE")
    private String PackDescriptionE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PackDescriptionC")
    private String PackDescriptionC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PackTypeE")
    private String PackTypeE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PackTypeC")
    private String PackTypeC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LabelTypeE")
    private String LabelTypeE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LabelTypeC")
    private String LabelTypeC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ProdLineC")
    private String ProdLineC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ProdGroupC")
    private String ProdGroupC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ProdClassC")
    private String ProdClassC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ProdTypeC")
    private String ProdTypeC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ProdstyleC")
    private String ProdstyleC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PdtcodeC")
    private String PdtcodeC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PdtcodeE")
    private String PdtcodeE;

    /**
     * 销售单位
     */
    @ExcelProperty(value = "销售单位")
    @JsonProperty("UOM")
    private String UOM;

    /**
     * 销售单位数量/包装单位
     */
    @ExcelProperty(value = "销售单位数量/包装单位")
    @JsonProperty("AmountPs")
    private BigDecimal AmountPs;

    /**
     * 包装单位
     */
    @ExcelProperty(value = "包装单位")
    @JsonProperty("UOM1")
    private String UOM1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UnitSTDPrice")
    private BigDecimal UnitSTDPrice;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UnitSTDCost")
    private BigDecimal UnitSTDCost;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UnitPriceM")
    private BigDecimal UnitPriceM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UnitCostM")
    private BigDecimal UnitCostM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WareLocationM")
    private Long WareLocationM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("GrossWeight")
    private BigDecimal GrossWeight;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("NetWeight")
    private BigDecimal NetWeight;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WeightUOM")
    private String WeightUOM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Length")
    private BigDecimal Length;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Width")
    private BigDecimal Width;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Height")
    private BigDecimal Height;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("MeasureUOM")
    private String MeasureUOM;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Volume")
    private BigDecimal Volume;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("VolumeUOM")
    private String VolumeUOM;

    /**
     * 录入人ID
     */
    @ExcelProperty(value = "录入人ID")
    @JsonProperty("Empid")
    private Long Empid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AcctMgmCode")
    private Long AcctMgmCode;

    /**
     * 管理员ID
     */
    @ExcelProperty(value = "管理员ID")
    @JsonProperty("Mngid")
    private Long Mngid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("MngDate")
    private Date MngDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("MngFlag")
    private String MngFlag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("QuaAssE")
    private String QuaAssE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("QuaAssC")
    private String QuaAssC;

    /**
     * 业务员ID
     */
    @ExcelProperty(value = "业务员ID")
    @JsonProperty("EmployeeID")
    private Long EmployeeID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Control1")
    private String Control1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Control2")
    private String Control2;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Control3")
    private Long Control3;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ColorC")
    private String ColorC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("remark")
    private String remark;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Licensclass")
    private String Licensclass;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AcctPdt")
    private String AcctPdt;

    /**
     * 出口进口商品
     */
    @ExcelProperty(value = "出口进口商品")
    @JsonProperty("ImpExp")
    private String ImpExp;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PdtCtlg")
    private String PdtCtlg;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ImportantPdt")
    private String ImportantPdt;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("PackColor")
    private String PackColor;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WeightRate")
    private BigDecimal WeightRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("VolumeRate")
    private BigDecimal VolumeRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LengthRate")
    private BigDecimal LengthRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("LicensNo")
    private String LicensNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ValidDate")
    private String ValidDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("QualityDesC")
    private String QualityDesC;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("QualityDesE")
    private String QualityDesE;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("shareflag")
    private String shareflag;

    /**
     * 部门ID
     */
    @ExcelProperty(value = "部门ID")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("groupid")
    private Long groupid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Cmpsflag")
    private String Cmpsflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Cmpsprnt")
    private String Cmpsprnt;

    /**
     * 注销
     */
    @ExcelProperty(value = "注销")
    @JsonProperty("UseFlag")
    private String UseFlag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Purchasetype")
    private String Purchasetype;

    private IeProducttaxrateVo tax;

    private SysCusHsCodeVo hs;

    // 税率
    @JsonProperty("atr")   private BigDecimal atr;
    @JsonProperty("dtra")  private BigDecimal dtra;
    @JsonProperty("trc")   private BigDecimal trc;
    @JsonProperty("trcst") private BigDecimal trcst;
    @JsonProperty("dtrc")  private BigDecimal dtrc;

    // 人名/部门名
    @JsonProperty("employeename") private String employeename; // 业务员名
    @JsonProperty("deptname")     private String deptname;     // 部门名（业务员所属部门）
    @JsonProperty("empname")      private String empname;
    @JsonProperty("mngname")
    private String mngname;

    private String managername;

    /**
     * 计量英文销售单位
     */
    private String uomvalueEn;

    /**
     * 计量中文销售单位
     */
    private String uomvalue;

    /**
     * 包装单位计量单位
     */
    private String uom1valueEn;

    /**
     * 包装单位中文计量单位
     */
    private String uom1value;

    /**
     * 体积单位
     */
    private  String vuomvalue;

    /**
     * 体积单位英文
     */
    private String vuomvalueEn;

    /**
     * 重量单位
     */
    private String wuomvalue;

    /**
     * 重量单位英文
     */
    private String wuomvalueEn;



}
