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
 * 进口订单受理商品明细对象 hhyw_empcontractm
 *
 * @author Xsx
 * @date 2025-11-11
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_empcontractm")
public class HhywEmpcontractm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "empordermid", type = IdType.AUTO)
    private Long empOrdermId;

    /**
     * 流水号
     */
    @TableField("serialNo")
    private String serialNo;

    /**
     * 商品ID
     */
    @TableField("pdtid")
    private Long pdtId;

    /**
     * 产品号
     */
    @TableField("pdtno1")
    private String pdtNo1;

    /**
     * 海关编码
     */
    @TableField("pdtcodec")
    private String pdtCodec;

    /**
     * 中文品名
     */
    @TableField("pdtnamec")
    private String pdtNamec;

    /**
     * 英文品名
     */
    @TableField("pdtnamee")
    private String pdtNamee;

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
    private BigDecimal unitPrice;

    /**
     * 数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 金额
     */
    @TableField("subprice")
    private BigDecimal subPrice;

    /**
     * 溢装
     */
    @TableField("overage")
    private BigDecimal overAge;

    /**
     * 短装
     */
    @TableField("shortage")
    private BigDecimal shortAge;

    /**
     * 装运港
     */
    @TableField("portshipping")
    private String portShipping;

    /**
     * 目的港
     */
    @TableField("portdestination")
    private String portDestination;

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
    private String reMark;

    /**
     * 主表关联ID
     */
    @TableField("empordersid")
    private Long empOrdersId;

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
    private BigDecimal unitPricea;

    /**
     * 美元金额
     */
    @TableField("subpricea")
    private BigDecimal subPricea;

    /**
     * 体积
     */
    @TableField("volume")
    private BigDecimal volume;

    /**
     * 毛重
     */
    @TableField("grossweight")
    private BigDecimal grossWeight;

    /**
     * 净重
     */
    @TableField("netweight")
    private BigDecimal netWeight;

    /**
     * 体积单位
     */
    @TableField("volumeuom")
    private String volumeUom;

    /**
     * 重量单位
     */
    @TableField("weightuom")
    private String weightUom;

    /**
     * 增税率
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
     * 到单数量（未确认）
     */
    @TableField("dd_sl1")
    private BigDecimal ddSl1;

    /**
     * 入库数量
     */
    @TableField("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量（未确认）
     */
    @TableField("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 开证数量
     */
    @TableField("kz_sl")
    private BigDecimal kzSl;

    /**
     * 合
     */
    @TableField("emporderno")
    private String empOrderNo;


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
     * 扩展标记1
     */
    @TableField("flag1")
    private Long flag1;

    /**
     * 扩展标记2
     */
    @TableField("flag2")
    private Long flag2;

    /**
     * 扩展标记3
     */
    @TableField("flag3")
    private Long flag3;




}
