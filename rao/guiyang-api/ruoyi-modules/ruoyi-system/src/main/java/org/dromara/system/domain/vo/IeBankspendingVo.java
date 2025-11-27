package org.dromara.system.domain.vo;

import org.dromara.system.domain.IeBankspending;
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
 * 商品准入多银行信息视图对象 ie_bankspending
 *
 * @author Xsx
 * @date 2025-08-18
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeBankspending.class)
public class IeBankspendingVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelProperty(value = "主键")
    @JsonProperty("BandNo")
    private Long BandNo;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("AccountNo")
    private String AccountNo;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("BankName")
    private String BankName;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("CustNo")
    private String CustNo;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item1")
    private String item1;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item2")
    private String item2;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item3")
    private String item3;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item4")
    private String item4;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item5")
    private String item5;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item6")
    private String item6;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item7")
    private String item7;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item8")
    private String item8;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item9")
    private String item9;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("item10")
    private String item10;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("banknum")
    private String banknum;

    /**
     * 
     */
    @ExcelProperty(value = "")
    @JsonProperty("ownbank")
    private String ownbank;


}
