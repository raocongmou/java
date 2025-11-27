package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.HhywImpinvSetPdt;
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
 * 结算单进口商品表视图对象 hhyw_impinv_set_pdt
 *
 * @author Xsx
 * @date 2025-09-17
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = HhywImpinvSetPdt.class)
public class HhywImpinvSetPdtVo implements Serializable {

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
     * 商品ID
     */
    @ExcelProperty(value = "商品ID")
    @JsonProperty("pdtid")
    private Long pdtid;

    /**
     * 商品编码
     */
    @ExcelProperty(value = "商品编码")
    @JsonProperty("pdtno1")
    private String pdtno1;

    /**
     * 商品中文名称
     */
    @ExcelProperty(value = "商品中文名称")
    @JsonProperty("pdtname")
    private String pdtname;

    /**
     * 商品英文名称
     */
    @ExcelProperty(value = "商品英文名称")
    @JsonProperty("pdtnamee")
    private String pdtnamee;

    /**
     * 商品规格
     */
    @ExcelProperty(value = "商品规格")
    @JsonProperty("spec")
    private String spec;

    /**
     * 单位
     */
    @ExcelProperty(value = "单位")
    @JsonProperty("uom")
    private String uom;

    /**
     * 数量
     */
    @ExcelProperty(value = "数量")
    @JsonProperty("quantity")
    private BigDecimal quantity;

    /**
     * 单价
     */
    @ExcelProperty(value = "单价")
    @JsonProperty("price")
    private BigDecimal price;

    /**
     * 金额
     */
    @ExcelProperty(value = "金额")
    @JsonProperty("amount")
    private BigDecimal amount;

    /**
     * 进口定单号
     */
    @ExcelProperty(value = "进口定单号")
    @JsonProperty("orderno")
    private String orderno;

    /**
     * 进口定单明细ID
     */
    @ExcelProperty(value = "进口定单明细ID")
    @JsonProperty("ordermid")
    private Long ordermid;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注")
    @JsonProperty("remark")
    private String remark;

    /**
     * 增税率
     */
    @ExcelProperty(value = "增税率")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * 预留
     */
    @ExcelProperty(value = "预留")
    @JsonProperty("flag1")
    private Long flag1;

    /**
     * 系统日期
     */
    @ExcelProperty(value = "系统日期")
    @JsonProperty("sysdate")
    private Date sysdate;


}
