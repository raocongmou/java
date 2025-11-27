package org.dromara.system.modules.tax.refund.domain.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.linpeilie.annotations.AutoMapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.dromara.common.excel.annotation.ExcelDictFormat;
import org.dromara.common.excel.convert.ExcelDictConvert;
import org.dromara.system.modules.tax.refund.domain.dto.TsCkhw;


import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


/**
 * ckhw视图对象 ts_ckhw
 *
 * @author xy
 * @localDate 2025-05-12
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = TsCkhw.class)
@Schema
public class TsCkhwVo implements Serializable {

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
     * 申报标识（0/1）
     */
    @ExcelIgnore
    @JsonProperty("sb_flag")
    private Integer sbFlag;

    /**
     * 导入标识（默认0，暂时不用处理）
     */
    @ExcelIgnore
    @JsonProperty("imp_flag")
    private Integer impFlag;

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
     * 序号
     */
    @ExcelIgnore
    @JsonProperty("xh")
    private String xh;

    /**
     * 关联号（申报年月+流水号+5位的序号+关单商品项号）
     */
    @ExcelProperty(value = "*关联号", index = 2)
    @JsonProperty("relno")
    private String relno;

    /**
     * 报关单（18位的报关单号+3位的流水号）
     */
    @ExcelProperty(value = "出口货物报关单号", index = 3)
    @JsonProperty("bgd")
    private String bgd;

    /**
     * 代理出口货物证明号
     */
    @ExcelProperty(value = "代理出口货物证明号", index = 4)
    @JsonProperty("dlzm")
    private String dlzm;

    /**
     * 出口发票
     */
    @ExcelProperty(value = "*出口发票号码", index = 5)
    @JsonProperty("invno")
    private String invno;

    /**
     * 出口发票商品ID（默认0，暂时不使用此字段）
     */
    @ExcelIgnore
    @JsonProperty("invmid")
    private Long invmid;

    /**
     * 报关单商品项号
     */
    @ExcelIgnore
    @JsonProperty("gno")
    private String gno;

    /**
     * 出口日期
     */
    @ExcelProperty(value = "*出口日期", index = 6)
    @DateTimeFormat(value ="yyyy/M/dd")
    @JsonProperty("expdate")
    private LocalDateTime expdate;

    /**
     * 出口商品代码
     */
    @ExcelProperty(value = "*出口商品代码", index = 7)
    @JsonProperty("taxcode")
    private String taxcode;

    /**
     * 出口商品名称
     */
    @ExcelProperty(value = "*出口商品名称", index = 8)
    @JsonProperty("taxname")
    private String taxname;

    /**
     * 计量单位
     */
    @ExcelProperty(value = "*计量单位", index = 9)
    @JsonProperty("unit")
    private String unit;

    /**
     * 申报商品代码
     */
    @ExcelProperty(value = "申报商品代码", index = 12)
    @JsonProperty("sbcode")
    private String sbcode;

    /**
     * 申报商品名称
     */
    @ExcelIgnore
    @JsonProperty("sbname")
    private String sbname;

    /**
     * 出口数量
     */
    @ExcelProperty(value = "*出口数量", index = 10)
    @JsonProperty("qty")
    private BigDecimal qty;

    /**
     * 美元离岸价
     */
    @ExcelProperty(value = "*美元离岸价", index = 11)
    @JsonProperty("amt")
    private BigDecimal amt;

    /**
     * 退（免）税业务类型代码
     */
    @ExcelIgnore
    @JsonProperty("ywlxcode")
    private String ywlxcode;

    /**
     * 退（免）税业务类型
     */
    @ExcelProperty(value = "退（免）税业务类型", converter = ExcelDictConvert.class, index = 13)
    @ExcelDictFormat(readConverterExp = "免=")
    @JsonProperty("ywlx")
    private String ywlx;

    /**
     * 备注
     */
    @ExcelProperty(value = "备注", index = 16)
    @JsonProperty("notes")
    private String notes;

    /**
     * 退库标识（默认0，暂时不用）
     */
    @ExcelIgnore
    @JsonProperty("tk_flag")
    private Long tkFlag;

    /**
     * 退库日期
     */
    @ExcelIgnore
    @JsonProperty("tk_date")
    private LocalDate tkDate;

    /**
     * 申报日期
     */
    @ExcelIgnore
    @JsonProperty("sb_date")
    private LocalDate sbDate;

    /**
     * 实际申报年月
     */
    @ExcelIgnore
    @JsonProperty("sbym1")
    private String sbym1;

    /**
     * 实际申报标识（0/1，默认0）
     */
    @ExcelIgnore
    @JsonProperty("sb_flag1")
    private Integer sbFlag1;

    /**
     * 实际申报日期
     */
    @ExcelIgnore
    @JsonProperty("sb_date1")
    private LocalDate sbDate1;

    /**
     * 申报人ID
     */
    @ExcelIgnore
    @JsonProperty("empid")
    private Long empid;


    /**
     * 国内启运方式
     */
    @ExcelProperty(value = "国内启运方式", index = 14)
    @JsonProperty("qyfs")
    private String qyfs;

    /**
     * 海关总署认证企业类型
     */
    @ExcelProperty(value = "海关总署认证企业类型", index = 15)
    @JsonProperty("qylx")
    private String qylx;


    /**
     * 公司简称
     */
    @ExcelIgnore
    private String conamejc;


    /**
     * 申报人名称
     */
    @ExcelIgnore
    private String empName;
}
