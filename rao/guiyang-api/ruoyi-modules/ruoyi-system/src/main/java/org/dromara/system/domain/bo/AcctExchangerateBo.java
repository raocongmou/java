package org.dromara.system.domain.bo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.github.linpeilie.annotations.AutoMapper;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.mybatis.core.domain.MyBaseEntity;
import org.dromara.system.domain.AcctExchangerate;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 汇率业务对象 Acct_ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@AutoMapper(target = AcctExchangerate.class, reverseConvertGenerate = false)
@EqualsAndHashCode(callSuper = true)
public class AcctExchangerateBo extends MyBaseEntity {

    /**
     * 币符
     */
    @NotBlank(message = "币符不能为空", groups = { AddGroup.class, EditGroup.class })
    private String currencycode;

    /**
     * 日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date ratedate;

    /**
     * 现汇买入价
     */
    private BigDecimal rateforrmb1;

    /**
     * 现汇卖出价
     */
    private BigDecimal rateforrmb3;

    /**
     * 美元兑本币种买入汇率
     */
    private BigDecimal rateforusd1;

    /**
     * 美元兑本币种卖出汇率
     */
    private BigDecimal rateforusd2;

    private Long pkid;

    /**
     * 是否是最新记录
     */
    private Integer isLatest;

    /**
     * 发布时间
     */
    private Date releaseTime;

}
