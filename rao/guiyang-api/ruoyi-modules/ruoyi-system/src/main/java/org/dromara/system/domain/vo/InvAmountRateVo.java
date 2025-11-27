package org.dromara.system.domain.vo;

import org.dromara.system.domain.InvAmountRate;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;


/**
 * 货物资金比视图对象 inv_amount_rate
 *
 * @author Xsx
 * @date 2025-07-28
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = InvAmountRate.class)
public class InvAmountRateVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ExcelProperty(value = "id")
    @JsonProperty("id")
    private Long id;

    /**
     * 客户端id
     */
    @ExcelProperty(value = "客户端id")
    @JsonProperty("client_id")
    private String clientId;

    /**
     * 客户端key
     */
    @ExcelProperty(value = "客户端key")
    @JsonProperty("client_key")
    private String clientKey;

    /**
     * 客户端秘钥
     */
    @ExcelProperty(value = "客户端秘钥")
    @JsonProperty("client_secret")
    private String clientSecret;

    /**
     * 授权类型
     */
    @ExcelProperty(value = "授权类型")
    @JsonProperty("grant_type")
    private String grantType;

    /**
     * 设备类型
     */
    @ExcelProperty(value = "设备类型")
    @JsonProperty("device_type")
    private String deviceType;

    /**
     * token活跃超时时间
     */
    @ExcelProperty(value = "token活跃超时时间")
    @JsonProperty("active_timeout")
    private Long activeTimeout;

    /**
     * token固定超时
     */
    @ExcelProperty(value = "token固定超时")
    @JsonProperty("timeout")
    private Long timeout;

    /**
     * 状态（0正常 1停用）
     */
    @ExcelProperty(value = "状态", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "0=正常,1=停用")
    @JsonProperty("status")
    private String status;


}
