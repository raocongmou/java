package org.dromara.system.domain;

import io.swagger.v3.oas.models.security.SecurityScheme;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 结算单进口商品表对象 hhyw_impinv_set_pdt
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impinv_set_pdt")
public class HhywImpinvSetPdt extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 主表ID
     */
    @TableField("settleid")
    private Long settleid;

    /**
     * 主表结算单号
     */
    @TableField("settleno")
    private String settleno;

    /**
     * 商品ID
     */
    @TableField("pdtid")
    private Long pdtid;

    /**
     * 商品编码
     */
    @TableField("pdtno1")
    private String pdtno1;

    /**
     * 商品中文名称
     */
    @TableField("pdtname")
    private String pdtname;

    /**
     * 商品英文名称
     */
    @TableField("pdtnamee")
    private String pdtnamee;

    /**
     * 商品规格
     */
    @TableField("spec")
    private String spec;

    /**
     * 单位
     */
    @TableField("uom")
    private String uom;

    /**
     * 数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

    /**
     * 单价
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 金额
     */
    @TableField("amount")
    private BigDecimal amount;

    /**
     * 进口定单号
     */
    @TableField("orderno")
    private String orderno;

    /**
     * 进口定单明细ID
     */
    @TableField("ordermid")
    private Integer ordermid;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 增税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 预留
     */
    @TableField("flag1")
    private Integer flag1;

    /**
     * 系统日期
     */
    @TableField("sysdate")
    private Date sysdate;




}
