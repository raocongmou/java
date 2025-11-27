package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 商品明细对象 hhyw_impcontractm
 *
 * @author Xsx
 * @date 2025-08-22
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impcontractm")
public class HhywImpcontractm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品iD
     */
    @TableField("pdtid")
    private Long pdtid;

    /**
     * 产品号
     */
    @TableField("pdtno1")
    private String pdtno1;

    /**
     * 海关编码
     */
    @TableField("pdtcodec")
    private String pdtcodec;

    /**
     * 中文品名
     */
    @TableField("pdtnamec")
    private String pdtnamec;

    /**
     * 英文品名
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 规格
     */
    @TableField("spec")
    private String spec;

    /**
     * 单位
     */
    @TableField("uom")
    private String uom;

    /**
     * 单价
     */
    @TableField("unitprice")
    private BigDecimal unitprice;

    /**
     * 数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 金额
     */
    @TableField("subprice")
    private BigDecimal subprice;

    /**
     * 溢装
     */
    @TableField("overage")
    private BigDecimal overage;

    /**
     * 短装
     */
    @TableField("shortage")
    private BigDecimal shortage;

    /**
     * 装运港
     */
    @TableField("portshipping")
    private String portshipping;

    /**
     * 目的港
     */
    @TableField("portdestination")
    private String portdestination;

    /**
     * 开证情况
     */
    @TableField("kz_flag")
    private Long kzFlag;

    /**
     * 到单情况
     */
    @TableField("dd_flag")
    private Long ddFlag;

    /**
     * 入库情况
     */
    @TableField("rk_flag")
    private Long rkFlag;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 行记录ID
     */
    @TableId(value = "ordermid", type = IdType.AUTO)
    private Long ordermid;

    /**
     * 主表关联ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 包装单位
     */
    @TableField("uom1")
    private String uom1;

    /**
     * 包装转换比
     */
    @TableField("amountps")
    private BigDecimal amountps;

    /**
     * 美元单价
     */
    @TableField("unitpricea")
    private BigDecimal unitpricea;

    /**
     * 美元金额
     */
    @TableField("subpricea")
    private BigDecimal subpricea;

    /**
     * 体积
     */
    @TableField("volume")
    private BigDecimal volume;

    /**
     * 毛重
     */
    @TableField("grossweight")
    private BigDecimal grossweight;

    /**
     * 净重
     */
    @TableField("netweight")
    private BigDecimal netweight;

    /**
     * 体积单位
     */
    @TableField("volumeuom")
    private String volumeuom;

    /**
     * 重量单位
     */
    @TableField("weightuom")
    private String weightuom;

    /**
     * 增税率，
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 退税率
     */
    @TableField("dtra")
    private BigDecimal dtra;

    /**
     * 关税税率
     */
    @TableField("trcst")
    private BigDecimal trcst;

    /**
     * 消费增税率
     */
    @TableField("trc")
    private BigDecimal trc;

    /**
     * 消费退税率
     */
    @TableField("dtrc")
    private BigDecimal dtrc;

    /**
     * 件数
     */
    @TableField("pieces")
    private BigDecimal pieces;

    /**
     * 到单数量
     */
    @TableField("dd_sl")
    private BigDecimal ddSl;

    /**
     * 到单数量
     */
    @TableField("dd_sl1")
    private BigDecimal ddSl1;

    /**
     * 入库数量
     */
    @TableField("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量
     */
    @TableField("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 开证数量
     */
    @TableField("kz_sl")
    private BigDecimal kzSl;

    /**
     * 进口定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 审批状态
     */
    @TableField("auditstatus")
    private String auditstatus;

    /**
     * 预定数量
     */
    @TableField("yd_sl")
    private BigDecimal ydSl;

    /**
     * 预定数量未确认
     */
    @TableField("yd_sl1")
    private BigDecimal ydSl1;

    /**
     * 补货数量
     */
    @TableField("bh_sl")
    private BigDecimal bhSl;

    /**
     * 在途数量
     */
    @TableField("zt_sl")
    private BigDecimal ztSl;

    /**
     * 可预定数量
     */
    @TableField("kyd_sl")
    private BigDecimal kydSl;

    /**
     * 入库金额
     */
    @TableField("rk_amount")
    private BigDecimal rkAmount;

    /**
     * 入库金额未确认
     */
    @TableField("rk_amount1")
    private BigDecimal rkAmount1;

    /**
     * 扩展标记
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展标记
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 扩展标记
     */
    @TableField("flag3")
    private Long flag3;
}
