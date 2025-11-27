package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import org.dromara.system.domain.IePoinvoicem1;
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
 * 采购发票商品表视图对象 IE_PoinvoiceM1
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePoinvoicem1.class)
public class IePoinvoicem1Vo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * POMId
     */
    @ExcelProperty(value = "POMId")
    @JsonProperty("POMId")
    private Long POMId;

    /**
     * POInvoiceNo
     */
    @ExcelProperty(value = "POInvoiceNo")
    @JsonProperty("POInvoiceNo")
    private String POInvoiceNo;

    /**
     * PONo
     */
    @ExcelProperty(value = "PONo")
    @JsonProperty("PONo")
    private String PONo;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WareHsId")
    private Long WareHsId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WareHsNo")
    private Long WareHsNo;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Postateflag")
    private Long Postateflag;

    /**
     * invoiceno
     */
    @ExcelProperty(value = "invoiceno")
    @JsonProperty("invoiceno")
    private String invoiceno;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("confirmno")
    private String confirmno;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("consignid")
    private Long consignid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("pdtname")
    private String pdtname;

    /**
     * pdtcodec
     */
    @ExcelProperty(value = "pdtcodec")
    @JsonProperty("pdtcodec")
    private String pdtcodec;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("notequantity")
    private BigDecimal notequantity;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("noteuom")
    private String noteuom;

    /**
     * noteamount
     */
    @ExcelProperty(value = "noteamount")
    @JsonProperty("noteamount")
    private BigDecimal noteamount;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("appquantity")
    private BigDecimal appquantity;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("appuom")
    private String appuom;

    /**
     * dtra
     */
    @ExcelProperty(value = "dtra")
    @JsonProperty("dtra")
    private BigDecimal dtra;

    /**
     * atr
     */
    @ExcelProperty(value = "atr")
    @JsonProperty("atr")
    private BigDecimal atr;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("jsamount")
    private BigDecimal jsamount;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("seamount")
    private BigDecimal seamount;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("dzflag")
    private Long dzflag;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("invmid")
    private Long invmid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("serverflag")
    private Long serverflag;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("fpDm")
    private String fpDm;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("fpHm")
    private String fpHm;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("detailno")
    private Long detailno;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("gno")
    private Long gno;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("entryid")
    private String entryid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("poinvmPkid")
    private Long poinvmPkid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("taxflag")
    private Long taxflag;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("taxcode")
    private String taxcode;
    @JsonProperty("EmployeeName")
    private String EmployeeName;


}
