package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeProtocolrate;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;





/**
 * 出口协议明细表视图对象 IE_protocolRate
 *
 * @author Xsx
 * @date 2025-01-25
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeProtocolrate.class)
public class IeProtocolrateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @JsonProperty("ProRateid")
    private Long ProRateid;

    private Long protocolID;

    /**
     * 退税率%
     */
    @ExcelProperty(value = "退税率%")
    @JsonProperty("DTRA")
    private BigDecimal DTRA;

    /**
     * 汇比
     */
    @ExcelProperty(value = "汇比")
    @JsonProperty("OtherRate")
    private BigDecimal OtherRate;

    /**
     * 征税率%
     */
    @ExcelProperty(value = "征税率%")
    @JsonProperty("atr")
    private BigDecimal atr;


}
