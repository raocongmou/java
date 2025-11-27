package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 币种对象 Acct_CurrencyCode
 *
 * @author Xsx
 * @date 2025-01-02
 */
@Data
@DS("kingbase")
@TableName("Acct_CurrencyCode")
public class AcctCurrencycode {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 币符
     */
    @TableField(value = "currencycode")
    private String currencycode;

    /**
     * 符号
     */
    @TableField(value = "currencysym")
    private String currencysym;

    /**
     * 中文名称
     */
    @TableField(value = "currencyname")
    private String currencyname;

    /**
     * 英文名称
     */
    @TableField(value = "currencyname_e")
    private String currencynameE;

    /**
     * 类型（0：普通币种；1：统计比；2：本位币）
     */
    @TableField(value = "jiz")
    private String jiz;

    /**
     * 兑换单位
     */
    @TableField(value = "currencyunit")
    private Long currencyunit;

    /**
     * 主键
     */
    @TableId(value = "intsid", type = IdType.AUTO)
    private Long intsid;

    /**
     *
     */
    @TableField(value = "ecomcode")
    private String ecomcode;
}
