package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 汇率对象 Acct_ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("kingbase")
@TableName("Acct_ExchangeRate")
public class AcctExchangerate extends MyBaseEntity{

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "pkid", type = IdType.AUTO)
    private Long pkid;

    /**
     * 币符
     */
    @TableField("currencycode")
    private String currencycode;

    /**
     * 日期
     */
    @TableField("ratedate")
    private Date ratedate;

    /**
     * 现汇买入价
     */
    @TableField("rateforrmb1")
    private BigDecimal rateforrmb1;

    /**
     * 现汇卖出价
     */
    @TableField("rateforrmb3")
    private BigDecimal rateforrmb3;

    /**
     * 美元兑本币种买入汇率
     */
    @TableField("rateforusd1")
    private BigDecimal rateforusd1;

    /**
     * 美元兑本币种卖出汇率
     */
    @TableField("rateforusd2")
    private BigDecimal rateforusd2;

    /**
     * 录入日期
     */
    @TableField("inputdate")
    private Date inputdate;

    /**
     * 是否是最新记录
     */
    @TableField("is_latest")
    private Integer isLatest;

    /**
     * 发布时间
     */
    @TableField("release_time")
    private Date releaseTime;


}
