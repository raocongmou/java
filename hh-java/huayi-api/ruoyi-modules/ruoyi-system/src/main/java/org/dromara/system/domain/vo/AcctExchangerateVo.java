package org.dromara.system.domain.vo;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.AcctExchangerate;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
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
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 币符
     */
    @ExcelProperty(value = "币符")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
    @JsonProperty("ratedate")
    private String ratedate;

    /**
     * 基准汇率
     */
    @ExcelProperty(value = "基准汇率")
    @JsonProperty("rateforrmb1")
    private Long rateforrmb1;

    /**
     * 录入日期
     */
    @ExcelProperty(value = "录入日期")
    @JsonProperty("inputdate")
    private Date inputdate;


}
