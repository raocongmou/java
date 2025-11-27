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

import java.io.Serial;

/**
 * 结算单出入库信息对象 hhyw_impinv_set_ware
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("hhyw_impinv_set_ware")
public class HhywImpinvSetWare extends MyBaseEntity{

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
     * 出入库单字，入或者出
     */
    @TableField("warehsw")
    private String warehsw;

    /**
     * 出入库单号
     */
    @TableField("warehsno")
    private Integer warehsno;

    /**
     * 出库单主表ID
     */
    @TableField("warehsid")
    private Integer warehsid;

    /**
     *  出库单明细ID
     */
    @TableField("warehsmid")
    private Integer warehsmid;

    /**
     * 币种
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @TableField("exchrate")
    private BigDecimal exchrate;

    /**
     * 原币金额
     */
    @TableField("amount1")
    private BigDecimal amount1;

    /**
     * CNY金额
     */
    @TableField("amount2")
    private BigDecimal amount2;

    /**
     * 出入库日期
     */
    @TableField("waredate")
    private Date waredate;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 往来编码
     */
    @TableField("custno")
    private String custno;

    /**
     * 往来名称
     */
    @TableField("custname")
    private String custname;

    /**
     * 仓库编码
     */
    @TableField("warelocno")
    private String warelocno;

    /**
     * 仓库名称
     */
    @TableField("wareloc")
    private String wareloc;

    /**
     * 预留
     */
    @TableField("refno")
    private String refno;

    /**
     * 预留
     */
    @TableField("flag")
    private Long flag;

    /**
     * 系统时间
     */
    @TableField("sysdate")
    private Date sysdate;

    /**
     * 实入库数量
     */
    @TableField("srksl")
    private BigDecimal srksl;

    /**
     * 出入库数量
     */
    @TableField("quantity")
    private BigDecimal quantity;

}
