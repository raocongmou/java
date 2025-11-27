package org.dromara.system.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.domain.TsJxhw;


import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * ts_jxhw视图对象 ts_jxhw
 *
 * @author xy
 * @date 2025-05-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TsJxhw.class)
@Schema
public class TsJxhwVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ExcelIgnore
    @JsonProperty("pkid")
    private Long pkid;

    /**
     * 企业海关代码
     */
    @ExcelIgnore
    @JsonProperty("cocode")
    private String cocode;

    /**
     * 企业社会信用统一代码
     */
    @ExcelIgnore
    @JsonProperty("taxno")
    private String taxno;

    /**
     * 申报年月
     */
    @ExcelProperty(value = "*申报年月", index = 0)
    @JsonProperty("sbym")
    private String sbym;

    /**
     * 申报批次
     */
    @ExcelProperty(value = "*申报批次", index = 1)
    @JsonProperty("sbpc")
    private String sbpc;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @ExcelProperty(value = "*关联号", index = 2)
    @JsonProperty("relno")
    private String relno;

    /**
     * 序号
     */
    @ExcelIgnore
    @JsonProperty("xh")
    private String xh;

    /**
     * 出口发票号
     */
    @ExcelIgnore
    @JsonProperty("invno")
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @ExcelIgnore
    @JsonProperty("invmid")
    private Integer invmid;

    /**
     * 发票代码
     */
    @ExcelIgnore
    @JsonProperty("fpdm")
    private String fpdm;

    /**
     * 发票号码
     */
    @ExcelIgnore
    @JsonProperty("fpno")
    private String fpno;

    /**
     * 进货凭证号
     */
    @ExcelProperty(value = "*进货凭证号", index = 5)
    @JsonProperty("poinvno")
    private String poinvno;

    /**
     * 税种(V：增值税；C：消费税）
     */
    @ExcelProperty(value = "*税种", index = 3)
    @JsonProperty("sz")
    private String sz;

    /**
     * 凭证种类名称(02：增值税专用发票；04：海关进口增值税专用缴款书；05：海关进口消费税专用缴款书；06：出口货物消费税专用缴款书；07：出口货物消费税专用缴款书分割单；08：税收专用缴款书）
     */
    @ExcelProperty(value = "*凭证种类", index = 4)
    @JsonProperty("pingzfl")
    private String pingzfl;

    /**
     * 开票日期
     */
    @ExcelProperty(value = "*开票日期", index = 6)
    @DateTimeFormat(value ="yyyy/M/dd")
    @JsonProperty("kpdate")
    private LocalDateTime kpdate;

    /**
     * 供货方纳税人识别号
     */
    @ExcelProperty(value = "*供货方纳税人识别号", index = 7)
    @JsonProperty("gftaxno")
    private String gftaxno;

    /**
     * 出口商品代码
     */
    @ExcelProperty(value = "*出口商品代码", index = 8)
    @JsonProperty("taxcode")
    private String taxcode;

    /**
     * 商品名称
     */
    @ExcelProperty(value = "*商品名称", index = 9)
    @JsonProperty("taxname")
    private String taxname;

    /**
     * 计量单位
     */
    @ExcelProperty(value = "*计量单位", index = 10)
    @JsonProperty("unit")
    private String unit;

    /**
     * 数量
     */
    @ExcelProperty(value = "*数量", index = 11)
    @JsonProperty("qty")
    private BigDecimal qty;

    /**
     * 计税金额
     */
    @ExcelProperty(value = "*计税金额", index = 12)
    @JsonProperty("amt")
    private BigDecimal amt;

    /**
     * 征税率（%）
     */
//    @NumberFormat("0.00\\%")
    @JsonProperty("sl")
    private BigDecimal sl;

    /**
     * 退税率（%）
     */

//    @NumberFormat("0.00\\%")
    @JsonProperty("tsl")
    private BigDecimal tsl;

    /**
     * 可退税额
     */
    @ExcelProperty(value = "*可退税额", index = 15)
    @JsonProperty("ts_amt")
    private BigDecimal tsAmt;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注", index = 16)
    @JsonProperty("notes")
    private String notes;

    /**
     * 默认空
     */
    @ExcelIgnore
    @JsonProperty("zyfp")
    private String zyfp;

    /**
     * 核销的出口商品美元离岸价
     */
    @ExcelIgnore
    @JsonProperty("hx_amt")
    private BigDecimal hxAmt;

    /**
     * 出口报关单商品项号
     */
    @ExcelIgnore
    @JsonProperty("gno")
    private String gno;

    /**
     * 进项发票商品项号
     */
    @ExcelIgnore
    @JsonProperty("detailno")
    private Integer detailno;

    /**
     * 实际申报年月
     */
    @ExcelIgnore
    @JsonProperty("sbym1")
    private String sbym1;


}
