package org.dromara.system.domain.vo;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableField;
import org.dromara.system.domain.IeNegotbank;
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
 * 【请填写功能名称】视图对象 IE_NegotBank
 *
 * @author Xsx
 * @date 2025-01-27
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeNegotbank.class)
public class IeNegotbankVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 银行简称
     */
    @ExcelProperty(value = "银行简称")
    @JsonProperty("NegoBankAbb")
    private String NegoBankAbb;

    /**
     * 银行中文全称
     */
    @ExcelProperty(value = "银行中文全称")
    @JsonProperty("Kembm")
    private String Kembm;

    /**
     * 银行中文全称
     */
    @TableField("NegoBankNameC")
    private String NegoBankNameC;

    /**
     * 银行英文全称
     */
    @TableField("NegoBankNameE")
    private String NegoBankNameE;

    /**
     * 银行账号
     */
    @TableField("accountNo")
    private String accountNo;

    /**
     * 使用标志
     */
    @ExcelProperty(value = "使用标志")
    @JsonProperty("UsageFlag")
    private String UsageFlag;

    /**
     * 授信额度
     */
    @ExcelProperty(value = "授信额度")
    @JsonProperty("CriditSum")
    private BigDecimal CriditSum;

    /**
     * 信用贷款可证
     */
    @ExcelProperty(value = "信用贷款可证")
    @JsonProperty("CSflag")
    private String CSflag;

    /**
     * 所属银行
     */
    @ExcelProperty(value = "所属银行")
    @JsonProperty("ownbank")
    private String ownbank;


}
