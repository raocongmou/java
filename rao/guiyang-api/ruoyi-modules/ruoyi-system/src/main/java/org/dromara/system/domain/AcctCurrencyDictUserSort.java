package org.dromara.system.domain;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;

/**
 * 用户货币字典设置对象 acct_currency_dict_user_sort
 *
 * @author hudongdong
 * @date 2025-07-17
 */
@Data
@DS("kingbase")
@TableName("acct_currency_dict_user_sort")
public class AcctCurrencyDictUserSort {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 货币编码
     */
    @TableField("currency_code")
    private String currencyCode;

    /**
     * 排序
     */
    @TableField("sort_order")
    private Long sortOrder;




}
