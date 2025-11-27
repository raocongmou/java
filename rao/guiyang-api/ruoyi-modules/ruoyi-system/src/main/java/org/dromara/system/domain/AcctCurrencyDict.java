package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 币种字典对象 acct_currency_dict
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@DS("kingbase")
@TableName("acct_currency_dict")
public class AcctCurrencyDict {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 货币代码（如USD、CNY）
     */
    @TableId(value = "currency_code")
    private String currencyCode;

    /**
     * 货币名称（如美元、人民币）
     */
    @TableField("currency_name")
    private String currencyName;

    /**
     * 发行国家/地区
     */
    @TableField("country")
    private String country;

    /**
     * 货币符号（如$、¥）
     */
    @TableField("currency_symbol")
    private String currencySymbol;

    /**
     * 汇率单位（默认100外币）
     */
    @TableField("unit")
    private Long unit;

    /**
     * 是否活跃（1-是，0-否）
     */
    @TableField("is_active")
    private Long isActive;

    /**
     * 货币英文名称
     */
    @TableField("currency_english_name")
    private String currencyEnglishName;




}
