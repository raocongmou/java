package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IePurchasePay;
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
 * 国内采购合同-预计付款视图对象 IE_Purchase_pay
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePurchasePay.class)
public class IePurchasePayVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @JsonProperty("MID")
    private Long MID;

    /**
     * 采购合同
     */
    @ExcelProperty(value = "采购合同")
    @JsonProperty("pono")
    private String pono;

    /**
     * 项目
     */
    @ExcelProperty(value = "项目")
    @JsonProperty("rcvconame")
    private String rcvconame;

    /**
     * 美金金额
     */
    @ExcelProperty(value = "美金金额")
    @JsonProperty("payusdamount")
    private BigDecimal payusdamount;

    /**
     * 人民币金额
     */
    @ExcelProperty(value = "人民币金额")
    @JsonProperty("payrmbamount")
    private BigDecimal payrmbamount;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("note")
    private String note;


}
