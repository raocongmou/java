package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.system.domain.IeProducts;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeProducttaxrate;

import java.io.Serial;

/**
 * 商品库业务对象 IE_ProductS
 *
 * @author Xsx
 * @date 2025-08-15
 */
@Data
@AutoMapper(target = IeProducts.class, reverseConvertGenerate = false)
public class IeProductsBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
   @NotNull(message = "主键 不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long PdtID;

    /**
     * 公司商品号
     */
   @NotBlank(message = "公司商品号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtNo1;

    /**
     *
     */
    private Date DateStart;

    /**
     *
     */
    private String Barcode;

    /**
     * 商品英文名
     */
   @NotBlank(message = "商品英文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtNameE;

    /**
     * 商品中文名
     */
   @NotBlank(message = "商品中文名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String PdtNameC;

    /**
     * 商品规格英文
     */
   @NotBlank(message = "商品规格英文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String SpecificationE;

    /**
     * 商品规格中文
     */
   @NotBlank(message = "商品规格中文不能为空", groups = { AddGroup.class, EditGroup.class })
    private String SpecificationC;

    /**
     *
     */
    private String DescriptionE;

    /**
     *
     */
    private String DescriptionC;

    /**
     *
     */
    private String PackDescriptionE;

    /**
     *
     */
    private String PackDescriptionC;

    /**
     *
     */
    private String PackTypeE;

    /**
     *
     */
    private String PackTypeC;

    /**
     *
     */
    private String LabelTypeE;

    /**
     *
     */
    private String LabelTypeC;

    /**
     *
     */
    private String ProdLineC;

    /**
     *
     */
    private String ProdGroupC;

    /**
     *
     */
    private String ProdClassC;

    /**
     *
     */
    private String ProdTypeC;

    /**
     *
     */
    private String ProdstyleC;

    /**
     *
     */
    private String PdtcodeC;

    /**
     *
     */
    private String PdtcodeE;

    /**
     * 销售单位
     */
  @NotBlank(message = "销售单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UOM;

    /**
     * 销售单位数量/包装单位
     */
  @NotNull(message = "销售单位数量/包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal AmountPs;

    /**
     * 包装单位
     */
  @NotBlank(message = "包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UOM1;

    /**
     *
     */
    private BigDecimal UnitSTDPrice;

    /**
     *
     */
    private BigDecimal UnitSTDCost;

    /**
     *
     */
    private BigDecimal UnitPriceM;

    /**
     *
     */
    private BigDecimal UnitCostM;

    /**
     *
     */
    private Long WareLocationM;

    /**
     *
     */
    private BigDecimal GrossWeight;

    /**
     *
     */
    private BigDecimal NetWeight;

    /**
     *
     */
    private String WeightUOM;

    /**
     *
     */
    private BigDecimal Length;

    /**
     *
     */
    private BigDecimal Width;

    /**
     *
     */
    private BigDecimal Height;

    /**
     *
     */
    private String MeasureUOM;

    /**
     *
     */
    private BigDecimal Volume;

    /**
     *
     */
    private String VolumeUOM;

    /**
     * 录入人ID
     */
 @NotNull(message = "录入人ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Empid;

    /**
     *
     */
    private Long AcctMgmCode;

    /**
     * 管理员ID
     */
  @NotNull(message = "管理员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long Mngid;

    /**
     *
     */
    private Date MngDate;

    /**
     *
     */
    private String MngFlag;

    /**
     *
     */
    private String QuaAssE;

    /**
     *
     */
    private String QuaAssC;

    /**
     * 业务员ID
     */
  @NotNull(message = "业务员ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long EmployeeID;

    /**
     *
     */
    private String Control1;

    /**
     *
     */
    private String Control2;

    /**
     *
     */
    private Long Control3;

    /**
     *
     */
    private String ColorC;

    /**
     *
     */
    private String remark;

    /**
     *
     */
    private String Licensclass;

    /**
     *
     */
    private String AcctPdt;

    /**
     * 出口进口商品
     */
   @NotBlank(message = "出口进口商品不能为空", groups = { AddGroup.class, EditGroup.class })
    private String ImpExp;

    /**
     *
     */
    private String PdtCtlg;

    /**
     *
     */
    private String ImportantPdt;

    /**
     *
     */
    private String PackColor;

    /**
     *
     */
    private BigDecimal WeightRate;

    /**
     *
     */
    private BigDecimal VolumeRate;

    /**
     *
     */
    private BigDecimal LengthRate;

    /**
     *
     */
    private String LicensNo;

    /**
     *
     */
    private String ValidDate;

    /**
     *
     */
    private String QualityDesC;

    /**
     *
     */
    private String QualityDesE;

    /**
     *
     */
    private String shareflag;

    /**
     * 部门ID
     */
    @NotNull(message = "部门ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long DeptId;

    /**
     *
     */
    private Long groupid;

    /**
     *
     */
    private String Cmpsflag;

    /**
     *
     */
    private String Cmpsprnt;

    /**
     * 注销
     */
   @NotBlank(message = "注销不能为空", groups = { AddGroup.class, EditGroup.class })
    private String UseFlag;

    /**
     *
     */
    private String Purchasetype;

    /**
     * 税率
     */

    private IeProducttaxrateBo taxRate;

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


}
