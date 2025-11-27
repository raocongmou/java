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
 * 商品库税率表对象 ie_producttaxrate
 *
 * @author Xsx
 * @date 2025-08-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("ie_producttaxrate")
public class IeProducttaxrate extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pdtrid", type = IdType.AUTO)
    private Long pdtrid;

    /**
     * 商品ID
     */
    @TableField("pdtid")
    private Long pdtid;

    /**
     * 增值税退税率
     */
    @TableField("dtra")
    private BigDecimal dtra;

    /**
     * 消费税退税率
     */
    @TableField("dtrc")
    private BigDecimal dtrc;

    /**
     * 增值税征税率
     */
    @TableField("atr")
    private BigDecimal atr;

    /**
     * 消费税征税率
     */
    @TableField("trc")
    private BigDecimal trc;

    /**
     * 关税税率
     */
    @TableField("trcst")
    private BigDecimal trcst;

    /**
     *
     */
    @TableField("contrl1")
    private String contrl1;

    /**
     *
     */
    @TableField("contrl2")
    private String contrl2;




}
