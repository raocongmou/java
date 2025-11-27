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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WareHsId")
    private Long WareHsId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("WareHsNo")
    private Long WareHsNo;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalAmount")
    private BigDecimal TotalAmount;

    /**
     *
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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("confirmno")
    private String confirmno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("consignid")
    private Long consignid;

    /**
     *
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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("notequantity")
    private BigDecimal notequantity;

    /**
     *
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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("appquantity")
    private BigDecimal appquantity;

    /**
     *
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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("jsamount")
    private BigDecimal jsamount;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("seamount")
    private BigDecimal seamount;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("dzflag")
    private Long dzflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("invmid")
    private Long invmid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("serverflag")
    private Long serverflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("fpDm")
    private String fpDm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("fpHm")
    private String fpHm;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("detailno")
    private Long detailno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("gno")
    private Long gno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("entryid")
    private String entryid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("poinvmPkid")
    private Long poinvmPkid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("taxflag")
    private Long taxflag;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("taxcode")
    private String taxcode;

    @JsonProperty("EmployeeName")
    private String EmployeeName;


}
