package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.math.BigDecimal;

import java.io.Serial;

/**
 * 国内采购合同-商品清单对象 IE_POProductM
 *
 * @author Xsx
 * @date 2025-01-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
@TableName("IE_POProductM")
public class IePoproductm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "POProductID")
    private Long POProductID;

    /**
     * 采购合同号
     */
    @TableField("PONo")
    private String PONo;

    /**
     * 公司商品号
     */
    @TableField("PdtNo1")
    private String PdtNo1;

    /**
     * 商品名称
     */
    @TableField("ProdName")
    private String ProdName;

    /**
     * 规格
     */
    @TableField("Specification")
    private String Specification;

    /**
     * 销售单位
     */
    @TableField("UOM")
    private String UOM;

    /**
     * 单价
     */
    @TableField("UnitSTDCost")
    private BigDecimal UnitSTDCost;

    /**
     * 换汇成本
     */
    @TableField("UOM1")
    private String UOM1;

    /**
     * 数量
     */
    @TableField("Quantity")
    private BigDecimal Quantity;

    /**
     * 金额
     */
    @TableField("SubSumValue")
    private BigDecimal SubSumValue;

    /**
     * 序号
     */
    @TableField("VprodId")
    private Long VprodId;

    /**
     * 退税率
     */
    @TableField("DTRA")
    private BigDecimal DTRA;

    /**
     * 增税率
     */
    @TableField("ATR")
    private BigDecimal ATR;

    /**
     * 商品属性1
     */
    @TableField("RefNo1")
    private String RefNo1;

    /**
     * 商品属性2
     */
    @TableField("RefNo2")
    private String RefNo2;

    /**
     * 合同号
     */
    @TableField("ContractNo")
    private String ContractNo;

    /**
     * 出口定单号
     */
    @TableField("OrderNo")
    private String OrderNo;

    /**
     * 应开票金额
     */
    @TableField("bgybamount")
    private BigDecimal bgybamount;

    /**
     * 报关美金
     */
    @TableField("bgusdamount")
    private BigDecimal bgusdamount;

    /**
     * 买断价
     */
    @TableField("jsrate")
    private BigDecimal jsrate;


    /**
     * 差额
     */
    @TableField("Piece")
    private BigDecimal Piece;

    @TableField("CmpsPrnt")
    private String CmpsPrnt;


    /**
     * 体积单位
     */
    @TableField("VolumeUOM")
    private String VolumeUOM;

    /**
     * 重量单位
     */
    @TableField("WeightUOM")
    private String WeightUOM;

    @TableField("OrderSId")
    private Long OrderSId;

    @TableField("pdtcodec")
    private String pdtcodec;

    @TableField("SubSumValueS")
    private BigDecimal SubSumValueS;


}
