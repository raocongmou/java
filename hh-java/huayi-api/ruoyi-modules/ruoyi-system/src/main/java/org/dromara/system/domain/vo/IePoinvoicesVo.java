package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IePoinvoices;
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
import java.util.List;


/**
 * 采购发票登记视图对象 IE_PoinvoiceS
 *
 * @author Xsx
 * @date 2025-04-15
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IePoinvoices.class)
public class IePoinvoicesVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * POInvoiceNo
     */
    @ExcelProperty(value = "POInvoiceNo")
    @JsonProperty("POInvoiceNo")
    private String POInvoiceNo;

    /**
     * POInvoiceLoc
     */
    @ExcelProperty(value = "POInvoiceLoc")
    @JsonProperty("POInvoiceLoc")
    private String POInvoiceLoc;

    /**
     * InvoiceDate
     */
    @ExcelProperty(value = "InvoiceDate")
    @JsonProperty("InvoiceDate")
    private Date InvoiceDate;

    /**
     * Issuedate
     */
    @ExcelProperty(value = "Issuedate")
    @JsonProperty("Issuedate")
    private Date Issuedate;

    /**
     * InvoiceType
     */
    @ExcelProperty(value = "InvoiceType")
    @JsonProperty("InvoiceType")
    private String InvoiceType;

    /**
     * VendorNo
     */
    @ExcelProperty(value = "VendorNo")
    @JsonProperty("VendorNo")
    private String VendorNo;

    /**
     * VendorId
     */
    @ExcelProperty(value = "VendorId")
    @JsonProperty("VendorId")
    private String VendorId;

    /**
     * CoNameE
     */
    @ExcelProperty(value = "CoNameE")
    @JsonProperty("CoNameE")
    private String CoNameE;

    /**
     * ReferenceNo
     */
    @ExcelProperty(value = "ReferenceNo")
    @JsonProperty("ReferenceNo")
    private String ReferenceNo;

    /**
     * TaxNo
     */
    @ExcelProperty(value = "TaxNo")
    @JsonProperty("TaxNo")
    private String TaxNo;

    /**
     * AccountNo
     */
    @ExcelProperty(value = "AccountNo")
    @JsonProperty("AccountNo")
    private String AccountNo;

    /**
     * BankName
     */
    @ExcelProperty(value = "BankName")
    @JsonProperty("BankName")
    private String BankName;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Address")
    private String Address;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;


    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPriceNt")
    private BigDecimal TotalPriceNt;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Status")
    private String Status;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ManagNO")
    private Long ManagNO;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Managdate")
    private Date Managdate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AuditStatu")
    private String AuditStatu;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("GroupID")
    private Long GroupID;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("EmpId")
    private Long EmpId;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("RPDate")
    private Date RPDate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Conform")
    private String Conform;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Conformdate")
    private Date Conformdate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Contrla")
    private String Contrla;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Contrlb")
    private String Contrlb;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Contrlc")
    private String Contrlc;

    /**
     * Contrld
     */
    @ExcelProperty(value = "Contrld")
    @JsonProperty("Contrld")
    private String Contrld;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Objectno")
    private String Objectno;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("posid")
    private Long posid;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("istakeover")
    private Long istakeover;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverdate")
    private Date takeoverdate;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverman")
    private Long takeoverman;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("istakeover1")
    private Long istakeover1;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverdate1")
    private Date takeoverdate1;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverman1")
    private Long takeoverman1;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("qtysum")
    private BigDecimal qtysum;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("datafrom")
    private String datafrom;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("rzBelong")
    private String rzBelong;

    /**
     * $column.columnComment
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("rzDatetime")
    private Date rzDatetime;

    @JsonProperty("goods")
    private List<IePoinvoicem1Vo> goods;

    @JsonProperty("deptName")
    private String deptName;

    @JsonProperty("employeeName")
    private String employeeName;

    @JsonProperty("empName")
    private String empName;
    @JsonProperty("currencyCodeName")
    private  String currencyCodeName;
    @JsonProperty("isJiesuan")
    private String isJiesuan;


}
