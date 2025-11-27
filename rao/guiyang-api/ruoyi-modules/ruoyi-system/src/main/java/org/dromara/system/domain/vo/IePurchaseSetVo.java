package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IePurchaseSet;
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
 * 国内采购合同-预计收汇视图对象 IE_Purchase_set
 *
 * @author Xsx
 * @date 2025-01-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePurchaseSet.class)
public class IePurchaseSetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @JsonProperty("MID")
    private Long MID;
    /**
     * 日期
     */
    @ExcelProperty(value = "日期")
    @JsonProperty("settlementdate")
    private Date settlementdate;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchangerate")
    private BigDecimal exchangerate;

    /**
     * 原币
     */
    @ExcelProperty(value = "原币")
    @JsonProperty("setusdamount")
    private BigDecimal setusdamount;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("note")
    private String note;


    @ExcelProperty(value = "金额")
    @JsonProperty("setrmbamount")
    private BigDecimal setrmbamount;


}
