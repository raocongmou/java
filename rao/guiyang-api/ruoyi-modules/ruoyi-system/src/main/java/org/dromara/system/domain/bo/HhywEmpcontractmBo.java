package org.dromara.system.domain.bo;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.HhywEmpcontractm;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import lombok.EqualsAndHashCode;
import jakarta.validation.constraints.*;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 进口订单受理商品明细业务对象 hhyw_empcontractm
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@AutoMapper(target = HhywEmpcontractm.class, reverseConvertGenerate = false)
public class HhywEmpcontractmBo extends MyBaseEntity{
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
   // @NotNull(message = "行记录ID不能为空", groups = { EditGroup.class })
    private Long empOrdermId;

    /**
     * 流水号
     */
    //@NotBlank(message = "流水号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String serialNo;

    /**
     * 商品ID
     */
   // @NotNull(message = "商品ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long pdtId;

    /**
     * 产品号
     */
    //@NotBlank(message = "产品号不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtNo1;

    /**
     * 海关编码
     */
   // @NotBlank(message = "海关编码不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtCodec;

    /**
     * 中文品名
     */
   // @NotBlank(message = "中文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtNamec;

    /**
     * 英文品名
     */
   // @NotBlank(message = "英文品名不能为空", groups = { AddGroup.class, EditGroup.class })
    private String pdtNamee;

    /**
     * 规格
     */
   // @NotBlank(message = "规格不能为空", groups = { AddGroup.class, EditGroup.class })
    private String spec;

    /**
     * 单位
     */
    //@NotBlank(message = "单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom;

    /**
     * 单价
     */
   // @NotNull(message = "单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unitPrice;

    /**
     * 数量
     */
   // @NotNull(message = "数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal quantity;

    /**
     * 金额
     */
  //  @NotNull(message = "金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal subPrice;

    /**
     * 溢装
     */
   // @NotNull(message = "溢装不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal overAge;

    /**
     * 短装
     */
   // @NotNull(message = "短装不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal shortAge;

    /**
     * 装运港
     */
   // @NotBlank(message = "装运港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portShipping;

    /**
     * 目的港
     */
   // @NotBlank(message = "目的港不能为空", groups = { AddGroup.class, EditGroup.class })
    private String portDestination;

    /**
     * 开证情况
     */
   // @NotNull(message = "开证情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long kzFlag;

    /**
     * 到单情况
     */
   // @NotNull(message = "到单情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long ddFlag;

    /**
     * 入库情况
     */
   // @NotNull(message = "入库情况不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long rkFlag;

    /**
     * 备注
     */
   // @NotBlank(message = "备注不能为空", groups = { AddGroup.class, EditGroup.class })
    private String reMark;



    /**
     * 包装单位
     */
   // @NotBlank(message = "包装单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String uom1;

    /**
     * 包装转换比
     */
    //@NotNull(message = "包装转换比不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal amountps;

    /**
     * 美元单价
     */
  //  @NotNull(message = "美元单价不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal unitPricea;

    /**
     * 美元金额
     */
   // @NotNull(message = "美元金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal subPricea;

    /**
     * 体积
     */
   // @NotNull(message = "体积不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal volume;

    /**
     * 毛重
     */
    //@NotNull(message = "毛重不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal grossWeight;

    /**
     * 净重
     */
  //  @NotNull(message = "净重不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal netWeight;

    /**
     * 体积单位
     */
   // @NotBlank(message = "体积单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String volumeUom;

    /**
     * 重量单位
     */
  //  @NotBlank(message = "重量单位不能为空", groups = { AddGroup.class, EditGroup.class })
    private String weightUom;

    /**
     * 增税率
     */
   // @NotNull(message = "增税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal atr;

    /**
     * 退税率
     */
   // @NotNull(message = "退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtra;

    /**
     * 关税税率
     */
   // @NotNull(message = "关税税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trcst;

    /**
     * 消费增税率
     */
   // @NotNull(message = "消费增税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal trc;

    /**
     * 消费退税率
     */
  //  @NotNull(message = "消费退税率不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal dtrc;

    /**
     * 件数
     */
  //  @NotNull(message = "件数不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal pieces;

    /**
     * 到单数量
     */
  //  @NotNull(message = "到单数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ddSl;

    /**
     * 到单数量（未确认）
     */
   // @NotNull(message = "到单数量（未确认）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ddSl1;

    /**
     * 入库数量
     */
   // @NotNull(message = "入库数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkSl;

    /**
     * 入库数量（未确认）
     */
   // @NotNull(message = "入库数量（未确认）不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkSl1;

    /**
     * 开证数量
     */
    //@NotNull(message = "开证数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kzSl;

    /**
     * 合
     */
   // @NotBlank(message = "合不能为空", groups = { AddGroup.class, EditGroup.class })
    private String empOrderNo;



    /**
     * 预定数量
     */
   // @NotNull(message = "预定数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydSl;

    /**
     * 预定数量未确认
     */
   // @NotNull(message = "预定数量未确认不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ydSl1;

    /**
     * 补货数量
     */
   // @NotNull(message = "补货数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal bhSl;

    /**
     * 在途数量
     */
   // @NotNull(message = "在途数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal ztSl;

    /**
     * 可预定数量
     */
    //@NotNull(message = "可预定数量不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal kydSl;

    /**
     * 入库金额
     */
    //@NotNull(message = "入库金额不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkAmount;

    /**
     * 入库金额未确认
     */
   // @NotNull(message = "入库金额未确认不能为空", groups = { AddGroup.class, EditGroup.class })
    private BigDecimal rkAmount1;

    /**
     * 订单ID
     */
   // @NotBlank(message = "订单ID不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long empOrdersId;

    /**
     * 扩展标记1
     */
   // @NotNull(message = "扩展标记1不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag1;

    /**
     * 扩展标记2
     */
    //@NotNull(message = "扩展标记2不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag2;

    /**
     * 扩展标记3
     */
    //@NotNull(message = "扩展标记3不能为空", groups = { AddGroup.class, EditGroup.class })
    private Long flag3;

    /**
     * 租户id
     */
    private String tenantId;




}
