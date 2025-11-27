package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywIsinvoicem;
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
 * 国内销售开票主表视图对象 hhyw_isinvoicem
 *
 * @author Xsx
 * @date 2025-09-30
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywIsinvoicem.class)
public class HhywIsinvoicemVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 明细表ID
     */
    @ExcelProperty(value = "明细表ID")
    @JsonProperty("ISMId")
    private Long ISMId;

    /**
     * 关联主表ID
     */
    @ExcelProperty(value = "关联主表ID")
    @JsonProperty("docentry")
    private Long docentry;

    /**
     * 关联主表开票编号
     */
    @ExcelProperty(value = "关联主表开票编号")
    @JsonProperty("ISInvoiceNo")
    private String ISInvoiceNo;

    /**
     * 品名
     */
    @ExcelProperty(value = "品名")
    @JsonProperty("PdtName")
    private String PdtName;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("Quantity")
    private BigDecimal Quantity;

    /**
     * 含税单价
     */
    @ExcelProperty(value = "含税单价")
    @JsonProperty("UnitCost")
    private BigDecimal UnitCost;

    /**
     * 无税单价
     */
    @ExcelProperty(value = "无税单价")
    @JsonProperty("UnitCostNt")
    private BigDecimal UnitCostNt;

    /**
     * 无税金额
     */
    @ExcelProperty(value = "无税金额")
    @JsonProperty("SubSumValue")
    private BigDecimal SubSumValue;

    /**
     * 税额
     */
    @ExcelProperty(value = "税额")
    @JsonProperty("TaxtAmount")
    private BigDecimal TaxtAmount;

    /**
     * 税率
     */
    @ExcelProperty(value = "税率")
    @JsonProperty("taxrate")
    private BigDecimal taxrate;

    /**
     * 价税合计
     */
    @ExcelProperty(value = "价税合计")
    @JsonProperty("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     * 系统时间
     */
    @ExcelProperty(value = "系统时间")
    @JsonProperty("sysdate")
    private Date sysdate;

    private String orderno;

    private Long settleno;

    private Integer orderid;
}
