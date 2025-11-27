package org.dromara.system.domain;

import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import com.baomidou.dynamic.datasource.annotation.DS;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.io.Serial;

/**
 * 汇率对象 Acct_ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@EqualsAndHashCode(callSuper = true)
@DS("sqlserverdb")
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
    private String ratedate;

    /**
     * 基准汇率
     */
    @TableField("rateforrmb1")
    private Long rateforrmb1;

    /**
     * 录入日期
     */
    @TableField("inputdate")
    private Date inputdate;




}
