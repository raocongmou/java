package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpinvSetRec;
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
 * 结算单收款信息视图对象 hhyw_impinv_set_rec
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpinvSetRec.class)
public class HhywImpinvSetRecVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 行记录ID
     */
    @ExcelProperty(value = "行记录ID")
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 主表ID
     */
    @ExcelProperty(value = "主表ID")
    @JsonProperty("settleid")
    private Long settleid;

    /**
     * 主表结算单号
     */
    @ExcelProperty(value = "主表结算单号")
    @JsonProperty("settleno")
    private String settleno;

    /**
     * 收款单号
     */
    @ExcelProperty(value = "收款单号")
    @JsonProperty("rano")
    private String rano;

    /**
     * 收款单明细ID
     */
    @ExcelProperty(value = "收款单明细ID")
    @JsonProperty("recmid")
    private Long recmid;

    /**
     * 收款项目
     */
    @ExcelProperty(value = "收款项目")
    @JsonProperty("itemtype")
    private String itemtype;

    /**
     * 收款日期
     */
    @ExcelProperty(value = "收款日期")
    @JsonProperty("issuedate")
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date issuedate;

    /**
     * 币种
     */
    @ExcelProperty(value = "币种")
    @JsonProperty("currencycode")
    private String currencycode;

    /**
     * 汇率
     */
    @ExcelProperty(value = "汇率")
    @JsonProperty("exchrate")
    private BigDecimal exchrate;

    /**
     * 原币金额
     */
    @ExcelProperty(value = "原币金额")
    @JsonProperty("amount1")
    private BigDecimal amount1;

    /**
     * 人民币金额
     */
    @ExcelProperty(value = "人民币金额")
    @JsonProperty("amount2")
    private BigDecimal amount2;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 收款单位编码
     */
    @ExcelProperty(value = "收款单位编码")
    @JsonProperty("custno")
    private String custno;

    /**
     * 收款单位名称
     */
    @ExcelProperty(value = "收款单位名称")
    @JsonProperty("custname")
    private String custname;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;


}
