package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;

import java.math.BigDecimal;
import java.util.Date;

import java.io.Serial;

/**
 * 商品明细表对象 hhyw_impnoticm
 *
 * @author Xsx
 * @date 2025-08-26
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impnoticm")
public class HhywImpnoticm extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 商品iD
     */
    @TableField("pdtid")
    private String pdtid;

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
     * 美元单价
     */
    @TableField("unitpricea")
    private BigDecimal unitpricea;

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
     * 美元金额
     */
    @TableField("subpricea")
    private BigDecimal subpricea;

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
    private String kzFlag;

    /**
     * 到单情况
     */
    @TableField("dd_flag")
    private String ddFlag;

    /**
     * 入库情况
     */
    @TableField("rk_flag")
    private String rkFlag;

    /**
     * 备注
     */
    @TableField("comment")
    private String comment;

    /**
     * 行记录ID
     */
    @TableId(value = "impnoticmid", type = IdType.AUTO)
    private Long impnoticmid;

    /**
     * 主表ID
     */
    @TableField("impnoticsid")
    private Long impnoticsid;

    /**
     * 包装转换比
     */
    @TableField("amountps")
    private BigDecimal amountps;

    /**
     * 包装单位
     */
    @TableField("uom1")
    private String uom1;

    /**
     * 件数
     */
    @TableField("pieces")
    private BigDecimal pieces;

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
     * 单据标识编码
     */
    @TableField("objectno")
    private String objectno;

    /**
     * 增值税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 消费税率
     */
    @TableField("trc")
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @TableField("trcst")
    private BigDecimal trcst;

    /**
     * 增值税
     */
    @TableField("atramount")
    private BigDecimal atramount;

    /**
     * 消费税率
     */
    @TableField("trcamount")
    private BigDecimal trcamount;

    /**
     * 关税税率
     */
    @TableField("trcstamount")
    private BigDecimal trcstamount;

    /**
     * 税额
     */
    @TableField("taxamount")
    private BigDecimal taxamount;

    /**
     * 装船期
     */
    @TableField("shippingdate")
    private Date shippingdate;

    /**
     * 进口定单ID
     */
    @TableField("impordersid")
    private Long impordersid;

    /**
     * 进口定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 进口定单商品关联ID
     */
    @TableField("ordermid")
    private Long ordermid;

    /**
     * 不含税成本
     */
    @TableField("bhsdj")
    private BigDecimal bhsdj;

    /**
     * 含税成本
     */
    @TableField("hsdj")
    private BigDecimal hsdj;

    /**
     * 入库数量
     */
    @TableField("rk_sl")
    private BigDecimal rkSl;

    /**
     * 入库数量未确认
     */
    @TableField("rk_sl1")
    private BigDecimal rkSl1;

    /**
     * 可入库数量
     */
    @TableField("krk_sl")
    private BigDecimal krkSl;

    /**
     * 扩展标记
     */
    @TableField("flag1")
    private String flag1;

    /**
     * 扩展标记
     */
    @TableField("flag2")
    private String flag2;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;



}
