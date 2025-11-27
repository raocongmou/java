package org.dromara.system.domain.vo;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.dromara.system.domain.IeLcdoc;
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
 * 出口信用证视图对象 IE_LCDoc
 *
 * @author Xsx
 * @date 2025-08-08
 */
@Data
@ExcelIgnoreUnannotated
@AutoMapper(target = IeLcdoc.class)
public class IeLcdocVo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("creditNo")
    private String creditNo;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("noticeNo")
    private String noticeNo;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("custno")
    private String custno;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("conamee")
    private String conamee;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("issueDate")
    private Date issueDate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("expdate")
    private Date expdate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("expadd")
    private String expadd;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("issuingBank")
    private String issuingBank;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("negoBank")
    private String negoBank;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("lastShipDate")
    private Date lastShipDate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("recievedate")
    private Date recievedate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("getdate")
    private Date getdate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("remark")
    private String remark;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("employeeid")
    private Long employeeid;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("groupid")
    private Long groupid;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("deptid")
    private Long deptid;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("empId")
    private Long empId;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("statusFlag")
    private String statusFlag;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("senddate")
    private Date senddate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("currencyCode")
    private String currencyCode;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("lCAmount")
    private BigDecimal lCAmount;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("auditstaus")
    private String auditstaus;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("auditor")
    private Long auditor;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("auditdate")
    private Date auditdate;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("ordersId")
    private Long ordersId;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("contrala")
    private String contrala;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("refNo")
    private String refNo;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("portDes")
    private String portDes;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("pdtname")
    private String pdtname;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("invoiceNo")
    private String invoiceNo;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("billType")
    private String billType;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("conamejc")
    private String conamejc;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("bankNo")
    private String bankNo;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("issuingAddr")
    private String issuingAddr;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("applicant")
    private String applicant;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("expectDays")
    private String expectDays;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("shortage")
    private String shortage;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("docDes")
    private String docDes;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("modifiedDes")
    private String modifiedDes;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("sendTimes")
    private Long sendTimes;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("notifyFee")
    private String notifyFee;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("specialItem")
    private String specialItem;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("lyempid")
    private Long lyempid;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("lydeptno")
    private String lydeptno;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("lydatetime")
    private Date lydatetime;

    /**
     *
     */
    // @ExcelProperty(value = "${comment}", converter = ExcelDictConvert.class)
    @JsonProperty("orderno")
    private String orderno;

    @JsonProperty("lyempname")
    private String lyempname;

    @JsonProperty("auditorname")
    private String auditorname;

    @JsonProperty("employeename")
    private String employeename;

    @JsonProperty("empname")
    private String empname;

    @JsonProperty("deptname")
    private String deptname;
}
