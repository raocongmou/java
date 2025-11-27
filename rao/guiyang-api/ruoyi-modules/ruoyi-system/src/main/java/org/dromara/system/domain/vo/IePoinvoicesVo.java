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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Address")
    private String Address;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("CurrencyCode")
    private String CurrencyCode;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ExchRate")
    private BigDecimal ExchRate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPrice")
    private BigDecimal TotalPrice;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPriceA")
    private BigDecimal TotalPriceA;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalPriceNt")
    private BigDecimal TotalPriceNt;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("TotalAmountW")
    private String TotalAmountW;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Status")
    private String Status;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("ManagNO")
    private Long ManagNO;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Managdate")
    private Date Managdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("AuditStatu")
    private String AuditStatu;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("EmployeeId")
    private Long EmployeeId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("GroupID")
    private Long GroupID;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("DeptId")
    private Long DeptId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("UserCommit")
    private String UserCommit;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("EmpId")
    private Long EmpId;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("RPDate")
    private Date RPDate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Conform")
    private String Conform;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Conformdate")
    private Date Conformdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Contrla")
    private String Contrla;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Contrlb")
    private String Contrlb;

    /**
     *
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
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("Objectno")
    private String Objectno;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("posid")
    private Long posid;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("istakeover")
    private Long istakeover;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverdate")
    private Date takeoverdate;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverman")
    private Long takeoverman;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("istakeover1")
    private Long istakeover1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverdate1")
    private Date takeoverdate1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("takeoverman1")
    private Long takeoverman1;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("qtysum")
    private BigDecimal qtysum;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("datafrom")
    private String datafrom;

    /**
     *
     */
    @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @ExcelDictFormat(readConverterExp = "$column.readConverterExp()")
    @JsonProperty("rzBelong")
    private String rzBelong;

    /**
     *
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
