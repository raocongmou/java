package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;
import org.dromara.system.domain.AcctExchangerate;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;



/**
 * 汇率视图对象 Acct_ExchangeRate
 *
 * @author Xsx
 * @date 2025-01-06
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = AcctExchangerate.class)
public class AcctExchangerateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    private Long pkid;

    /**
     * 币符
     */
    @ExcelProperty(value = "币符")
    private String currencycode;

    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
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
    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    private Date inputdate;

    /**
     * 是否是最新记录
     */
    private Integer isLatest;

    /**
     * 发布时间
     */
    private Date releaseTime;

    /**
     * 币种名称
     */
    private String currencyname;
}
